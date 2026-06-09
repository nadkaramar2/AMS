package ams.cms.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.response.PreviousTierLimitResponse;
import ams.cms.config.CustomerIdCreationConfigIF;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountKycDetails;
import ams.cms.model.AccountStatement;
import ams.cms.model.CurrencyConversionTable;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdMap;
import ams.cms.services.AccountKycDetailsService;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AddressProofDocumentTypeMasterService;
import ams.cms.services.CustomerIDCreationService;
import ams.cms.services.IdentityProofDocumentTypeMasterServices;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/customerId")
public class CustomerMasterController
{
	@Autowired
	CustomerIDCreationService customerMasterService;
	
	@Autowired
	CustomerIdCreationConfigIF customerIdCreationConfigIF;
	
	@Autowired
	AccountKycDetailsService accountKycDetailsService;
	
	@Autowired
	AddressProofDocumentTypeMasterService addressProofDocumentTypeMasterService;
	
	@Autowired
	IdentityProofDocumentTypeMasterServices identityProofDocumentTypeMasterServices;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getCustomerId", method = RequestMethod.GET)
	//public ResponseEntity<?> processToGetAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
	public ResponseEntity<?> getCustomerId()
	{
		String result = null;
		try 
		{
			CustomerIdMap custIdMapData = customerIdCreationConfigIF.getCustId();
			
			if(custIdMapData != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(custIdMapData);
			  	return ResponseEntity.ok(encryptProcessResponse);		
			}
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getCustomerInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getCustomerInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCustomerInfo(@RequestBody CustomerIdCreation customerIdCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			CustomerIdCreation customerIdCreationObj = customerMasterService.getCustomerIdInfo(customerIdCreation);
			if(customerIdCreationObj != null)
			{
				Date birthDate = customerIdCreationObj.getBirthDate();
				if (birthDate!=null) 
				{
					String strDate = Utils.simpleDateFormat.format(birthDate);
					customerIdCreationObj.setStrDOB(strDate);
				}
				if (customerIdCreationObj.getStrTitle()==null) 
				{
					customerIdCreationObj.setStrTitle(" ");
				}
				
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrCustId(customerIdCreationObj.getStrCustId());
				accountKycDetails.setStrMobileNo(customerIdCreationObj.getStrMobileNo());
				
				accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
				if (accountKycDetails!=null && accountKycDetails.getStrID()!=null)
				{
					customerIdCreationObj.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
					customerIdCreationObj.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
					
					customerIdCreationObj.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
					customerIdCreationObj.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
					
					customerIdCreationObj.setStrIdeProofImage(accountKycDetails.getStrIdentityProofDocumentName());
					customerIdCreationObj.setStrAddProofImage(accountKycDetails.getStrAddressDocumentName());

					customerIdCreationObj.setStrBvnNumber(accountKycDetails.getStrBvnNumber());
					customerIdCreationObj.setStrTier1PassportPhotograph(accountKycDetails.getStrTier1PassportPhotograph());
					customerIdCreationObj.setStrTier2PassportPhotograph(accountKycDetails.getStrTier2PassportPhotograph());
				}
				
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setStrCustId(customerIdCreationObj.getStrCustId());
				
				List<AccountCreation> accountCreations = accountMasterService.getAccountInformationList(accountCreation);
				
				if (accountCreations!=null && accountCreations.size() > 0)
				{
					StringBuilder accountTypeBuilder = new StringBuilder();					
					for(AccountCreation accCreation: accountCreations)
					{
						String accountType = accCreation.getStrAccountType();
						if (accountTypeBuilder.length() > 0) 
						{
							accountTypeBuilder.append(",").append(accountType);
						}
						else
						{
							accountTypeBuilder.append(accountType);
						}
					}
					customerIdCreationObj.setStrAccountType(accountTypeBuilder.toString());
				}
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(customerIdCreationObj);
			  	return ResponseEntity.ok(encryptProcessResponse);		
			}			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}
	
	@RequestMapping(value = "/insertCustId", method = RequestMethod.POST)
	public ResponseEntity<?> insertCustId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> insertCustId(@RequestBody CustomerIdCreation customerIdCreation)
	{
		CustomerIdCreation customerIdCreation = new CustomerIdCreation();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			 int count = customerIdCreationConfigIF.updateCustId(customerIdCreation);
			 if (count > 0)
			 {
				//Added KYC Details Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setDateOfSubmission(new Date());
				
				accountKycDetails.setStrParticipantID(customerIdCreation.getStrParticipantID());
				accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
				
				accountKycDetails.setStrMobileNo(customerIdCreation.getStrMobileNo());
				
				accountKycDetails.setStrAddressProofDocumentType(customerIdCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(customerIdCreation.getStrAddressProofDocumentValue());
				accountKycDetails.setStrIdentityProofDocumentType(customerIdCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(customerIdCreation.getStrIdentityProofDocumentValue());
				
				if("YES".equalsIgnoreCase(customerIdCreation.getStrKycUpdateRequired()))
				{
					accountKycDetailsService.updateKycDetail(accountKycDetails);
				}
				else
				{
					accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
				}
				//Added KYC Details End	
			 }
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(customerIdCreation);
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}
	
	@RequestMapping(value = "/getcustomerdetailsbyId", method = RequestMethod.POST)
	public ResponseEntity<?> getcustomerdetailsbyId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getcustomerdetailsbyId(@RequestBody CustomerIdCreation customerIdCreation)
	{
		List<CustomerIdCreation> listData = new ArrayList<CustomerIdCreation>();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			listData = customerIdCreationConfigIF.getcustomerdetailsbyId(customerIdCreation);		
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(listData);
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}
	
	@RequestMapping(value = "/saveCustomerInfo", method = RequestMethod.POST)
	public ResponseEntity<?> processToSaveCustomerInfo(@RequestBody CustomerIdCreation customerIdCreation)
	{
		try {
			System.out.println("Inside saveCustomerInfo..........>>>>>");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("");
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}

	@RequestMapping(value = "/getCustByMobileNumber",method = RequestMethod.POST)
	public EncryptedResponse processToGetCustDetailsByMobileNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public CustomerIdCreation processToGetCustDetailsByMobileNo(@RequestBody String mobileNumber)
	{
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String mobileNumber = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			CustomerIdCreation customerIdCreation = customerMasterService.getCustomerIdInfoByMobile(mobileNumber);
			if(!(customerIdCreation.equals(null))) {
				EncryptedResponse encryptObject = EncryptProcessResponse.encryptObject(customerIdCreation);
				return encryptObject;
			}
		} catch(Exception e) {
			
		}
		return null;
		
	}
	
	@RequestMapping(value = "/getCustomerAccountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getCustomerAccountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCustomerAccountInfo(@RequestBody CustomerIdCreation customerIdCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			List<CustomerIdCreation> accountInfoList = customerMasterService.getCustomerAccountInfo(customerIdCreation);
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
	
	
	@RequestMapping(value = "/getCustomerAccountDetailsBasedOnCustId", method = RequestMethod.POST)
	public ResponseEntity<?> getCustomerAccountDetailsBasedOnCustId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCustomerAccountDetailsBasedOnCustId(@RequestBody CustomerIdCreation customerIdCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			List<CustomerIdCreation> customerIdCreation2 = customerMasterService.getCustomerAccountDetailsBasedOnCustId(customerIdCreation);
			
			if (customerIdCreation2!=null && customerIdCreation2.size() > 0)
			{
				customerIdCreation = customerIdCreation2.get(0);
				
				Date birthDate = customerIdCreation.getBirthDate();
				if (birthDate!=null) 
				{
					String strDate = Utils.simpleDateFormat.format(birthDate);
					customerIdCreation.setStrDOB(strDate);
				}			
					AccountKycDetails accountKycDetails = new AccountKycDetails();
					accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
					accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
			
			if (accountKycDetails!=null)
			{
				customerIdCreation.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
				customerIdCreation.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
				customerIdCreation.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
				customerIdCreation.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
			}	
			
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(customerIdCreation2);
		  	return ResponseEntity.ok(encryptProcessResponse);		
		}
		catch (Exception e) 
		{
			System.out.println("CustomerMasterController.getCustomerAccountDetailsBasedOnCustId()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}	
	
	
	
	

	@RequestMapping(value = "/updateCustomerAccountDetails", method = RequestMethod.POST)
	public ResponseEntity<?> updateCustomerAccountDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateCustomerAccountDetails(@RequestBody CustomerIdCreation customerIdCreation)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			int count = customerMasterService.updateCustomerAccountDetails(customerIdCreation);
			if(count > 0)
			{
				//Added KYC Details for update
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrParticipantID(customerIdCreation.getStrParticipantID());
				accountKycDetails.setStrMobileNo(customerIdCreation.getStrMobileNo());
				accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
								
				accountKycDetails.setStrAddressProofDocumentType(customerIdCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(customerIdCreation.getStrAddressProofDocumentValue());
				accountKycDetails.setStrIdentityProofDocumentType(customerIdCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(customerIdCreation.getStrIdentityProofDocumentValue());
			
				int cnt = accountKycDetailsService.updateKycDetailsInfoCustomerDetails(accountKycDetails);
				if (cnt > 0) 
				{
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cnt +"");
				  	return ResponseEntity.ok(encryptProcessResponse);		
				}
				//Added KYC Details for update
			
			}
			
		}
		catch (Exception e) {
			System.out.println("CustomerMasterController.updateCustomerAccountDetails()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}
	
	@RequestMapping(value = "/getActiveTier", method = RequestMethod.POST)
	public ResponseEntity<?> getActiveTier(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getActiveTier(@RequestBody String strMobileNo)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String strMobileNo = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			result = customerMasterService.getActiveTier(strMobileNo);
			if (result != null) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
			  	return ResponseEntity.ok(encryptProcessResponse);		
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			result = "Exception while save AccountTypes:"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);		
		
	}
	
	//----------------------------------------------------------------------------------------------------------------
	
	@RequestMapping(value = "/getCustmerId", method = RequestMethod.GET)
	public ResponseEntity<?> getCustmerId()
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			CustomerIdMap custIdMapData = customerIdCreationConfigIF.getCustId();
			
			if(custIdMapData != null)
			{
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setCustIdMapData(custIdMapData);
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
		
	}
	
	@RequestMapping(value = "/getCustmerInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getCustmerInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCustmerInfo(@RequestBody CustomerIdCreation customerIdCreation)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			CustomerIdCreation customerIdCreationObj = customerMasterService.getCustomerIdInfo(customerIdCreation);
			
			if(customerIdCreationObj != null)
			{
				Date birthDate = customerIdCreationObj.getBirthDate();
				if (birthDate!=null) 
				{
					String strDate = Utils.simpleDateFormat.format(birthDate);
					customerIdCreationObj.setStrDOB(strDate);
				}
				if (customerIdCreationObj.getStrTitle()==null) 
				{
					customerIdCreationObj.setStrTitle(" ");
				}
				
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrCustId(customerIdCreationObj.getStrCustId());
				accountKycDetails.setStrMobileNo(customerIdCreationObj.getStrMobileNo());
				
				accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
				if (accountKycDetails!=null && accountKycDetails.getStrID()!=null)
				{
					customerIdCreationObj.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
					customerIdCreationObj.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
					
					customerIdCreationObj.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
					customerIdCreationObj.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
					
					customerIdCreationObj.setStrIdeProofImage(accountKycDetails.getStrIdentityProofDocumentName());
					customerIdCreationObj.setStrAddProofImage(accountKycDetails.getStrAddressDocumentName());

					customerIdCreationObj.setStrBvnNumber(accountKycDetails.getStrBvnNumber());
					customerIdCreationObj.setStrTier1PassportPhotograph(accountKycDetails.getStrTier1PassportPhotograph());
					customerIdCreationObj.setStrTier2PassportPhotograph(accountKycDetails.getStrTier2PassportPhotograph());
				}
				
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setStrCustId(customerIdCreationObj.getStrCustId());
				
				List<AccountCreation> accountCreations = accountMasterService.getAccountInformationList(accountCreation);
				
				if (accountCreations!=null && accountCreations.size() > 0)
				{
					StringBuilder accountTypeBuilder = new StringBuilder();					
					for(AccountCreation accCreation: accountCreations)
					{
						String accountType = accCreation.getStrAccountType();
						if (accountTypeBuilder.length() > 0) 
						{
							accountTypeBuilder.append(",").append(accountType);
						}
						else
						{
							accountTypeBuilder.append(accountType);
						}
					}
					customerIdCreationObj.setStrAccountType(accountTypeBuilder.toString());
				}
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setCustomerIdCreation(customerIdCreationObj);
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
	}
	
	@RequestMapping(value = "/insertCstId", method = RequestMethod.POST)
	public ResponseEntity<?> insertCstId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> insertCstId(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			 int count = customerIdCreationConfigIF.updateCustId(customerIdCreation);
			 if (count > 0)
			 {
				//Added KYC Details Start
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setDateOfSubmission(new Date());
				
				accountKycDetails.setStrParticipantID(customerIdCreation.getStrParticipantID());
				accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
				
				accountKycDetails.setStrMobileNo(customerIdCreation.getStrMobileNo());
				
				accountKycDetails.setStrAddressProofDocumentType(customerIdCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(customerIdCreation.getStrAddressProofDocumentValue());
				accountKycDetails.setStrIdentityProofDocumentType(customerIdCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(customerIdCreation.getStrIdentityProofDocumentValue());
				
				if("YES".equalsIgnoreCase(customerIdCreation.getStrKycUpdateRequired()))
				{
					accountKycDetailsService.updateKycDetail(accountKycDetails);
				}
				else
				{
					accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
				}
				//Added KYC Details End	
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setCustomerIdCreation(customerIdCreation);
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
	}
	
	@RequestMapping(value = "/getcustmerdetailsbyId", method = RequestMethod.POST)
	public ResponseEntity<?> getcustmerdetailsbyId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getcustmerdetailsbyId(@RequestBody CustomerIdCreation customerIdCreation)
	{
		List<CustomerIdCreation> listData = new ArrayList<CustomerIdCreation>();
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			listData = customerIdCreationConfigIF.getcustomerdetailsbyId(customerIdCreation);	
			if(listData != null && listData.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCustomerIdCreationlist(listData);	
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
	}
	
	@RequestMapping(value = "/saveCustmerInfo", method = RequestMethod.POST)
	public ResponseEntity<?> procesToSaveCustomerInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> procesToSaveCustomerInfo(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			System.out.println("Inside saveCustomerInfo..........>>>>>");
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
				
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("");
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/getCustByMobileNumbr",method = RequestMethod.POST)
	public ResponseEntity<?> procesToGetCustDetailsByMobileNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ProcessWebResponse procesToGetCustDetailsByMobileNo(@RequestBody String mobileNumber)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String mobileNumber = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			CustomerIdCreation customerIdCreation = customerMasterService.getCustomerIdInfoByMobile(mobileNumber);
			if(!(customerIdCreation.equals(null))) {
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setCustomerIdCreation(customerIdCreation);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} catch(Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return processWebResponse;
		
	}
	
	@RequestMapping(value = "/getCustmerAccountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getCustmerAccountInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getCustmerAccountInfo(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			List<CustomerIdCreation> accountInfoList = customerMasterService.getCustomerAccountInfo(customerIdCreation);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCustomerIdCreationlist(accountInfoList);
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
	
	//created for pagination
	@RequestMapping(value = "/getCustmerAccountInfo/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getCustmerAccountInfoPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getCustmerAccountInfoPaginationData(@RequestBody CustomerIdCreation customerIdCreation,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			//List<CustomerIdCreation> accountInfoList = customerMasterService.getCustomerAccountInfo(customerIdCreation);
			processWebResponse = customerMasterService.getCustomerAccountInfoPaginationData(customerIdCreation,pageno,rwcount);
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
	
	@RequestMapping(value = "/getCustomerAcountDetailsBasedOnCustId", method = RequestMethod.POST)
	public ResponseEntity<?> getCustomerAcountDetailsBasedOnCustId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCustomerAcountDetailsBasedOnCustId(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			List<CustomerIdCreation> customerIdCreation2 = customerMasterService.getCustomerAccountDetailsBasedOnCustId(customerIdCreation);
			
			if (customerIdCreation2!=null && customerIdCreation2.size() > 0)
			{
				customerIdCreation = customerIdCreation2.get(0);
				
				Date birthDate = customerIdCreation.getBirthDate();
				if (birthDate!=null) 
				{
					String strDate = Utils.simpleDateFormat.format(birthDate);
					customerIdCreation.setStrDOB(strDate);
				}			
					AccountKycDetails accountKycDetails = new AccountKycDetails();
					accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
					accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
			
			if (accountKycDetails!=null)
			{
				customerIdCreation.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
				customerIdCreation.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
				customerIdCreation.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
				customerIdCreation.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
			}	
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCustomerIdCreationlist(customerIdCreation2);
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
			System.out.println("CustomerMasterController.getCustomerAccountDetailsBasedOnCustId()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}	
	
	
	
	

	@RequestMapping(value = "/updateCustomerAcountDetails", method = RequestMethod.POST)
	public ResponseEntity<?> updateCustomerAcountDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateCustomerAcountDetails(@RequestBody CustomerIdCreation customerIdCreation)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			int count = customerMasterService.updateCustomerAccountDetails(customerIdCreation);
			if(count > 0)
			{
				//Added KYC Details for update
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrParticipantID(customerIdCreation.getStrParticipantID());
				accountKycDetails.setStrMobileNo(customerIdCreation.getStrMobileNo());
				accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
								
				accountKycDetails.setStrAddressProofDocumentType(customerIdCreation.getStrAddressProofDocumentId());
				accountKycDetails.setStrAddressDocumentValue(customerIdCreation.getStrAddressProofDocumentValue());
				accountKycDetails.setStrIdentityProofDocumentType(customerIdCreation.getStrIdentityProofDocumentId());
				accountKycDetails.setStrIdentityProofDocumentValue(customerIdCreation.getStrIdentityProofDocumentValue());
			
				int cnt = accountKycDetailsService.updateKycDetailsInfoCustomerDetails(accountKycDetails);
				if (cnt > 0) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Retrieved.");
					processWebResponse.setCount(cnt +"");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
				//Added KYC Details for update
			}
			
		}
		catch (Exception e) {
			System.out.println("CustomerMasterController.updateCustomerAccountDetails()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getActivTier", method = RequestMethod.POST)
	public ResponseEntity<?> getActivTier(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getActivTier(@RequestBody String strMobileNo)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String strMobileNo = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			result = customerMasterService.getActiveTier(strMobileNo);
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
			result = "Exception while save AccountTypes:"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/saveCustomer", method = RequestMethod.POST)
	public ResponseEntity<?> processToSaveCustomer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ProcessWebResponse processToSaveCustomer(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			 processResponse = customerMasterService.saveCustomerMasterAndPreAccountMaster(customerIdCreation);
			 if(!"S0000".equalsIgnoreCase(processResponse.getCode()) || processResponse.getCode() == null)
			 {
				 processResponse.setCode("E0000");
				 processResponse.setMessage("Failed");
			 }
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return processResponse;
	}
	
   //Create view Account Info for Customer Master Details -Sagark ---[START]
	@RequestMapping(value = "/viewAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getViewAccountDetailsAgaintsCustomer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getViewAccountDetailsAgaintsCustomer(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			List<CustomerIdCreation> viewCustomerAccount = customerMasterService.getCustomerAccountDetailsBasedAccountNo(customerIdCreation);	
			if (viewCustomerAccount!=null && viewCustomerAccount.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
		//	processWebResponse.setCustomerIdCreationlist(customerIdCreation2);
			processWebResponse.setViewCustomerAccount(viewCustomerAccount);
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
	}	
//Create view Account Info for Customer Master Details -Sagark ---[END]
	
	//[For Testing to create API In View Previous TierLimits--START]
	@RequestMapping(value = "/viewPreviousTierLimit", method = RequestMethod.POST)
	public ResponseEntity<?> getViewPreviousTierLimits(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getViewPreviousTierLimits(@RequestBody CustomerIdCreation customerIdCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{

			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CustomerIdCreation customerIdCreation = new ObjectMapper().readValue(decryptPayloadReq, CustomerIdCreation.class);
			
			List<CustomerIdCreation> viewPreviousTierLimit = customerMasterService.getViewPreviousTierLimits(customerIdCreation);	
			if (viewPreviousTierLimit!=null )
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
	    	processWebResponse.setViewPreviousTierLimit(viewPreviousTierLimit);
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
	}	
	//[For Testing to create API In View Previous TierLimits--END]

}
