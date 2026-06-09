package ams.cms.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.NUBANAccountDto;
import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.api.model.QrInfo;
import ams.cms.api.service.NubanCodeConfigService;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.api.service.PreSubAccountMasterService;
import ams.cms.api.service.QrCodeService;
import ams.cms.config.CommonConstants;
import ams.cms.config.CustomerIdCreationConfigIF;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountKycDetails;
import ams.cms.model.AccountTransactionLimitation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdMap;
import ams.cms.model.CustomerIdTable;
import ams.cms.model.TierAccountMaster;
import ams.cms.notification.EmailTemplate;
import ams.cms.notification.email.EmailService;
import ams.cms.services.AccountKycDetailsService;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTransactionLimitationService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.services.CustomerIdTableService;
import ams.cms.services.MultiCurrencyFinancialYearMasterService;
import ams.cms.services.TierAccountMasterService;
import ams.cms.services.impl.CustomerIDCreationServiceImpl;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.AccountMasterResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/account")
public class AccountMasterController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountMasterController.class);
	
	SimpleDateFormat dt = new SimpleDateFormat("yyyy/MM/dd");
	
	@Autowired
	private AccountMasterService accountMasterService;
	
	@Autowired
	private AccountTypeMasterService accountTypeMasterService;
	
	@Autowired
	private AccountKycDetailsService accountKycDetailsService;
	
	@Autowired
	private TierAccountMasterService tierAccountMasterService;
	
	@Autowired
	private AccountTransactionLimitationService accountTransactionLimitationService;
	
	@Autowired
	private PreSubAccountMasterService preSubAccountMasterService;

	@Autowired
	private QrCodeService qrCodeService;

	@Autowired
	ObjectMapper mapper;

	@Autowired
	private CustomerIDCreationServiceImpl customerIDCreationServiceImpl;
	
	@Autowired 
	NubanCodeConfigService nubanCodeConfigService;
	
	@Autowired
	private CustomerIdCreationConfigIF customerIdCreationConfigIF;
	
	@Autowired
	private CustomerIdTableService customerIdTableService;

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private PreAccountMasterService preAccountMasterService;
	
	@Autowired
	private MultiCurrencyFinancialYearMasterService multiCurrencyFinancialYearMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/saveAccountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> processToSaveAccountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToSaveAccountInfo(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			Date birthDate = dt.parse(accountCreation.getStrDOB());
			accountCreation.setBirthDate(birthDate);
			accountCreation.setStrDateOfCreation(new Date());
			
			accountCreation = accountMasterService.saveAccountInformation(accountCreation);			
			if (accountCreation.getStrID() != null) 
			{
				//Added Changes for Nigeria based Start
				if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
				{
					TierAccountMaster tierAccountMaster = new TierAccountMaster();
					
					tierAccountMaster.setStrCustId(accountCreation.getStrCustId());
					tierAccountMaster.setStrAccountNo(accountCreation.getStrAccountNumber());
					tierAccountMaster.setStrAccountType(accountCreation.getStrAccountType());
					tierAccountMaster.setStrMobileNo(accountCreation.getStrMobileNo());
					tierAccountMaster.setStrCreatedBy(accountCreation.getStrCreatedBy());
					
					tierAccountMasterService.saveTierAccountMaster(tierAccountMaster);
				}
				//Added Changes for Nigeria based End
				
				//Added KYC Details Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setDateOfSubmission(new Date());
				
				accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
				accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
				accountKycDetails.setStrCustId(accountCreation.getStrCustId());
				
				accountKycDetails.setStrMobileNo(accountCreation.getStrMobileNo());
				
				accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
				accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
				
				if("YES".equalsIgnoreCase(accountCreation.getStrKycUpdateRequired()))
				{
					accountKycDetailsService.updateKycDetail(accountKycDetails);
				}
				else
				{
					accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
				}
				//Added KYC Details End				
				
				AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
				accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType()); //Acount type always save unique
				accountTypeMaster.setStrParticipantId(accountCreation.getStrParticipantID());
				
				accountTypeMaster = accountTypeMasterService.getAccountTypeObject(accountTypeMaster);
					
				if (accountTypeMaster.getStrIsAllowWallet().equalsIgnoreCase("Y")) //condition to create wallet based on allow wallet 
				{
					//Added Sub Account Creation Start
					int subAccountresult = accountMasterService.createSubAccountForWallet(accountCreation);
					System.out.println("subAccountresult::"+subAccountresult);
					//Added Sub Account Creation End
				}
				
				//Added for Updating Last Account Number Start				
				accountTypeMaster.setStrLastAccNumber(accountCreation.getStrAccountNumber());
				int i = accountTypeMasterService.updateLastAccountNumber(accountTypeMaster);
				System.out.println("Response of Updated Last Account Number::"+i);
				//Added for Updating Last Account Number End
				
				//Added by Prashant T for Multicurrency 06Oct2023
			/*	
				if("Y".equalsIgnoreCase(accountTypeMaster.getStrIsMultiCurrencySupport().toUpperCase()))
				{
					int multicurrencyWallet = accountMasterService.createSubAccountForMultiCurrency(accountCreation);
					System.out.println("multicurrencyWallet"+multicurrencyWallet);
				}
			*/
				//Ended by Prashant T for Multicurrency 06Oct2023
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountCreation.getStrID());
				return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(accountCreation.getStrID());
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception while storing accouninfo"+e);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/saveAccountInfrm", method = RequestMethod.POST)
	public ResponseEntity<?> processToSaveAccountInfrm(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToSaveAccountInfrm(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);

			AccountTransactionLimitation accountTransactionLimitation = new AccountTransactionLimitation();
			accountTransactionLimitation.setStrAccountType(accountCreation.getStrAccountType());
			
		//	accountTransactionLimitation = accountManagementService.getAccountTxnLimitBasedOnParam(accountTransactionLimitation);
			 accountTransactionLimitation = accountTransactionLimitationService.getAccountTxnLimitBasedOnParam(accountTransactionLimitation);
			if (accountTransactionLimitation != null) 
			{
				accountCreation.setStrAvailableDailyLimit(accountTransactionLimitation.getStrDailyTxnLimit());
				accountCreation.setStrAvailableMonthlyLimit(accountTransactionLimitation.getStrMonthlyTxnLimit());
				accountCreation.setStrAvailableYearlyLimit(accountTransactionLimitation.getStrYearlyTxnLimit());
				
				accountCreation.setStrDailyTxnLimit(accountTransactionLimitation.getStrDailyTxnLimit());
				accountCreation.setStrMonthlyTxnLimit(accountTransactionLimitation.getStrMonthlyTxnLimit());
				accountCreation.setStrYearlyTxnLimit(accountTransactionLimitation.getStrYearlyTxnLimit());
		//		accountCreation.setStrPerTxnLimit(Integer.valueOf(accountTransactionLimitation.getStrSingleTxnLimit()));
			}
			
//			accountCreation.setStrParticipantID(sessionDTO.getParticipantid());
//			accountCreation.setStrCreatedBy(sessionDTO.getLoginID());
			
			accountCreation.setStrKycUpdateRequired("NO");//For Inserting KYC
			accountCreation.setStrIsLinkedwithCard("N");//For Link not card with account.
			accountCreation.setStrStatus("Active");
//			accountCreation.setStrOpeningBalance("0");
//			accountCreation.setStrClosingBalance("0");
//			accountCreation.setStrTotalOutstandingBal("0");
			accountCreation.setStrIsLinkedwithCard("N");
			
			Date birthDate = dt.parse(accountCreation.getStrDOB());
			accountCreation.setBirthDate(birthDate);
			accountCreation.setStrDateOfCreation(new Date());
			
			accountCreation = accountMasterService.saveAccountInformation(accountCreation);			
			if (accountCreation.getStrID() != null) 
			{
				//Added Changes for Nigeria based Start
				if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
				{
					TierAccountMaster tierAccountMaster = new TierAccountMaster();
					
					tierAccountMaster.setStrCustId(accountCreation.getStrCustId());
					tierAccountMaster.setStrAccountNo(accountCreation.getStrAccountNumber());
					tierAccountMaster.setStrAccountType(accountCreation.getStrAccountType());
					tierAccountMaster.setStrMobileNo(accountCreation.getStrMobileNo());
					tierAccountMaster.setStrCreatedBy(accountCreation.getStrCreatedBy());
					
					tierAccountMasterService.saveTierAccountMaster(tierAccountMaster);
				}
				//Added Changes for Nigeria based End
				
				//Added KYC Details Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setDateOfSubmission(new Date());
				
				accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
				accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
				accountKycDetails.setStrCustId(accountCreation.getStrCustId());
				
				accountKycDetails.setStrMobileNo(accountCreation.getStrMobileNo());
				
				accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
				accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
				
				if("YES".equalsIgnoreCase(accountCreation.getStrKycUpdateRequired()))
				{
					accountKycDetailsService.updateKycDetail(accountKycDetails);
				}
				else
				{
					accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
				}
				//Added KYC Details End				
				
				AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
				accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType()); //Acount type always save unique
				accountTypeMaster.setStrParticipantId(accountCreation.getStrParticipantID());
				
				accountTypeMaster = accountTypeMasterService.getAccountTypeObject(accountTypeMaster);
					
				if (accountTypeMaster.getStrIsAllowWallet().equalsIgnoreCase("Y")) //condition to create wallet based on allow wallet 
				{
					//Added Sub Account Creation Start
					int subAccountresult = accountMasterService.createSubAccountForWallet(accountCreation);
					System.out.println("subAccountresult::"+subAccountresult);
					//Added Sub Account Creation End
				}
				
				//Added for Updating Last Account Number Start				
				accountTypeMaster.setStrLastAccNumber(accountCreation.getStrAccountNumber());
				int i = accountTypeMasterService.updateLastAccountNumber(accountTypeMaster);
				System.out.println("Response of Updated Last Account Number::"+i);
				
				//Added by Prashant T for Multicurrency 06Oct2023
			/*	
				if("Y".equalsIgnoreCase(accountTypeMaster.getStrIsMultiCurrencySupport().toUpperCase()))
				{
					int multicurrencyWallet = accountMasterService.createSubAccountForMultiCurrency(accountCreation);
					System.out.println("multicurrencyWallet"+multicurrencyWallet);
					
					multiCurrencyFinancialYearMasterService.createMultiCurrencyFinancialYearMasterForAccount(accountCreation);
					
				}
			*/
				///Ended by Prashant T for Multicurrency 06Oct2023
				
				//Added for Updating Last Account Number End
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setStrID(accountCreation.getStrID());
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
			System.out.println("Exception while storing accouninfo"+e);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateAccountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> processToUpdateAccountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToUpdateAccountInfo(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateAccountCreation(accountCreation);
			if (count > 0) 
			{
				//Added KYC Details for updation Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
				accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
				accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
								
				accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
				
				accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
			
				int cnt = accountKycDetailsService.updateKycDetailsInfo(accountKycDetails);
				if (cnt > 0) 
				{
//					return ResponseEntity.ok(cnt +"");
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cnt +"");
					return ResponseEntity.ok(encryptProcessResponse);
				}
				//Added KYC Details for updation End
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/updateAcountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> processToUpdatAccountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToUpdatAccountInfo(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateAccountCreation(accountCreation);
			if (count > 0) 
			{
				//Added KYC Details for updation Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
				accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
				accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
								
				accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
				
				accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
			
				int cnt = accountKycDetailsService.updateKycDetailsInfo(accountKycDetails);
				if (cnt > 0) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Update.");
					processWebResponse.setResult(cnt+"");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
				//Added KYC Details for updation End
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateInstantAccountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> updateInstantAccountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateInstantAccountInfo(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			Date birthDate = dt.parse(accountCreation.getStrDOB());
			accountCreation.setBirthDate(birthDate);
			
			int count = accountMasterService.updateAccountCreationFromInstanceAccount(accountCreation);
			if (count > 0) 
			{
				//Added KYC Details for updation Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
				accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
				accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
				
				accountKycDetails.setStrMobileNo(accountCreation.getStrMobileNo());
								
				accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
				
				accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
			
				//Added for instance account Start
				int cnt = 0;
				if (accountCreation.getStrIsInstantAccount() !=null && accountCreation.getStrIsInstantAccount().trim().equalsIgnoreCase("N"))
				{
					//accountKycDetails = accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
					
					if("YES".equalsIgnoreCase(accountCreation.getStrKycUpdateRequired()))
					{
						cnt = accountKycDetailsService.updateKycDetail(accountKycDetails);
					}
					else
					{
						accountKycDetails = accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
						if (accountKycDetails.getStrID()!=null) 
						{
							cnt = 1;
						}
					}
					
				}
				else 
				{
					cnt = accountKycDetailsService.updateKycDetailsInfo(accountKycDetails);
				}
				//Added for instance account End				
				if (cnt > 0) 
				{
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cnt +"");
					return ResponseEntity.ok(encryptProcessResponse);
					//return ResponseEntity.ok(cnt +"");
				}
				//Added KYC Details for updation End
			}		
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/updateInstantAcountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> updateInstantAcountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateInstantAcountInfo(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			Date birthDate = dt.parse(accountCreation.getStrDOB());
			accountCreation.setBirthDate(birthDate);
			
			int count = accountMasterService.updateAccountCreationFromInstanceAccount(accountCreation);
			if (count > 0) 
			{
				//Added KYC Details for updation Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
				accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
				accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
				
				accountKycDetails.setStrMobileNo(accountCreation.getStrMobileNo());
								
				accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
				
				accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
			
				//Added for instance account Start
				int cnt = 0;
				if (accountCreation.getStrIsInstantAccount() !=null && accountCreation.getStrIsInstantAccount().trim().equalsIgnoreCase("N"))
				{
					//accountKycDetails = accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
					
					if("YES".equalsIgnoreCase(accountCreation.getStrKycUpdateRequired()))
					{
						cnt = accountKycDetailsService.updateKycDetail(accountKycDetails);
					}
					else
					{
						accountKycDetails = accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
						if (accountKycDetails.getStrID()!=null) 
						{
							cnt = 1;
						}
					}
					
				}
				else 
				{
					cnt = accountKycDetailsService.updateKycDetailsInfo(accountKycDetails);
				}
				//Added for instance account End				
				if (cnt > 0) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Update.");
					processWebResponse.setResult(cnt+"");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
				//Added KYC Details for updation End
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/getAccountInfoListByParticipantId", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoListByParticipantId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoListByParticipantId(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountInformationList(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getAccountInfoLstByParticipantId", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoLstByParticipantId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoLstByParticipantId(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountInformationList(accountCreation);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountInfoList(accountInfoList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAvailableBalBasedOnAccountTypeAndNumber", method = RequestMethod.POST)
	public ResponseEntity<?> getAvailableBalanceBasedOnAccountTypeAndNumber(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAvailableBalanceBasedOnAccountTypeAndNumber(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			String balanceAmtStr = accountMasterService.getAvailableBalanceBasedOnAccountTypeAndNumber(accountCreation);
			//if (balanceAmtStr == null)
			if (balanceAmtStr!=null && balanceAmtStr.trim().length() == 0)
			{
				balanceAmtStr = "0";
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(balanceAmtStr);
			return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(balanceAmtStr);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/getAvailbleBalBasedOnAccountTypeAndNumber", method = RequestMethod.POST)
	public ResponseEntity<?> getAvailbleBalanceBasedOnAccountTypeAndNumber(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAvailbleBalanceBasedOnAccountTypeAndNumber(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			String balanceAmtStr = accountMasterService.getAvailableBalanceBasedOnAccountTypeAndNumber(accountCreation);
			//if (balanceAmtStr == null)
			if (balanceAmtStr!=null && balanceAmtStr.trim().length() == 0)
			{
				balanceAmtStr = "0";
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setBalanceAmtStr(balanceAmtStr);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountInfoListByAccountNo", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoListByAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoListByAccountNo(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountInformationList(accountCreation);
			if (accountInfoList!=null && accountInfoList.size() > 0)
			{
				accountCreation = accountInfoList.get(0);
				//set birth Date in str format Start
				Date birthDate = accountCreation.getBirthDate();
				if (birthDate!=null) {
					String strDate = dt.format(birthDate);
					accountCreation.setStrDOB(strDate);
				}				
				//set birth Date in str format End
				
				AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
				accountTypeMaster.setStrParticipantId(accountCreation.getStrParticipantID());
				accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType());
				boolean isCreditTypeAccount = accountTypeMasterService.isCreditTypeAccount(accountTypeMaster);
				
				accountCreation.setStrIsCreditType(""+isCreditTypeAccount);//Added for specially instant account
				
				//set KYC Details for account wise Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
				accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
				
				if (accountKycDetails!=null)
				{
					accountCreation.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
					accountCreation.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
					
					accountCreation.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
					accountCreation.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
				}				
				//set KYC Details for account wise End
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByAccountNo::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountInfoLstByAccountNo", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoLstByAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoLstByAccountNo(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountInformationList(accountCreation);
			if (accountInfoList!=null && accountInfoList.size() > 0)
			{
				accountCreation = accountInfoList.get(0);
				//set birth Date in str format Start
				Date birthDate = accountCreation.getBirthDate();
				if (birthDate!=null) {
					String strDate = dt.format(birthDate);
					accountCreation.setStrDOB(strDate);
				}				
				//set birth Date in str format End
				
				AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
				accountTypeMaster.setStrParticipantId(accountCreation.getStrParticipantID());
				accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType());
				boolean isCreditTypeAccount = accountTypeMasterService.isCreditTypeAccount(accountTypeMaster);
				
				accountCreation.setStrIsCreditType(""+isCreditTypeAccount);//Added for specially instant account
				
				//set KYC Details for account wise Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
				accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
				
				if (accountKycDetails!=null)
				{
					accountCreation.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
					accountCreation.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
					
					accountCreation.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
					accountCreation.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
				}	
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountInfoList(accountInfoList);
				//set KYC Details for account wise End
			}
			
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in getAccountInfoListByAccountNo::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	
	//for Pagination
			@RequestMapping(value = "/getAccountInfoLstByAccountNo/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
			public ResponseEntity<?> getAccountInfoLstByAccountNoPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//			public ResponseEntity<?> getAccountInfoLstByAccountNoPaginationData(@RequestBody AccountCreation accountCreation,@PathVariable long pageno, @PathVariable long rwcount)
			{
				ProcessWebResponse accountInfoListPAginationData = new ProcessWebResponse();
				try
				{
					String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
					AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
					
					accountInfoListPAginationData = accountMasterService.getAccountInformationListPaginationData(accountCreation,pageno,rwcount);
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoListPAginationData);
					return ResponseEntity.ok(encryptProcessResponse);
					
				}
				catch(Exception e)
				{
					accountInfoListPAginationData.setCode("E0000");
					accountInfoListPAginationData.setStatus("Failed");
					accountInfoListPAginationData.setMessage("Internal Server Error ");	
				}
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoListPAginationData);
				return ResponseEntity.ok(encryptProcessResponse);
			}
	
	@RequestMapping(value = "/getAccountInfoListBasedOnTypes", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoListBasedOnTypes(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoListBasedOnTypes(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountInformationListByTypes(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getAccountInfoListBasdOnTypes", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoListBasdOnTypes(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoListBasdOnTypes(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountInformationListByTypes(accountCreation);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountInfoList(accountInfoList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
			
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//for Pagination
	@RequestMapping(value = "/getAccountInfoListBasdOnTypes/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoListBasdOnTypesPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getAccountInfoListBasdOnTypesPaginationData(@RequestBody AccountCreation accountCreation ,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			processWebResponse = accountMasterService.getAccountInformationListByTypesPaginationData(accountCreation,pageno,rwcount);	
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
			
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/getAccountInformation", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInformation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInformation(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			AccountCreation accountInfo = accountMasterService.getAccountInformation(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfo);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getAccountInformatn", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInformatn(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInformatn(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			AccountCreation accountInfo = accountMasterService.getAccountInformation(accountCreation);
			if(accountInfo != null && accountInfo.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountCreation(accountInfo);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateBalanceRelatedInfo", method = RequestMethod.POST)
	public ResponseEntity<?> updateBalanceRelatedInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateBalanceRelatedInfo(@RequestBody AccountCreation accountCreation)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateBalanceRelatedData(accountCreation);
			result = new Integer(count);
			if(result > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Updated.");
			processWebResponse.setResult(result+"");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in updateBalanceRelatedInfo::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//getAccountIssueData based on Is_linked_with_card Start
	@RequestMapping(value = "/getIssuedAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getIssuedAccountBasedOnCardLinked(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getIssuedAccountBasedOnCardLinked(@RequestBody AccountCreation accountCreation)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountIssueData(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	//getAccountIssueData based on Is_linked_with_card End
	@RequestMapping(value = "/getIssuedAcount", method = RequestMethod.POST)
	public ResponseEntity<?> getIssuedAccuntBasedOnCardLinked(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getIssuedAccuntBasedOnCardLinked(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getAccountIssueData(accountCreation);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountInfoList(accountInfoList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//for Pagination
	@RequestMapping(value = "/getIssuedAcount/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getIssuedAccuntBasedOnCardLinkedPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getIssuedAccuntBasedOnCardLinkedPaginationData(@RequestBody AccountCreation accountCreation,@PathVariable long pageno, @PathVariable long rwcount)
		{
		ProcessWebResponse accountInfoListPaginationData = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
				
				accountInfoListPaginationData = accountMasterService.getIssuedAccuntBasedOnCardLinkedPaginationData(accountCreation,pageno,rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoListPaginationData);
				return ResponseEntity.ok(encryptProcessResponse);
			}
		   	catch(Exception e)
			{
		   		accountInfoListPaginationData.setCode("E0000");
		   		accountInfoListPaginationData.setStatus("Failed");
		   		accountInfoListPaginationData.setMessage("Internal Server Error ");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoListPaginationData);
			return ResponseEntity.ok(encryptProcessResponse);
		}
	
	@RequestMapping(value = "/getCreditCardOutstanding", method = RequestMethod.POST)
	public ResponseEntity<?> getgetCreditCardOutstandingAccountData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getgetCreditCardOutstandingAccountData(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			AccountCreation accountCreationData = accountMasterService.getOutstandingAccount(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountCreationData);
			return ResponseEntity.ok(encryptProcessResponse);	
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);	
	}
	@RequestMapping(value = "/getCreditCardOutstandng", method = RequestMethod.POST)
	public ResponseEntity<?> getgetCreditCardOutstandngAccountData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getgetCreditCardOutstandngAccountData(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			AccountCreation accountCreationData = accountMasterService.getOutstandingAccount(accountCreation);
			if(accountCreationData != null && accountCreationData.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountCreation(accountCreationData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);	
	}
	
	@RequestMapping(value = "/updateAccountCardLinked", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccountAfterLinkedCard(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateAccountAfterLinkedCard(@RequestBody AccountCreation accountCreation)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateAccountAfterLinkedCard(accountCreation);
			result = new Integer(count);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
			return ResponseEntity.ok(encryptProcessResponse);	
		}
		catch (Exception e) {
			System.out.println("Exception in updateAccountAfterLinkedCard::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(new Integer(0));
		return ResponseEntity.ok(encryptProcessResponse);	
	}
	
	@RequestMapping(value = "/updateAcountCardLinked", method = RequestMethod.POST)
	public ResponseEntity<?> updateAcountAftrLinkedCard(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateAcountAftrLinkedCard(@RequestBody AccountCreation accountCreation)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateAccountAfterLinkedCard(accountCreation);
			result = new Integer(count);
			if(result > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setResult(result+"");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in updateAccountAfterLinkedCard::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);	
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/isAccountAlreadyExist", method = RequestMethod.POST)
	public ResponseEntity<?> isAccountAlreadyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isAccountAlreadyExist(@RequestBody AccountCreation accountCreation)
	{
		Boolean isAccountTypeExist = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			isAccountTypeExist = accountMasterService.isAccountAlreadyExist(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isAccountTypeExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in isAccountAlreadyExist::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isAccountTypeExist);
		return ResponseEntity.ok(encryptProcessResponse);

	}
	@RequestMapping(value = "/isAccountAlredyExist", method = RequestMethod.POST)
	public ResponseEntity<?> isAccountAlredyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isAccountAlredyExist(@RequestBody AccountCreation accountCreation)
	{
		Boolean isAccountTypeExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			isAccountTypeExist = accountMasterService.isAccountAlreadyExist(accountCreation);
			if(isAccountTypeExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsAccountTypeExist(isAccountTypeExist+"");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in isAccountAlreadyExist::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isCustomerAccountAlreadyConfigured", method = RequestMethod.POST)
	public ResponseEntity<?> isCustomerAccountAlreadyConfigured(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isCustomerAccountAlreadyConfigured(@RequestBody AccountCreation accountCreation)
	{
		Boolean isAccountTypeExist = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			isAccountTypeExist = accountMasterService.isCustomerAccountAlreadyConfigured(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isAccountTypeExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in isCustomerAccountAlreadyConfigured::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isAccountTypeExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/isCustomerAccountAlreadyConfigurd", method = RequestMethod.POST)
	public ResponseEntity<?> isCustomerAccountAlreadyConfigurd(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isCustomerAccountAlreadyConfigurd(@RequestBody AccountCreation accountCreation)
	{
		Boolean isAccountTypeExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			isAccountTypeExist = accountMasterService.isCustomerAccountAlreadyConfigured(accountCreation);
			if(isAccountTypeExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsAccountTypeExist(isAccountTypeExist+"");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in isCustomerAccountAlreadyConfigured::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getTxn", method = RequestMethod.POST)
	public ResponseEntity<?> viewAccountMasterDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public  ResponseEntity<?> viewAccountMasterDetails(@RequestBody AccountCreation accountCreation) 
	{
		String methodName = "viewAccountMasterDetails";
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			AccountCreation accountCreationData = accountMasterService.viewAccountMasterDetails(accountCreation);
			System.out.println("accountCreationData:::::"+accountCreationData.toString());
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountCreationData);
			return ResponseEntity.ok(encryptProcessResponse);
			
		} 
		catch (Exception e)
		{
			System.out.println("Exception in updateAccountAfterLinkedCard::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getTxnDetail", method = RequestMethod.POST)
	public ResponseEntity<?> viewAccountMasterDetail(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public  ResponseEntity<?> viewAccountMasterDetail(@RequestBody AccountCreation accountCreation) 
	{
		String methodName = "viewAccountMasterDetails";
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			AccountCreation accountCreationData = accountMasterService.viewAccountMasterDetails(accountCreation);
			System.out.println("accountCreationData:::::"+accountCreationData.toString());
			if(accountCreationData != null && accountCreationData.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountCreation(accountCreationData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} 
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in updateAccountAfterLinkedCard::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateBalnceLimitValues", method = RequestMethod.POST)
	public ResponseEntity<?> updateBalnceLimitValues(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateBalnceLimitValues(@RequestBody AccountCreation accountCreation)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateBalnceLimitValues(accountCreation);
			result = new Integer(count);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in updateBalnceLimitValues::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(new Integer(0));
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateBalnceLimitValus", method = RequestMethod.POST)
	public ResponseEntity<?> updateBalnceLimitValus(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateBalnceLimitValus(@RequestBody AccountCreation accountCreation)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			int count = accountMasterService.updateBalnceLimitValues(accountCreation);
			result = new Integer(count);
			if(result > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setResult(result+"");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in updateBalnceLimitValues::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//created by ankit
	@RequestMapping(value = "/getAccountBalanceAndName", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountBalanceAndname(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountBalanceAndname(@RequestBody AccountCreation accountCreation)
	{
		try 
		{   
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountBalanceAndName = accountMasterService.getAccountBalanceAndName(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountBalanceAndName);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in updateBalnceLimitValues::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//created by ankit
	@RequestMapping(value = "/getAccountBalancAndName", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountBalancAndname(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountBalancAndname(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountBalanceAndName = accountMasterService.getAccountBalanceAndName(accountCreation);
			if(accountBalanceAndName != null && accountBalanceAndName.size() > 0 )
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountInfoList(accountBalanceAndName);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in updateBalnceLimitValues::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	//created by ankit
	
	
	@RequestMapping(value = "/getRegCustWithLinkAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getRegCustWithLinkAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getRegCustWithLinkAccount(@RequestBody AccountCreation accountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getRegCustWithLinkAccount(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getRegCustWitLinkAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getRegCustWitLinkAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getRegCustWitLinkAccount(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			List<AccountCreation> accountInfoList = accountMasterService.getRegCustWithLinkAccount(accountCreation);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountInfoList(accountInfoList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountTypeInfoBasedOnAccountType", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> getAccountTypeInfoBasedOnAccountTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	private ResponseEntity<?> getAccountTypeInfoBasedOnAccountTypeData(@RequestBody AccountTypeMaster accountTypeMaster) 
	{
		try 
		{
		
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			accountTypeMaster = accountTypeMasterService.getAccountTypeObject(accountTypeMaster);
			//Added Nuban Related changes Start
			if (accountTypeMaster!=null && accountTypeMaster.getStrNubanType()!=null && accountTypeMaster.getStrNubanType().trim().length()> 0) 
			{
				String strAccountTypeCode = accountTypeMaster.getStrAccountTypeCode();
				String strNubanSerialNumber = accountTypeMaster.getStrNubanSerialNumber();
				
				String lastAccountNumber = strAccountTypeCode + strNubanSerialNumber;
				accountTypeMaster.setStrLastAccNumber(lastAccountNumber);
				
				NUBANAccountDto nubanAccountDto = new NUBANAccountDto();				
				nubanAccountDto.setStrAccountType(accountTypeMaster.getStrAccountType());
				nubanAccountDto.setStrNubanType(accountTypeMaster.getStrNubanType().trim());
				nubanAccountDto.setStrParticipantId(accountTypeMaster.getStrParticipantId());
				NUBANAccountDto nubanAccountDto2 = nubanCodeConfigService.getAccountNo(nubanAccountDto);
				if (nubanAccountDto2.getStrAccountNo()!=null && nubanAccountDto2.getStrAccountNo().trim().length()>0)
				{
					String nubanAcNo = nubanAccountDto2.getStrAccountNo().trim();
					String updatedlastAccountNoStr = nubanAcNo.substring(6);
					accountTypeMaster.setStrLastAccNumber(updatedlastAccountNoStr);
				}				
			}
			else
			{
				String updatedlastAccountNoStr = Utils.getUpdatedAccNumber(accountTypeMaster.getStrLastAccNumber());
				accountTypeMaster.setStrLastAccNumber(updatedlastAccountNoStr);
			}
			//Added Nuban Related changes End
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeMaster);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	// new Api for approve account
	@RequestMapping(value = "/sendAccountNumber", method = RequestMethod.POST)
	public ResponseEntity<?> sendAccountNumber(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ProcessResponse sendAccountNumber(@RequestBody PreAccountMaster preAccountMaster) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
				int count = 0;
				String accountNo = "";
				String subject = "";
				String bodyMsg = "";

				int cnt = 0;
				String toEmailId = preAccountMaster.getStrEmailID();

				if ("Y".equalsIgnoreCase(preAccountMaster.getStrIsAccountNoRelated())) 
				{
					CustomerIdCreation customerIdCreation = new CustomerIdCreation();
					customerIdCreation.setStrCustId(preAccountMaster.getCust_id());
					customerIdCreation.setStrMobileNo(preAccountMaster.getStrMobileNo());

					// calling customer info
					// getCustomerInformation
					CustomerIdCreation customerIdCreationObj = customerIDCreationServiceImpl.getCustomerInformation(customerIdCreation);
					AccountCreation accountCreation = new AccountCreation();
					accountCreation.setStrCustId(customerIdCreationObj.getStrCustId());
					accountCreation.setStrAccountType(preAccountMaster.getStrAccountType());
					accountCreation.setStrFirstName(customerIdCreationObj.getStrFirstName());
					accountCreation.setStrLastName(customerIdCreationObj.getStrLastName());
					accountCreation.setStrMiddleName(customerIdCreationObj.getStrMiddleName());
					accountCreation.setStrDOB(customerIdCreationObj.getStrDOB());
					accountCreation.setStrMobileNo(customerIdCreationObj.getStrMobileNo());
					accountCreation.setStrGender(customerIdCreationObj.getStrGender());
					accountCreation.setStrEmailID(customerIdCreationObj.getStrEmailID());
					accountCreation.setStrIsInstantAccount("N");
					accountCreation.setStrPhoneCode(customerIdCreationObj.getStrPhoneCode());
					accountCreation.setStrPhoneNo(customerIdCreationObj.getStrPhoneNo());
					accountCreation.setStrCountry(customerIdCreationObj.getStrCountry());
					accountCreation.setStrState(customerIdCreationObj.getStrState());
					accountCreation.setStrCity(customerIdCreationObj.getStrCity());
					accountCreation.setStrPinCode(customerIdCreationObj.getStrPinCode());
					accountCreation.setStrAddressProofDocumentId(preAccountMaster.getStrAddressProofDocumentId());
					accountCreation.setStrAddressProofDocumentValue(preAccountMaster.getStrAddressProofDocumentValue());
					accountCreation.setStrIdentityProofDocumentId(preAccountMaster.getStrIdentityProofDocumentId());
					accountCreation.setStrIdentityProofDocumentValue(preAccountMaster.getStrIdentityProofDocumentValue());
					accountCreation.setStrParticipantID("6");
					AccountTransactionLimitation accountTransactionLimitation = new AccountTransactionLimitation();
					accountTransactionLimitation.setStrAccountType(accountCreation.getStrAccountType());

					AccountTransactionLimitation accountTransactionLimitationObj = accountTransactionLimitationService.getAccountTxnLimitBasedOnParam(accountTransactionLimitation);
					if (accountTransactionLimitation != null && accountTransactionLimitation.getStrID() != null)
					{
						accountCreation.setStrAvailableDailyLimit(accountTransactionLimitationObj.getStrDailyTxnLimit());
						accountCreation.setStrAvailableMonthlyLimit(accountTransactionLimitationObj.getStrMonthlyTxnLimit());
						accountCreation.setStrAvailableYearlyLimit(accountTransactionLimitationObj.getStrYearlyTxnLimit());
						accountCreation.setStrDailyTxnLimit(accountTransactionLimitationObj.getStrDailyTxnLimit());
						accountCreation.setStrMonthlyTxnLimit(accountTransactionLimitationObj.getStrMonthlyTxnLimit());
						accountCreation.setStrYearlyTxnLimit(accountTransactionLimitationObj.getStrYearlyTxnLimit());
						// accountCreation.setStrPerTxnLimit(Integer.valueOf(accountTransactionLimitation.getStrSingleTxnLimit()));
					}

					if (preAccountMaster.getAccountTypeCategory() != null && "C".equalsIgnoreCase(preAccountMaster.getAccountTypeCategory())) 
					{
						if (preAccountMaster.getStrCreditLimitCategory() != null && preAccountMaster.getStrCreditLimitCategory().trim().indexOf("-") != -1) 
						{
							String creditLimit[] = preAccountMaster.getStrCreditLimitCategory().split("-");
							if (creditLimit != null && creditLimit.length == 2) 
							{
								accountCreation.setStrCreditLimitCategory(creditLimit[0]);
								accountCreation.setStrCreditLimitAmount(Utils.stringToBigDecimal(creditLimit[1]));
								accountCreation.setStrAvailableCreditLimit(Utils.stringToBigDecimal(creditLimit[1]));
							}
						}
					}
					int tCount = 0;
					if (preAccountMaster.getStrGeneratedAccountNumber() != null && preAccountMaster.getStrGeneratedAccountNumber().trim().length() > 0) 
					{
						accountNo = preAccountMaster.getStrGeneratedAccountNumber();
						accountCreation.setStrAccountNumber(preAccountMaster.getStrGeneratedAccountNumber());
						accountCreation.setStrStatus("Active");
				//		accountCreation.setStrClosingBalance("0");
				//		accountCreation.setStrOpeningBalance("0");
						accountCreation.setStrLoadCount("0");
						accountCreation.setStrKycUpdateRequired("YES");
						accountCreation.setStrIsLinkedwithCard("N");// For Link not card with account.
				//		accountCreation.setStrTotalOutstandingBal("0");
						Date birthDate = dt.parse(accountCreation.getStrDOB());
						accountCreation.setBirthDate(birthDate);
						accountCreation.setStrDateOfCreation(new Date());
						accountCreation = accountMasterService.saveAccountInformation(accountCreation);
						if (accountCreation.getStrID() != null) 
						{
							// Added Changes for Nigeria based Start
							if ("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
							{
								AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
								accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType());
								boolean isCreditAcType = accountTypeMasterService.isCreditAccounType(accountTypeMaster);
								if (!isCreditAcType) 
								{
									TierAccountMaster tierAccountMaster = new TierAccountMaster();
									tierAccountMaster.setStrCustId(accountCreation.getStrCustId());
									tierAccountMaster.setStrAccountNo(accountCreation.getStrAccountNumber());
									tierAccountMaster.setStrAccountType(accountCreation.getStrAccountType());
									tierAccountMaster.setStrMobileNo(accountCreation.getStrMobileNo());
									tierAccountMaster.setStrCreatedBy(accountCreation.getStrCreatedBy());
									tierAccountMasterService.saveTierAccountMaster(tierAccountMaster);
								}

							}

							// Added KYC Details Start
							AccountKycDetails accountKycDetails = new AccountKycDetails();
							accountKycDetails = new AccountKycDetails();
							accountKycDetails.setDateOfSubmission(new Date());
							accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
							accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
							accountKycDetails.setStrCustId(accountCreation.getStrCustId());
							accountKycDetails.setStrMobileNo(accountCreation.getStrMobileNo());
							accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
							accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
							accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
							accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());
							
							if ("YES".equalsIgnoreCase(accountCreation.getStrKycUpdateRequired())) 
							{
								accountKycDetailsService.updateKycDetail(accountKycDetails);
							} else {
								accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
							}
							// Added KYC Details End
							AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
							accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType()); // Acount type always // save unique																				                 
							accountTypeMaster.setStrParticipantId(accountCreation.getStrParticipantID());
							accountTypeMaster = accountTypeMasterService.getAccountTypeObject(accountTypeMaster);
							if (accountTypeMaster.getStrIsAllowWallet().equalsIgnoreCase("Y")) // condition to create wallet
																								// based on allow wallet
							{
								// Added Sub Account Creation Start
								int subAccountresult = accountMasterService.createSubAccountForWallet(accountCreation);
								System.out.println("subAccountresult::" + subAccountresult);
								// Added Sub Account Creation End
							}
							// Added for Updating Last Account Number Start
							accountTypeMaster.setStrLastAccNumber(accountCreation.getStrAccountNumber());
							int i = accountTypeMasterService.updateLastAccountNumber(accountTypeMaster);
							System.out.println("Response of Updated Last Account Number::" + i);
							// Added for Updating Last Account Number End
						}
						QrInfo qrInfo = new QrInfo();
						qrInfo.setAccount_no(accountCreation.getStrAccountNumber());
						qrInfo.setMobile_no(accountCreation.getStrMobileNo());
						qrInfo.setAccount_name(accountCreation.getStrAccountHolderName());
						qrInfo.setAccount_type(accountCreation.getStrAccountType());
						qrCodeService.updateQrCodetoAccount(qrInfo);
						subject = "Account Creation Details";
						bodyMsg = "Dear User,<br/><br/> " + "Please find the below account number and user id : <br/> "
								+ "Account Number is : <b>" + accountNo + "</b> <br/> " + "User Id is: <b>"
								+ preAccountMaster.getStrMobileNo() + "</b>  <br/><br/><br/> "
								+ "Powered by AMS Technologies Pvt Ltd.";
						
						//added by ankit -to send email-
						EmailTemplate emailTemplate = new EmailTemplate();
						emailTemplate.setStrFrom("contactus@amstechnologies.com");
						emailTemplate.setStrTo(toEmailId);
						emailTemplate.setStrSubject(subject);
						emailTemplate.setStrText(bodyMsg);
						emailTemplate.setStrBcc("ssoni@amstechnologies.com");
						String result = emailService.sendMessageWithAttachment(emailTemplate);
						if (result != null) {
							processResponse.setCode("S0000");
							processResponse.setCode("Successfully");
							EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
							return ResponseEntity.ok(encryptProcessResponse);
//							return processResponse;
						}
					} 
					else 
					{
						accountNo = preAccountMaster.getStrAccountNumber();
						accountCreation.setStrAccountNumber(preAccountMaster.getStrAccountNumber());
						accountCreation.setStrKycUpdateRequired("YES");
						/*
						 * Date birthDate = dt.parse(accountCreation.getStrDOB());
						 * accountCreation.setBirthDate(birthDate);
						 */
						String strDOB = accountCreation.getStrDOB();
						if (strDOB != null && !strDOB.isEmpty()) 
						{
							Date birthDate = dt.parse(strDOB);
							accountCreation.setBirthDate(birthDate);
						}
						tCount = accountMasterService.updateAccountCreationFromInstanceAccount(accountCreation);
						if (tCount > 0) 
						{
							// Added KYC Details for updation Start
							AccountKycDetails accountKycDetails = new AccountKycDetails();
							accountKycDetails.setStrParticipantID(accountCreation.getStrParticipantID());
							accountKycDetails.setStrAccountType(accountCreation.getStrAccountType());
							accountKycDetails.setStrCustId(accountCreation.getStrAccountNumber());
							accountKycDetails.setStrMobileNo(accountCreation.getStrMobileNo());
							accountKycDetails.setStrAddressProofDocumentType(accountCreation.getStrAddressProofDocumentId());
							accountKycDetails.setStrAddressDocumentValue(accountCreation.getStrAddressProofDocumentValue());
							accountKycDetails.setStrIdentityProofDocumentType(accountCreation.getStrIdentityProofDocumentId());
							accountKycDetails.setStrIdentityProofDocumentValue(accountCreation.getStrIdentityProofDocumentValue());

							// Added for instance account Start
							if (accountCreation.getStrIsInstantAccount() != null && accountCreation.getStrIsInstantAccount().trim().equalsIgnoreCase("N")) 
							{
								// accountKycDetails =
								// accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
								if ("YES".equalsIgnoreCase(accountCreation.getStrKycUpdateRequired())) 
								{
									cnt = accountKycDetailsService.updateKycDetail(accountKycDetails);
								} else 
								{
									accountKycDetails = accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
									if (accountKycDetails.getStrID() != null) {
										cnt = 1;
									}
								}

							} 
							else 
							{
								cnt = accountKycDetailsService.updateKycDetailsInfo(accountKycDetails);
							}
							// Added for instance account End
							// Added KYC Details for updation End
						}
					}
					if (cnt > 0) 
					{
						PreSubAccountMaster preSubAccountMaster = new PreSubAccountMaster();
						preSubAccountMaster.setStrMobileNo(preAccountMaster.getStrMobileNo());
						preSubAccountMaster.setStrAccountType(preAccountMaster.getStrAccountType());
						preSubAccountMaster.setStrIsAccountNoCreated("Y"); // Account Number Creation
						preSubAccountMasterService.updateIsAccountNoCreatedField(preSubAccountMaster);
					}
				} 
				else 
				{
					CustomerIdMap customerIdMap = mapper.readValue(preAccountMaster.getCustomerIdMap(),CustomerIdMap.class);
					CustomerIdCreation customerIDCreation = new CustomerIdCreation();
					System.out.println(customerIdMap);

					String action = customerIdMap.getStrAction();
					String julianYear = customerIdMap.getStrYear();
					String customerID = customerIdMap.getStrCustID();
					String julianDate = customerIdMap.getStrJulianDate();
					customerIDCreation.setStrAction(action);
					customerIDCreation.setStrCustId(customerID);
					customerIDCreation.setStrJulianYear(julianYear);
					customerIDCreation.setStrJulianDate(julianDate);

					// String participantId = sessionDTO.getParticipantid();
					PreAccountMaster preAccountMasterData = preAccountMasterService.getPreAccountMaster(preAccountMaster);
					amsLogger.writeInfoLog("check preAccountMasterData::["+preAccountMasterData+"]");
					Date birthDate = preAccountMaster.getBirthDate();
					if (birthDate != null) {
						preAccountMaster.setStrDOB(dt.format(birthDate));
					}
					// customerIDCreation.setStrCreatedBy(sessionDTO.getLoginID());
					// customerIDCreation.setStrParticipantID(participantId);
					customerIDCreation.setStrKycUpdateRequired("YES");
					customerIDCreation.setStrFirstName(preAccountMasterData.getStrFirstName());
					customerIDCreation.setStrMiddleName(preAccountMasterData.getStrMiddleName());
					customerIDCreation.setStrLastName(preAccountMasterData.getStrLastName());
					customerIDCreation.setStrGender(preAccountMasterData.getStrGender());
					customerIDCreation.setStrDOB(preAccountMasterData.getStrDOB());
					customerIDCreation.setStrEmailID(preAccountMasterData.getStrEmailID());
					customerIDCreation.setStrPhoneCode(preAccountMasterData.getStrCountryCode());
					customerIDCreation.setStrMobileNo(preAccountMasterData.getStrMobileNo());

					int count2 = customerIdCreationConfigIF.updateCustId(customerIDCreation);
					if (count2 > 0) 
					{
						// Added KYC Details Start
						AccountKycDetails accountKycDetails = new AccountKycDetails();
						accountKycDetails = new AccountKycDetails();
						accountKycDetails.setDateOfSubmission(new Date());
						accountKycDetails.setStrParticipantID(customerIDCreation.getStrParticipantID());
						accountKycDetails.setStrCustId(customerIDCreation.getStrCustId());
						accountKycDetails.setStrMobileNo(customerIDCreation.getStrMobileNo());
						accountKycDetails.setStrAddressProofDocumentType(customerIDCreation.getStrAddressProofDocumentId());
						accountKycDetails.setStrAddressDocumentValue(customerIDCreation.getStrAddressProofDocumentValue());
						accountKycDetails.setStrIdentityProofDocumentType(customerIDCreation.getStrIdentityProofDocumentId());
						accountKycDetails.setStrIdentityProofDocumentValue(customerIDCreation.getStrIdentityProofDocumentValue());

						if ("YES".equalsIgnoreCase(customerIDCreation.getStrKycUpdateRequired())) 
						{
							accountKycDetailsService.updateKycDetail(accountKycDetails);
						} 
						else 
						{
							accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
						}
						// Added KYC Details End
					}

					if (count2 > 0) 
					{
						CustomerIdTable customerIdTable = new CustomerIdTable();
						customerIdTable.setStrAction(customerIDCreation.getStrAction());
						customerIdTable.setstrLastTxnSerialNo(customerIDCreation.getStrCustId());
						customerIdTable.setStrYear(customerIDCreation.getStrJulianYear());
						customerIdTable.setstrJulianDate(customerIDCreation.getStrJulianDate());
						// customerIdTable.setStrCreatedBy(sessionDTO.getLoginID());
						customerIdTable.setstrCreatedby(customerIDCreation.getStrAccountCreationDate());

						int upDatecount = customerIdTableService.updateCustIdTable(customerIdTable);
						amsLogger.writeInfoLog("check UpdateTableData::["+upDatecount+"]");
						if (upDatecount > 0) 
						{
							PreAccountMaster preAccountMasterObj = new PreAccountMaster();
							preAccountMasterObj.setStrMobileNo(preAccountMaster.getStrMobileNo());
							preAccountMasterObj.setIsCustIdCreated("Y"); // Customer Id Creation

							count = preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);

							subject = "Regarding to Customer Id";
							bodyMsg = "Dear User,<br/><br/> " + "Please find the below created Customer Id : <br/> "
									+ "Customer Id is : <b>" + customerIDCreation.getStrCustId() + "</br> <br/> "
									+ "Powered by AMS Technologies Pvt Ltd.";
						}
					}
				}
				if (count > 0) 
				{
					EmailTemplate emailTemplate = new EmailTemplate();
					emailTemplate.setStrFrom("contactus@amstechnologies.com");
					emailTemplate.setStrTo(toEmailId);
					emailTemplate.setStrSubject(subject);
					emailTemplate.setStrText(bodyMsg);
					emailTemplate.setStrBcc("ssoni@amstechnologies.com");
					String result = emailService.sendMessageWithAttachment(emailTemplate);
					if (result != null) 
					{
						processResponse.setCode("S0000");
						processResponse.setCode("Successfully");
						EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
						return ResponseEntity.ok(encryptProcessResponse);
//						return processResponse;
					}
					else
					{
						processResponse.setCode("E0000");
						processResponse.setStatus("Failed");
						processResponse.setMessage("Data Not Found.");
					}
				} 
				else {
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Data Not Retrived.");
				}
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
				amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
			}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//			return processResponse;
		}
	
	
	@RequestMapping(value = "/getAccoutBalanceList", method = RequestMethod.POST)
	public ResponseEntity<?> getAccoutBalanceList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccoutBalanceList(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			accountCreation.setDate(Utils.getLocalDate());
			accountCreation.setTime(Utils.getCurrentSqlTime());
			List<AccountCreation> accountInfoList = accountMasterService.getAccoutBalanceList(accountCreation);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("success");
				processResponse.setMessage("Data Fetched Successfully");
				processResponse.setAccountBalanceList(accountInfoList);
			}
			else {
				processResponse.setCode("E0000");
				processResponse.setStatus("failed");
				processResponse.setMessage("Error While Fetching Data");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountInfoForClosingAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfoForClosingAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountInfoForClosingAccount(@RequestBody AccountCreation accountCreation)
	{
		List<AccountMasterResponse> accountInfoList = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			accountInfoList = accountMasterService.getAccountInformationForClosingAccount(accountCreation);
			if (accountInfoList!=null) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
				return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		accountInfoList = new ArrayList<AccountMasterResponse>();
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccoutBalanceList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getAccoutBalanceListbyPagination(@RequestBody AccountCreation accountCreation,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			accountCreation.setDate(Utils.getLocalDate());
			accountCreation.setTime(Utils.getCurrentSqlTime());
			processResponse = accountMasterService.getAccoutBalanceListPagination(accountCreation,pageno,rwcount);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//added by ankit - for dashboard -
	@RequestMapping(value = "/getTotalAccounts", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTotalAccoutData(@RequestBody AccountCreation accountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			processWebResponse = accountMasterService.getTotalAccountCount(accountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	//added by ankit - for dashboard -
	
	//Create API for Account Balance Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/acctbalanceSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//	public ResponseEntity<?> getSearchAccountBalance(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	public ResponseEntity<?> getSearchAccountBalance(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
	        String keyword = requestBody.get("keyword");
	        if (keyword == null || keyword.isEmpty())
	        {
	            return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
	        }
	        
	        processWebResponse = accountMasterService.getacctBalanceSearchList(keyword,pageno, rwcount);
	        EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
			
		}
		catch(Exception e)
		{
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//Create API for View Or Edit Instant Account Search Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/ViewInstantAcctSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//		public ResponseEntity<?> viewEditInstantAcctSearch(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
		public ResponseEntity<?> viewEditInstantAcctSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
				
				String keyword = requestBody.get("keyword");
				if (keyword == null || keyword.isEmpty())
				{
				    return ResponseEntity.badRequest().body(null); 
				}
				processWebResponse = accountMasterService.getInstantAcctSearchList(keyword,pageno, rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
				return ResponseEntity.ok(encryptProcessResponse);
			}
			catch(Exception e)
			{
				processWebResponse.setMessage("Internal Server Error!");
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Error");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
}
