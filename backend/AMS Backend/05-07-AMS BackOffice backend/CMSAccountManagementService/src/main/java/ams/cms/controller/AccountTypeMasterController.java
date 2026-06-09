package ams.cms.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.config.CommonConstants;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountTransactionLimitation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.AccountTypeTierBasedLimit;
import ams.cms.services.AcTypeLrsTcsMasterService;
import ams.cms.services.AccountTransactionLimitationService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.services.AccountTypeTierBasedLimitService;
import ams.cms.services.MultiCurrencyWalletAccountTypeService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@RestController
@RequestMapping("/accountType")
public class AccountTypeMasterController 
{
	@Autowired
	AccountTypeMasterService accountTypeMasterService;
	
	@Autowired
	AccountTransactionLimitationService accountTransactionLimitationService;
	
	@Autowired
	AccountTypeTierBasedLimitService accountTypeTierBasedLimitService;
	
	@Autowired
	MultiCurrencyWalletAccountTypeService multiCurrencyWalletAccountTypeService;
	
	@Autowired
	AcTypeLrsTcsMasterService acTypeLrsTcsMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/saveAccountTypeInfo", method = RequestMethod.POST)
	public ResponseEntity<?> processToSaveAccountTypes(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToSaveAccountTypes(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		String result = null;
		try 
		{
			//Added by Prashant T - 05Oct2023 - For MultiCurrrency Support
	/*		if("Y".equalsIgnoreCase(accountTypeMaster.getStrIsMultiCurrencySupport().toUpperCase()))
			{
				List<MultiCurrencyWalletAccountTypeMaster> accountWisePriorityWalletList = accountTypeMaster.getAccountWisePriorityWallet();
				
				for (MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallet : accountWisePriorityWalletList) 
				{
					MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallets = new MultiCurrencyWalletAccountTypeMaster();
					accountWisePriorityWallets.setStrAccountType(accountTypeMaster.getStrAccountType());
					accountWisePriorityWallets.setStrCurrencyCode(accountWisePriorityWallet.getStrCurrencyCode());
					accountWisePriorityWallets.setStrPriority(accountWisePriorityWallet.getStrPriority());
					accountWisePriorityWallets.setStrCreatedDate(new Date());
					accountWisePriorityWallets.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
					multiCurrencyWalletAccountTypeService.insertEntryForAccountWisePriorityWallet(accountWisePriorityWallets);
				}
			}
		*/	
			//accountWisePriorityWalletService.batchEntryForAccountWisePriorityWallet(accountWisePriorityWalletList);
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			System.out.println("accountTypeMaster::"+accountTypeMaster);
			accountTypeMaster.setCreationDate(new Date());
			accountTypeMasterService.saveAccountTypeMaster(accountTypeMaster);
			
			//Added by Prashant to identify application for nigeria client on 10-May-2023 Start			
			if(!"NIGERIA".equalsIgnoreCase(CommonConstants.applicationName))
			{
				if (!"C".equalsIgnoreCase(accountTypeMaster.getStrAccountTypeCategory())) 
				{
					AccountTransactionLimitation accountTransactionLimitation = new AccountTransactionLimitation();	
					accountTransactionLimitation.setStrParticipantID(accountTypeMaster.getStrParticipantId());
					accountTransactionLimitation.setStrAccountType(accountTypeMaster.getStrAccountType());
					accountTransactionLimitation.setStrCreatedDate(new Date());
					accountTransactionLimitation.setStrSingleTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrSingleTxnLimit()));
					accountTransactionLimitation.setStrDailyTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyTxnLimit()));
					accountTransactionLimitation.setStrMonthlyTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrMonthlyTxnLimit()));
					accountTransactionLimitation.setStrYearlyTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrYearlyTxnLimit()));
					accountTransactionLimitation.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
					
					accountTransactionLimitationService.saveAccountTransactionLimitation(accountTransactionLimitation);
				}
			}
			else
			{
				List<AccountTypeTierBasedLimit> accountTypeTierBasedLimitList = new ArrayList<AccountTypeTierBasedLimit>();
				AccountTypeTierBasedLimit accountTypeTierBasedLimit1 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit1.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit1.setStrTierType("Tier1");
				accountTypeTierBasedLimit1.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit1()));
				accountTypeTierBasedLimit1.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit1()));
				accountTypeTierBasedLimit1.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit1);
				 
				AccountTypeTierBasedLimit accountTypeTierBasedLimit2 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit2.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit2.setStrTierType("Tier2");
				accountTypeTierBasedLimit2.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit2()));
				accountTypeTierBasedLimit2.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit2()));
				accountTypeTierBasedLimit2.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit2);
				
				AccountTypeTierBasedLimit accountTypeTierBasedLimit3 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit3.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit3.setStrTierType("Tier3");
				accountTypeTierBasedLimit3.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit3()));
				accountTypeTierBasedLimit3.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit3()));
				accountTypeTierBasedLimit3.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit3);
				
				accountTypeTierBasedLimitService.batchEntryForAccountTypeTierLimit(accountTypeTierBasedLimitList);
			}
			result = "success";
			return ResponseEntity.ok(result);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			result = "Exception while save AccountTypes:"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//Added by Prashant to identify application for nigeria client on 10-May-2023 End
	@RequestMapping(value = "/saveAccountTypeInformation", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedChargesAcountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedChargesAcountTypeWise(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			boolean isAlreadyExist = accountTypeMasterService.isAccounTypeAlreadyExist(accountTypeMaster);
			if(isAlreadyExist)
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Duplicate Account Type. Account Already Exist!");
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
			
			if (accountTypeMaster.getStrGLAccountType() !=null && accountTypeMaster.getStrGLAccountType().indexOf("-") !=-1) {
				String glAccType[] =  accountTypeMaster.getStrGLAccountType().split("-");
				accountTypeMaster.setStrGLAccountType(glAccType[0].trim());
				accountTypeMaster.setStrGLAccountNumber(glAccType[1].trim());
			}
			
			boolean isGLAlreadyExist = accountTypeMasterService.isGLAccountTypeAlreadyExist(accountTypeMaster);
			if(isGLAlreadyExist)
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Please Select Different GL Account Type!");
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
			
			double taxValue = 0d;
			if (accountTypeMaster.getStrIGST()!=null && accountTypeMaster.getStrIGST().trim().length() > 0)
			{
				String iGst = accountTypeMaster.getStrIGST().substring(0, accountTypeMaster.getStrIGST().lastIndexOf("%"));
				if(iGst != null && iGst.length() > 0)
				{
					taxValue = Double.parseDouble(iGst);
				}
			}
			else if(accountTypeMaster.getStrVAT()!=null && accountTypeMaster.getStrVAT().trim().length() > 0)
			{
				String vatValue = accountTypeMaster.getStrVAT().substring(0, accountTypeMaster.getStrVAT().lastIndexOf("%"));
				if(vatValue != null && vatValue.length() > 0)
				{
					taxValue = Double.parseDouble(vatValue);
				}
			}
			else
			{
				String cGst = accountTypeMaster.getStrCGST().substring(0, accountTypeMaster.getStrCGST().lastIndexOf("%"));
				String sGst = accountTypeMaster.getStrSGST().substring(0, accountTypeMaster.getStrSGST().lastIndexOf("%"));
				taxValue = Double.parseDouble(cGst) + Double.parseDouble(sGst);
			}
			accountTypeMaster.setStrTaxVal(taxValue+"");
				
			if("C".equalsIgnoreCase(accountTypeMaster.getStrCategoryType())) 
			{
				accountTypeMaster.setStrIsCreditType("Y");
			}
			
			
			accountTypeMaster.setStrAccNumLength("14");
			if (accountTypeMaster.getStrAccNumLength() != null && accountTypeMaster.getStrAccNumLength().trim().length() > 0) 
			{
				if (accountTypeMaster.getStrAccNumStartDigit() != null && accountTypeMaster.getStrAccNumStartDigit().trim().length() > 0) 
				{
					String accNumber = Utils.getGeneratedAcNumber(accountTypeMaster.getStrAccNumLength(), accountTypeMaster.getStrAccNumStartDigit());
					accountTypeMaster.setStrLastAccNumber(accNumber);
				}
				
				
			}
			if ("Y".equalsIgnoreCase(accountTypeMaster.getStrIsNubanconfigure())) 
			{
				accountTypeMaster.setStrNubanSerialNumber("0000000");
			    String accLength = accountTypeMaster.getStrAccountTypeCode() + accountTypeMaster.getStrNubanSerialNumber() + "1";
			    accountTypeMaster.setStrAccNumLength(accLength);
			    
			    int accountNumber = accountTypeMaster.getStrAccNumLength().length();
				
				 accountTypeMaster.setStrAccNumLength(String.valueOf(accountNumber));
				 
				 accountTypeMaster.setStrLastAccNumber(null);
				 accountTypeMaster.setStrAccNumStartDigit(null);
			}
			else if("N" .equalsIgnoreCase(accountTypeMaster.getStrIsNubanconfigure())) 
			{
				accountTypeMaster.setStrNubanSerialNumber(null);
			    accountTypeMaster.setStrNubanType(null);
			    accountTypeMaster.setStrAccountTypeCode(null);
				}
			accountTypeMaster.setStrAccountTypeCategory(accountTypeMaster.getStrCategoryType());
			accountTypeMaster.setCreationDate(new Date());
			accountTypeMasterService.saveAccountTypeMaster(accountTypeMaster);
	/*		
			if("Y".equalsIgnoreCase(accountTypeMaster.getStrLRS().toUpperCase()))
			{
				AcTypeLrsTcsMaster acTypeLrsTcsMaster = new AcTypeLrsTcsMaster();
				if("Y".equalsIgnoreCase(accountTypeMaster.getIsChannel().toUpperCase()))
				{
					List<AcTypeLrsTcsMaster> acTypeLrsTcsMasterslist = accountTypeMaster.getAcTypeLrsTcsMasterList();
					for(AcTypeLrsTcsMaster acTypeLrsTcsMasters : acTypeLrsTcsMasterslist)
					{
						acTypeLrsTcsMasters.setStrParticipantId(accountTypeMaster.getStrParticipantId());
						acTypeLrsTcsMasters.setStrAccountType(accountTypeMaster.getStrAccountType());
				// 		acTypeLrsTcsMasters.setStrChannelCode(accountTypeMaster.getStrChannelCode());
				//		acTypeLrsTcsMasters.setStrLrs(accountTypeMaster.getStrLrs());
				//		acTypeLrsTcsMasters.setStrTcs(accountTypeMaster.getStrTcs());
						acTypeLrsTcsMasters.setStrCreatedby(accountTypeMaster.getStrCreatedBy());
						acTypeLrsTcsMaster = acTypeLrsTcsMasterService.addLrsTcs(acTypeLrsTcsMasters);
					}
				}
				else
				{
					acTypeLrsTcsMaster.setStrParticipantId(accountTypeMaster.getStrParticipantId());
					acTypeLrsTcsMaster.setStrAccountType(accountTypeMaster.getStrAccountType());
					acTypeLrsTcsMaster.setStrLrs(accountTypeMaster.getStrLrs());
					acTypeLrsTcsMaster.setStrTcs(accountTypeMaster.getStrTcs());
					acTypeLrsTcsMaster.setStrCreatedby(accountTypeMaster.getStrCreatedBy());
					acTypeLrsTcsMaster = acTypeLrsTcsMasterService.addLrsTcs(acTypeLrsTcsMaster);
				}
			}
		*/	
	/*	
			//Added by Prashant T - 05Oct2023 - For MultiCurrrency Support
			if("Y".equalsIgnoreCase(accountTypeMaster.getStrIsMultiCurrencySupport().toUpperCase()))
			{
				List<MultiCurrencyWalletAccountTypeMaster> accountWisePriorityWalletList = accountTypeMaster.getAccountWisePriorityWallet();
				
				for (MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallet : accountWisePriorityWalletList) 
				{
					MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallets = new MultiCurrencyWalletAccountTypeMaster();
					accountWisePriorityWallets.setStrAccountType(accountTypeMaster.getStrAccountType());
					accountWisePriorityWallets.setStrCurrencyCode(accountWisePriorityWallet.getStrCurrencyCode());
					accountWisePriorityWallets.setStrPriority(accountWisePriorityWallet.getStrPriority());
					accountWisePriorityWallets.setStrCreatedDate(new Date());
					accountWisePriorityWallets.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
					multiCurrencyWalletAccountTypeService.insertEntryForAccountWisePriorityWallet(accountWisePriorityWallets);
				}
			}
			//accountWisePriorityWalletService.batchEntryForAccountWisePriorityWallet(accountWisePriorityWalletList);
			
		*/	
			//Added by Prashant to identify application for nigeria client on 10-May-2023 Start			
			if(!"NIGERIA".equalsIgnoreCase(CommonConstants.applicationName))
			{
				if (!"C".equalsIgnoreCase(accountTypeMaster.getStrAccountTypeCategory())) 
				{
					AccountTransactionLimitation accountTransactionLimitation = new AccountTransactionLimitation();	
					accountTransactionLimitation.setStrParticipantID(accountTypeMaster.getStrParticipantId());
					accountTransactionLimitation.setStrAccountType(accountTypeMaster.getStrAccountType());
					accountTransactionLimitation.setStrCreatedDate(new Date());
					accountTransactionLimitation.setStrSingleTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrSingleTxnLimit()));
					accountTransactionLimitation.setStrDailyTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyTxnLimit()));
					accountTransactionLimitation.setStrMonthlyTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrMonthlyTxnLimit()));
					accountTransactionLimitation.setStrYearlyTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrYearlyTxnLimit()));
					accountTransactionLimitation.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
					
					accountTransactionLimitationService.saveAccountTransactionLimitation(accountTransactionLimitation);
				}
			}
			else
			{
				List<AccountTypeTierBasedLimit> accountTypeTierBasedLimitList = new ArrayList<AccountTypeTierBasedLimit>();
				AccountTypeTierBasedLimit accountTypeTierBasedLimit1 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit1.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit1.setStrTierType("Tier1");
				accountTypeTierBasedLimit1.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit1()));
				accountTypeTierBasedLimit1.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit1()));
				accountTypeTierBasedLimit1.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit1);
				 
				AccountTypeTierBasedLimit accountTypeTierBasedLimit2 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit2.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit2.setStrTierType("Tier2");
				accountTypeTierBasedLimit2.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit2()));
				accountTypeTierBasedLimit2.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit2()));
				accountTypeTierBasedLimit2.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit2);
				
				AccountTypeTierBasedLimit accountTypeTierBasedLimit3 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit3.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit3.setStrTierType("Tier3");
				accountTypeTierBasedLimit3.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit3()));
				accountTypeTierBasedLimit3.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit3()));
				accountTypeTierBasedLimit3.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit3);
				
				accountTypeTierBasedLimitService.batchEntryForAccountTypeTierLimit(accountTypeTierBasedLimitList);
			}
			// result = "success";
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			result = "Exception while save AccountTypes:"+e.getMessage();
			processWebResponse.setResult(result);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//Added by Prashant to identify application for nigeria client on 10-May-2023 End
		
	
	@RequestMapping(value = "/getAccountType", method = RequestMethod.GET)
	public ResponseEntity<?> processToGetAccountTypeList()
	{
		try 
		{
			List<AccountTypeMaster> listData = accountTypeMasterService.getAllAccountTypeMasterList();
			return ResponseEntity.ok(listData);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return ResponseEntity.ok("{}");
	}
	
	
	@GetMapping("/getAccountType/pagination/{pageno}/{rwcount}")
//	public ResponseEntity<?> getSelectedChargesAcountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	public ResponseEntity<Object> getGLpagination(@PathVariable long pageno, @PathVariable long rwcount) {
		
		return accountTypeMasterService.getAccountTypePaginationData(pageno, rwcount);
	}
	

	@RequestMapping(value = "/getAccntType", method = RequestMethod.GET)
//	public ResponseEntity<?> getSelectedChargesAcountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	public ResponseEntity<?> processToGetAccounttypeList()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getAllAccountTypeMasterList();
			if(listData != null && listData.size() > 0) {
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved");
			processWebResponse.setAccountTypeMasterlistData(listData);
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
	
	@RequestMapping(value = "/getNonCreditAccounType", method = RequestMethod.POST)
	public ResponseEntity<?> getNonCreditAccounTypeObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNonCreditAccounTypeObject(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getNonCreditAccounTypeObject(accountTypeMaster);
			if ( listData != null && listData.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(listData);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("{}");
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getNonCrditAccounType", method = RequestMethod.POST)
	public ResponseEntity<?> getNonCrditAccounTypeObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNonCrditAccounTypeObject(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getNonCreditAccounTypeObject(accountTypeMaster);
			if ( listData != null && listData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved");
				processWebResponse.setAccountTypeMasterlistData(listData);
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
	
	@RequestMapping(value = "/getACTypeListByParticipntWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAcccountTypeListByParticipntWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAcccountTypeListByParticipntWise(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			String participantId = accountTypeMaster.getStrParticipantId();
			List<AccountTypeMaster> accountTypeMastersList = accountTypeMasterService.getAccountTypeMastersByParticipantWise(accountTypeMaster);
			if (accountTypeMastersList != null && accountTypeMastersList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved");
				processWebResponse.setAccountTypeMasterlistData(accountTypeMastersList);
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
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getACTypeListByParticipantWise", method = RequestMethod.POST)
	//public ResponseEntity<?> getAcccountTypeListByParticipantWise(@RequestBody AccountTypeMaster accountTypeMaster)
	public ResponseEntity<?> getAcccountTypeListByParticipantWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> accountTypeMastersList = accountTypeMasterService.getAccountTypeMastersByParticipantWise(accountTypeMaster);
			if (accountTypeMastersList != null && accountTypeMastersList.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeMastersList);
		  		return ResponseEntity.ok(encryptProcessResponse);
//				return ResponseEntity.ok(accountTypeMastersList);
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(null);
	}
	
	//deprecated for pagination
	@RequestMapping(value = "/getACTypeListByParticiptWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccntTypeListByParticipatWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccntTypeListByParticipatWise(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> accountTypeMastersList = accountTypeMasterService.getAccountTypeMastersByParticipantWise(accountTypeMaster);
			if (accountTypeMastersList != null && accountTypeMastersList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeMasterlistData(accountTypeMastersList);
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
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	//new one for pagination
	@RequestMapping(value = "/getACTypeListByParticiptWise/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAccntTypeListByParticipatWisePaginationData(HttpServletRequest request, @RequestBody PayloadRequest req
			,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getAccntTypeListByParticipatWisePaginationData(@RequestBody AccountTypeMaster accountTypeMaster,
//			@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			//List<AccountTypeMaster> accountTypeMastersList = accountTypeMasterService.getAccountTypeMastersByParticipantWise(accountTypeMaster);
			List<AccountTypeMaster> accountTypeMastersList = accountTypeMasterService.getAccountTypeMastersByParticipantWisePaginationData(
					accountTypeMaster,pageno,rwcount);
			if (accountTypeMastersList != null && accountTypeMastersList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeMasterlistData(accountTypeMastersList);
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
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getSingleAccountType", method = RequestMethod.POST)
	public ResponseEntity<?> processToGetSingleAccountTypeObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToGetSingleAccountTypeObject(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			accountTypeMaster = accountTypeMasterService.getAccountTypeObject(accountTypeMaster);
			if (accountTypeMaster.getStrID() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeMaster);
		  		return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(accountTypeMaster);
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(null);
	}
	
	@RequestMapping(value = "/isAccountTypeExist", method = RequestMethod.POST)
	public ResponseEntity<?> isAccountTypeAlreadyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isAccountTypeAlreadyExist(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		Boolean isAccountExist = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			isAccountExist = accountTypeMasterService.isAccounTypeAlreadyExist(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isAccountExist);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(isAccountExist);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isAccountExist);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isAccountTypeExists", method = RequestMethod.POST)
	public ResponseEntity<?> isAccountTypeAlreadyExists(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isAccountTypeAlreadyExists(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		Boolean isAccountExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			isAccountExist = accountTypeMasterService.isAccounTypeAlreadyExist(accountTypeMaster);
			if(isAccountExist) {
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved");
			processWebResponse.setIsAccountExist(String.valueOf(isAccountExist));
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getLastAccounNumber", method = RequestMethod.POST)
	public ResponseEntity<?> getLastAccounNumberBasedOnAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLastAccounNumberBasedOnAccountType(@RequestBody String accountType)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String accountType = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			result = accountTypeMasterService.getLastAccounNumberBasedOnAccountType(accountType);
			if (result != null) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		  		return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(result);
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			result = "Exception while save AccountTypes:"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	//Abhishek T-Start
	@RequestMapping(value = "/getYCreditAccounType", method = RequestMethod.POST)
	public ResponseEntity<?> getYCreditAccounTypeObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getYCreditAccounTypeObject(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getYCreditAccounTypeObject(accountTypeMaster);
			if ( listData != null && listData.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(listData);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("{}");
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//Abhishek T-End
	
	//Added by prashant for revolving credit account type
	@RequestMapping(value = "/getCreditAccountType", method = RequestMethod.POST)
	public ResponseEntity<?> getCreditAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCreditAccountType(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getCreditAccounTypeObject(accountTypeMaster);
			if (listData != null && listData.size() > 0)
			{
			
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(listData);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("{}");
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//End
	
	@RequestMapping(value = "/updateIsRevolvingCreditFromMcc", method = RequestMethod.POST)
	public ResponseEntity<?> updateIsRevolvingCreditFromMcc(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateIsRevolvingCreditFromMcc(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		int resultCount = 0;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			resultCount = accountTypeMasterService.updateIsRevolvingCreditFromMcc(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateIsRevolvingCredit", method = RequestMethod.POST)
	public ResponseEntity<?> updateIsRevolvingCredit(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateIsRevolvingCredit(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		int resultCount = 0;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			resultCount = accountTypeMasterService.updateIsRevolvingCredit(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//created by ankit
	@RequestMapping(value = "/getAccDescription", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountDescription(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountDescription(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> accountDescription = accountTypeMasterService.getAccountDescription(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountDescription);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//created by ankit
	
	
	@RequestMapping(value = "/isGLAccountTypeExist", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountTypeAlreadyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountTypeAlreadyExist(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		Boolean isGLAccountTypeExist = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			isGLAccountTypeExist = accountTypeMasterService.isGLAccountTypeAlreadyExist(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountTypeExist);
	  		return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountTypeExist);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/isGLAccountTypeExists", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountTypeAlreadyExists(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountTypeAlreadyExists(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		Boolean isGLAccountTypeExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			isGLAccountTypeExist = accountTypeMasterService.isGLAccountTypeAlreadyExist(accountTypeMaster);
			if(isGLAccountTypeExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved");
			processWebResponse.setIsGLAccountTypeExist(String.valueOf(isGLAccountTypeExist));
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountTypeMasterDetailsBasedOnAccountType", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeMasterDetailsBasedOnAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeMasterDetailsBasedOnAccountType(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> accountTypeMaster2 = accountTypeMasterService.getAccountTypeMasterDetailsBasedOnAccountType(accountTypeMaster);
			
			if (accountTypeMaster2 != null && accountTypeMaster2.size() > 0)
			{
				accountTypeMaster = accountTypeMaster2.get(0);
				
				Date creationDate = accountTypeMaster.getCreationDate();
				if(creationDate != null)
				{
					String strDate = Utils.simpleDateFormat.format(creationDate);
					accountTypeMaster.setCreationDate(creationDate);
				}
			AccountTypeTierBasedLimit accountTypeTierBasedLimit = new AccountTypeTierBasedLimit();
			accountTypeTierBasedLimit.setStrAccountType(accountTypeMaster.getStrAccountType());
			accountTypeTierBasedLimit.setStrAccountNo(accountTypeMaster.getStrLastAccNumber());
			
			//accountTypeTierBasedLimit = accountTypeTierBasedLimitService.getTierBasedLimits(accountTypeTierBasedLimit);
			List<AccountTypeTierBasedLimit> accountTypeTierBasedLimit1 = accountTypeTierBasedLimitService.getTiersLimitsBasedonAccountType(accountTypeTierBasedLimit);
			
			if(accountTypeTierBasedLimit1!=null)
			{
				accountTypeMaster.setStrCumulativeBalanceLimit1(accountTypeTierBasedLimit1.get(0).getStrCumulativeBalanceLimit().toPlainString());
				accountTypeMaster.setStrDailyCumulativeTxnLimit1(accountTypeTierBasedLimit1.get(0).getStrDailyCumulativeTxnLimit().toPlainString());
				accountTypeMaster.setStrCumulativeBalanceLimit2(accountTypeTierBasedLimit1.get(1).getStrCumulativeBalanceLimit().toPlainString());
				accountTypeMaster.setStrDailyCumulativeTxnLimit2(accountTypeTierBasedLimit1.get(1).getStrDailyCumulativeTxnLimit().toPlainString());
				accountTypeMaster.setStrCumulativeBalanceLimit3(accountTypeTierBasedLimit1.get(2).getStrCumulativeBalanceLimit().toPlainString());
				accountTypeMaster.setStrDailyCumulativeTxnLimit3(accountTypeTierBasedLimit1.get(2).getStrDailyCumulativeTxnLimit().toPlainString());
			}
			
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeMaster2);
	  		return ResponseEntity.ok(encryptProcessResponse);
			
		} 
		catch (Exception e) {
			System.out.println("AccountTypeMasterController.getAccountTypeMasterDetailsBasedOnAccountType()"+e);
			e.printStackTrace();
		}
		
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/getAccountTypeMasterDetailsBasedonAccountType", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeMasterDetailsBasedonAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeMasterDetailsBasedonAccountType(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> accountTypeMaster2 = accountTypeMasterService.getAccountTypeMasterDetailsBasedOnAccountType(accountTypeMaster);
			
			if (accountTypeMaster2 != null && accountTypeMaster2.size() > 0)
			{
				accountTypeMaster = accountTypeMaster2.get(0);
				
				Date creationDate = accountTypeMaster.getCreationDate();
				if(creationDate != null)
				{
					String strDate = Utils.simpleDateFormat.format(creationDate);
					accountTypeMaster.setCreationDate(creationDate);
				}
			AccountTypeTierBasedLimit accountTypeTierBasedLimit = new AccountTypeTierBasedLimit();
			accountTypeTierBasedLimit.setStrAccountType(accountTypeMaster.getStrAccountType());
			accountTypeTierBasedLimit.setStrAccountNo(accountTypeMaster.getStrLastAccNumber());
			
			//accountTypeTierBasedLimit = accountTypeTierBasedLimitService.getTierBasedLimits(accountTypeTierBasedLimit);
			List<AccountTypeTierBasedLimit> accountTypeTierBasedLimit1 = accountTypeTierBasedLimitService.getTiersLimitsBasedonAccountType(accountTypeTierBasedLimit);
			
			if(accountTypeTierBasedLimit1!=null)
			{
				accountTypeMaster.setStrCumulativeBalanceLimit1(accountTypeTierBasedLimit1.get(0).getStrCumulativeBalanceLimit().toPlainString());
				accountTypeMaster.setStrDailyCumulativeTxnLimit1(accountTypeTierBasedLimit1.get(0).getStrDailyCumulativeTxnLimit().toPlainString());
				accountTypeMaster.setStrCumulativeBalanceLimit2(accountTypeTierBasedLimit1.get(1).getStrCumulativeBalanceLimit().toPlainString());
				accountTypeMaster.setStrDailyCumulativeTxnLimit2(accountTypeTierBasedLimit1.get(1).getStrDailyCumulativeTxnLimit().toPlainString());
				accountTypeMaster.setStrCumulativeBalanceLimit3(accountTypeTierBasedLimit1.get(2).getStrCumulativeBalanceLimit().toPlainString());
				accountTypeMaster.setStrDailyCumulativeTxnLimit3(accountTypeTierBasedLimit1.get(2).getStrDailyCumulativeTxnLimit().toPlainString());
			}
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retreived.");
			processWebResponse.setAccountTypeMaster2(accountTypeMaster2);
		}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
			
		} 
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("AccountTypeMasterController.getAccountTypeMasterDetailsBasedOnAccountType()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/updateAccountTypeDetails", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccountTypeDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateAccountTypeDetails(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			int count = accountTypeMasterService.updateAccountTypeDetails(accountTypeMaster);
			if(count > 0)
			{
				
				AccountTypeTierBasedLimit accountTypeTierBasedLimit = new AccountTypeTierBasedLimit();
				accountTypeTierBasedLimit = new AccountTypeTierBasedLimit();
				accountTypeTierBasedLimit.setStrAccountType(accountTypeMaster.getStrAccountType());
				
				List<AccountTypeTierBasedLimit> accountTypeTierBasedLimitList = new ArrayList<AccountTypeTierBasedLimit>();
				AccountTypeTierBasedLimit accountTypeTierBasedLimit1 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit1.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit1.setStrTierType("Tier1");
				accountTypeTierBasedLimit1.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit1()));
				accountTypeTierBasedLimit1.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit1()));
				//accountTypeTierBasedLimit1.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit1);
				 
				AccountTypeTierBasedLimit accountTypeTierBasedLimit2 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit2.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit2.setStrTierType("Tier2");
				accountTypeTierBasedLimit2.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit2()));
				accountTypeTierBasedLimit2.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit2()));
				//accountTypeTierBasedLimit2.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit2);
				
				AccountTypeTierBasedLimit accountTypeTierBasedLimit3 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit3.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit3.setStrTierType("Tier3");
				accountTypeTierBasedLimit3.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit3()));
				accountTypeTierBasedLimit3.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit3()));
				//accountTypeTierBasedLimit3.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit3);
				
				accountTypeTierBasedLimitService.batchUpdateEntryForAccountTypeTierLimit(accountTypeTierBasedLimitList);
				
				if(accountTypeTierBasedLimitList!= null)
				{
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(count +"");
			  		return ResponseEntity.ok(encryptProcessResponse);
					//return ResponseEntity.ok(count +"");
				}
			}
			
		}
		catch (Exception e) {
			System.out.println("AccountTypeMasterController.updateAccountTypeDetails()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateAccountTypDetails", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccountTypDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateAccountTypDetails(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
//			String participantId = sessionDTO.getParticipantid(); //need to send participant id In request
//			accountTypeMaster.setStrParticipantId(participantId);
			
			double taxValue = 0d;
			if (accountTypeMaster.getStrIGST()!=null && accountTypeMaster.getStrIGST().trim().length() > 0)
			{
				String iGst = accountTypeMaster.getStrIGST().substring(0, accountTypeMaster.getStrIGST().lastIndexOf("%"));
				taxValue = Double.parseDouble(iGst);
			}
			else
			{
				String cGst = accountTypeMaster.getStrCGST().substring(0, accountTypeMaster.getStrCGST().lastIndexOf("%"));
				String sGst = accountTypeMaster.getStrSGST().substring(0, accountTypeMaster.getStrSGST().lastIndexOf("%"));
				taxValue = Double.parseDouble(cGst) + Double.parseDouble(sGst);
			}
			accountTypeMaster.setStrTaxVal(taxValue+"");
			
			int count = accountTypeMasterService.updateAccountTypeDetails(accountTypeMaster);
			if(count > 0)
			{
				
				AccountTypeTierBasedLimit accountTypeTierBasedLimit = new AccountTypeTierBasedLimit();
				accountTypeTierBasedLimit = new AccountTypeTierBasedLimit();
				accountTypeTierBasedLimit.setStrAccountType(accountTypeMaster.getStrAccountType());
				
				List<AccountTypeTierBasedLimit> accountTypeTierBasedLimitList = new ArrayList<AccountTypeTierBasedLimit>();
				AccountTypeTierBasedLimit accountTypeTierBasedLimit1 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit1.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit1.setStrTierType("Tier1");
				accountTypeTierBasedLimit1.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit1()));
				accountTypeTierBasedLimit1.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit1()));
				//accountTypeTierBasedLimit1.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit1);
				 
				AccountTypeTierBasedLimit accountTypeTierBasedLimit2 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit2.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit2.setStrTierType("Tier2");
				accountTypeTierBasedLimit2.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit2()));
				accountTypeTierBasedLimit2.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit2()));
				//accountTypeTierBasedLimit2.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit2);
				
				AccountTypeTierBasedLimit accountTypeTierBasedLimit3 = new AccountTypeTierBasedLimit();
				
				accountTypeTierBasedLimit3.setStrAccountType(accountTypeMaster.getStrAccountType());
				accountTypeTierBasedLimit3.setStrTierType("Tier3");
				accountTypeTierBasedLimit3.setStrDailyCumulativeTxnLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrDailyCumulativeTxnLimit3()));
				accountTypeTierBasedLimit3.setStrCumulativeBalanceLimit(Utils.stringToBigDecimal(accountTypeMaster.getStrCumulativeBalanceLimit3()));
				//accountTypeTierBasedLimit3.setStrCreatedBy(accountTypeMaster.getStrCreatedBy());
				
				accountTypeTierBasedLimitList.add(accountTypeTierBasedLimit3);
				
				accountTypeTierBasedLimitService.batchUpdateEntryForAccountTypeTierLimit(accountTypeTierBasedLimitList);
				
				if(accountTypeTierBasedLimitList!= null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Update.");
					processWebResponse.setCount(count+"");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
			}
			
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("AccountTypeMasterController.updateAccountTypeDetails()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//----------------------------------------------
	
	@RequestMapping(value = "/getLastAcounNumber", method = RequestMethod.POST)
	public ResponseEntity<?> getLastAcounNumberBasedOnAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLastAcounNumberBasedOnAccountType(@RequestBody String accountType)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String accountType = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			result = accountTypeMasterService.getLastAccounNumberBasedOnAccountType(accountType);
			if (result != null) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setResult(result);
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
			e.printStackTrace();
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			result = "Exception while save AccountTypes:"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//Abhishek T-Start
	@RequestMapping(value = "/getYCrditAccounType", method = RequestMethod.POST)
	public ResponseEntity<?> getYCrditAccounTypeObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getYCrditAccounTypeObject(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getYCreditAccounTypeObject(accountTypeMaster);
			if ( listData != null && listData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeMasterlistData(listData);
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
		//return ResponseEntity.ok(processWebResponse);
	}
	//Abhishek T-End
	
	//Added by prashant for revolving credit account type
	@RequestMapping(value = "/getCrditAccountType", method = RequestMethod.POST)
	public ResponseEntity<?> getCrditAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCrditAccountType(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> listData = accountTypeMasterService.getCreditAccounTypeObject(accountTypeMaster);
			if (listData != null && listData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeMasterlistData(listData);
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
		//return ResponseEntity.ok(processWebResponse);
	}
	//End
	
	@RequestMapping(value = "/updteIsRevolvingCreditFromMcc", method = RequestMethod.POST)
	public ResponseEntity<?> updteIsRevolvingCreditFromMcc(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updteIsRevolvingCreditFromMcc(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		int resultCount = 0;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			resultCount = accountTypeMasterService.updateIsRevolvingCreditFromMcc(accountTypeMaster);
			if(resultCount > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCount(resultCount+"");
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/updteIsRevolvingCredit", method = RequestMethod.POST)
	public ResponseEntity<?> updteIsRevolvingCredit(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updteIsRevolvingCredit(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		int resultCount = 0;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			resultCount = accountTypeMasterService.updateIsRevolvingCredit(accountTypeMaster);
			if(resultCount > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCount(resultCount+"");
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
//		return ResponseEntity.ok(processWebResponse);
	}
	
	//created by ankit
	@RequestMapping(value = "/getAccDescrption", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountDescrption(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountDescrption(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			List<AccountTypeMaster> accountDescription = accountTypeMasterService.getAccountDescription(accountTypeMaster);
			if(accountDescription != null && accountDescription.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountTypeMasterlistData(accountDescription);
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
		//return ResponseEntity.ok(processWebResponse);
	}
	//created by ankit
	
	
	//added new for pagination
	@GetMapping("/getAccountTypes/pagination/{pageno}/{rwcount}")
	public ResponseEntity<Object> getAccountTypepagination(@PathVariable long pageno, @PathVariable long rwcount) {
		return accountTypeMasterService.getAccountTypePaginationData(pageno, rwcount);
	}
	
	@RequestMapping(value="/getAccountTyp/pagination/{pageno}/{rwcount}", method = RequestMethod.GET)
	public ResponseEntity<Object> getGLpagination(@PathVariable String pageno, @PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse= accountTypeMasterService.getAccountTypePaginationData(pageno, rwcount);
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	//created by ankit -for Dashboard- [working]
	@RequestMapping(value = "/getAllAccounTypeCountAndClosingBalance", method = RequestMethod.POST)
	public ResponseEntity<?> getAllAccountTypeCount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllAccountTypeCount(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			ProcessWebResponse allAccountTypeCount = accountTypeMasterService.getAllAccountTypeCount(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(allAccountTypeCount);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(allAccountTypeCount);
		}
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/getAccounTypeTransactionCount", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeCount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeCount(@RequestBody AccountTypeMaster accountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeMaster accountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeMaster.class);
			
			ProcessWebResponse allAccountTypeCount = accountTypeMasterService.getAccountTypeTransactionCount(accountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(allAccountTypeCount);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(allAccountTypeCount);
		}
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	//created by ankit -for Dashboard-
	
	//Search API for View Account Type Configuration Search
	@RequestMapping(value = "/getAccountTypeSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getTxnReportStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please check Insert Request Parameter!"); 
			}
			processWebResponse  = accountTypeMasterService.getAccountTypeSearchList(keyword,pageno, rwcount);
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
}
