package ams.cms.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.CustomerIdCreation;
import ams.cms.notification.EmailTemplate;
import ams.cms.notification.email.EmailService;
import ams.cms.services.AccountMasterService;
import ams.cms.services.CustomerIDCreationService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/preAccountMaster")
public class PreAccountMasterController 
{
	SimpleDateFormat dt = new SimpleDateFormat("yyyy/MM/dd");
	
	@Autowired
	PreAccountMasterService preAccountMasterService;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	CustomerIDCreationService customerMasterService;
	
	@Autowired
	EmailService emailService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	//added for fetching kyc details	
	@RequestMapping(value = "/getKycDataForverification", method = RequestMethod.POST)
	public ResponseEntity<?> getKycDataForverification(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getKycDataForverification(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			PreAccountMaster accountInfo = preAccountMasterService.getKycDataForverification(preAccountMaster);
			return ResponseEntity.ok(accountInfo);
		}
		catch (Exception e) {
			System.out.println("PreAccountMasterController.getKycDataForverification()");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/getPreAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getPreAccountMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPreAccountMaster(@RequestBody PreAccountMaster preAccountMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			preAccountMaster = preAccountMasterService.getPreAccountMaster(preAccountMaster);
			Date birthDate = preAccountMaster.getBirthDate();
			
			if(birthDate!=null)
			{
				preAccountMaster.setStrDOB(dt.format(birthDate));
			}
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(preAccountMaster);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(preAccountMaster);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(null);
	}
	
	@RequestMapping(value = "/getPreAccountData", method = RequestMethod.POST)
	public ResponseEntity<?> getPreAccountData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPreAccountData(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> preAccountMasters = preAccountMasterService.getPreAccountData(preAccountMaster);
			return ResponseEntity.ok(preAccountMasters);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}

	@RequestMapping(value = "/updatePreAccountAccount", method = RequestMethod.POST)
	public ResponseEntity<?> updatePreAccountAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updatePreAccountAccount(@RequestBody PreAccountMaster preAccountMaster)
	{
		int resultCount = 0;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			//resultCount = preAccountMasterService.updatePreAccountMaster(preAccountMaster);
			resultCount = preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);
			return ResponseEntity.ok(resultCount);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(resultCount);
	}
	
	@RequestMapping(value = "/nonLinkedCustomerForAccountNo", method = RequestMethod.POST)
	public ResponseEntity<?> getNonLinkedCustomerForAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNonLinkedCustomerForAccountNo(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> preAccountMasters = preAccountMasterService.getNonLinkedAccountNoList(preAccountMaster);
			return ResponseEntity.ok(preAccountMasters);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	@RequestMapping(value = "/nonLinkedCustmerForAccountNo", method = RequestMethod.POST)
	public ResponseEntity<?> getNonLinkedCustmerForAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNonLinkedCustmerForAccountNo(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> preAccountMasters = preAccountMasterService.getNonLinkedAccountNoList(preAccountMaster);
			if(preAccountMasters.size() > 0 && preAccountMasters!= null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setPreAccountMasters(preAccountMasters);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data Not Found.");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	//for Pagination
			@RequestMapping(value = "/nonLinkedCustmerForAccountNo/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
			public ResponseEntity<?> getNonLinkedCustmerForAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//			public ResponseEntity<?> getNonLinkedCustmerForAccountNoPaginationData(@RequestBody PreAccountMaster preAccountMaster,@PathVariable long pageno, @PathVariable long rwcount)
			{
				ProcessWebResponse processResponse = new ProcessWebResponse();
				try
				{
					String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
					PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
					
					processResponse = preAccountMasterService.getNonLinkedAccountNoListPaginationData(preAccountMaster,pageno,rwcount);
					
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			  		return ResponseEntity.ok(encryptProcessResponse);
			  		
				}
				catch(Exception e)
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Internal Server Error");	
				}
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		  		return ResponseEntity.ok(encryptProcessResponse);
				
			}
	
	@RequestMapping(value = "/nonLinkedCustomersForCutomerId", method = RequestMethod.POST)
	public ResponseEntity<?> getNonLinkedCustomersForCutomerId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNonLinkedCustomersForCutomerId(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> preAccountMasters = preAccountMasterService.getNonLinkedCustomerList(preAccountMaster);
			return ResponseEntity.ok(preAccountMasters);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/updatePreAccountAccountBasedOnParam", method = RequestMethod.POST)
	public ResponseEntity<?> updatePreAccountAccountBasedOnParam(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updatePreAccountAccountBasedOnParam(@RequestBody PreAccountMaster preAccountMaster)
	{
		int resultCount = 0;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			resultCount = preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
	  		return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(resultCount);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(resultCount);
	}
	
	@RequestMapping(value = "/insertDatalist", method = RequestMethod.POST)
	public ResponseEntity<?> preAccountInsertSavelist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> preAccountInsertSavelist(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
//			Date birthDate = dt.parse(preAccountMaster.getStrDOB());
//			preAccountMaster.setBirthDate(birthDate);
			preAccountMaster.setStrDateOfCreation(Utils.getCurrentDate());
			preAccountMaster = preAccountMasterService.saveSignUpData(preAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(preAccountMaster);
	  		return ResponseEntity.ok(encryptProcessResponse);
		    //return ResponseEntity.ok(preAccountMaster);					
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	//Added changes on 05-May-2023 Start
	@RequestMapping(value = "/updateMobileAgaintCustId", method = RequestMethod.POST)
	public ResponseEntity<?> UpdateReasonData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> UpdateReasonData(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			int  txnCustIdcheck = preAccountMasterService.getUpdateMobileCustlist(preAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnCustIdcheck);
	  		return ResponseEntity.ok(encryptProcessResponse);
//		    return ResponseEntity.ok(txnCustIdcheck);					
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}  

	@RequestMapping(value = "/updatekyc", method = RequestMethod.POST)
	public ResponseEntity<?> UpdateKycFlag(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> UpdateKycFlag(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			int  kycUpdatecheck = preAccountMasterService.getUpdatePreAccountMasterKyclist(preAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(kycUpdatecheck);
	  		return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(kycUpdatecheck);					
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	//Added changes on 05-May-2023 Start
	
	@RequestMapping(value = "/registerCustomersList", method = RequestMethod.POST)
	public ResponseEntity<?> registerCustomersList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> registerCustomersList(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result= null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> registercustomer = preAccountMasterService.getRegisterCustomers(preAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(registercustomer);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(registercustomer);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	//----------------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/getKycDataForverfication", method = RequestMethod.POST)
	public ResponseEntity<?> getKycDataForverfication(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getKycDataForverfication(@RequestBody PreAccountMaster preAccountMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			PreAccountMaster accountInfo = preAccountMasterService.getKycDataForverification(preAccountMaster);
			
			if(accountInfo != null && accountInfo.getStrID() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setPreAccountMaster(accountInfo);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("PreAccountMasterController.getKycDataForverification()");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getPreAcount", method = RequestMethod.POST)
	public ResponseEntity<?> getPreAcountMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPreAcountMaster(@RequestBody PreAccountMaster preAccountMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			preAccountMaster = preAccountMasterService.getPreAccountMaster(preAccountMaster);
			Date birthDate = preAccountMaster.getBirthDate();
			
			if(birthDate!=null)
			{
				preAccountMaster.setStrDOB(dt.format(birthDate));
			}
			
			if(preAccountMaster != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setPreAccountMaster(preAccountMaster);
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
	
	@RequestMapping(value = "/getPreAcountData", method = RequestMethod.POST)
	public ResponseEntity<?> getPreAcountData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPreAcountData(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> preAccountMasters = preAccountMasterService.getPreAccountData(preAccountMaster);
			if(preAccountMasters != null && preAccountMasters.size() > 0) {
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setPreAccountMasters(preAccountMasters);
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
	
	@RequestMapping(value = "/updatePreAcountAccount", method = RequestMethod.POST)
	public ResponseEntity<?> updatePreAcountAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updatePreAcountAccount(@RequestBody PreAccountMaster preAccountMaster)
	{
		int resultCount = 0;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			if (preAccountMaster!=null && preAccountMaster.getStrIsAccountNoRelated()!=null && "N".equalsIgnoreCase(preAccountMaster.getStrIsAccountNoRelated())) 
			{
				CustomerIdCreation customerIdCreationObj = customerMasterService.getCustomerIdInfoByMobile(preAccountMaster.getStrMobileNo());
				if (customerIdCreationObj!=null && customerIdCreationObj.getStrCustId()!=null)
				{
					preAccountMaster.setIsCustIdCreated("Y"); //Customer Id Creation
					preAccountMaster.setStrIsKycVerified("Y");
					
					//resultCount = preAccountMasterService.updatePreAccountMaster(preAccountMaster);
				resultCount = preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);
				if(resultCount > 0)
				{
					String subject = "Regarding to Customer Id";
					String bodyMsg = "Dear User,<br/><br/> " + "Please find the below created Customer Id : <br/> "
							+ "Customer Id is : <b>" + customerIdCreationObj.getStrCustId() + "</br> <br/> "
							+ "Powered by AMS Technologies Pvt Ltd.";
					
					EmailTemplate emailTemplate = new EmailTemplate();
					emailTemplate.setStrFrom("contactus@amstechnologies.com");
					emailTemplate.setStrTo(customerIdCreationObj.getStrEmailID());				
					emailTemplate.setStrSubject(subject);				
					emailTemplate.setStrText(bodyMsg);
					
					String result = emailService.sendSimpleHtmlContentMessage(emailTemplate);
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Updated.");
					processWebResponse.setResult(resultCount+"");
				}
				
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
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/nonLinkedCustomersForCutmerId", method = RequestMethod.POST)
	public ResponseEntity<?> getNonLinkedCustomersForCutmerId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNonLinkedCustomersForCutmerId(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> preAccountMasters = preAccountMasterService.getNonLinkedCustomerList(preAccountMaster);
			if(preAccountMasters != null && preAccountMasters.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setPreAccountMasters(preAccountMasters);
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
	
	@RequestMapping(value = "/updatePreAcountAcountBasedOnParam", method = RequestMethod.POST)
	public ResponseEntity<?> updatePreAcountAcountBasedOnParam(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updatePreAcountAcountBasedOnParam(@RequestBody PreAccountMaster preAccountMaster)
	{
		int resultCount = 0;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			resultCount = preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);
			if(resultCount > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Updated.");
			processWebResponse.setResult(resultCount+"");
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
	
	@RequestMapping(value = "/insertDatalst", method = RequestMethod.POST)
	public ResponseEntity<?> preAccountInsertSavelst(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> preAccountInsertSavelst(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			Date birthDate = dt.parse(preAccountMaster.getStrDOB());
			preAccountMaster.setBirthDate(birthDate);
			preAccountMaster.setStrDateOfCreation(Utils.getCurrentDate());
			preAccountMaster = preAccountMasterService.saveSignUpData(preAccountMaster);
			if(preAccountMaster != null && preAccountMaster.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Inserted.");
			processWebResponse.setPreAccountMaster(preAccountMaster);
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
	//Added changes on 05-May-2023 Start
	@RequestMapping(value = "/updateMobileAgaintCstId", method = RequestMethod.POST)
	public ResponseEntity<?> UpdateResonData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> UpdateResonData(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			int txnCustIdcheck = preAccountMasterService.getUpdateMobileCustlist(preAccountMaster);
			if(txnCustIdcheck > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Updated.");
			processWebResponse.setStrID(txnCustIdcheck+"");		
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

	@RequestMapping(value = "/updatkyc", method = RequestMethod.POST)
	public ResponseEntity<?> UpdatKycFlag(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> UpdatKycFlag(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			int  kycUpdatecheck = preAccountMasterService.getUpdatePreAccountMasterKyclist(preAccountMaster);
			if(kycUpdatecheck > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Updated.");
			processWebResponse.setStrID(kycUpdatecheck+"");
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
	//Added changes on 05-May-2023 Start
	
	@RequestMapping(value = "/registrCustomersList", method = RequestMethod.POST)
	public ResponseEntity<?> registrCustomersList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> registrCustomersList(@RequestBody PreAccountMaster preAccountMaster)
	{
		String result= null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			List<PreAccountMaster> registercustomer = preAccountMasterService.getRegisterCustomers(preAccountMaster);
			if(registercustomer != null && registercustomer.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Register.");
			processWebResponse.setPreAccountMasters(registercustomer);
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	//Pagination 
		@RequestMapping(value = "/registrCustomersList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> registrCustomersList(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//		public ResponseEntity<?> registrCustomersList(@RequestBody PreAccountMaster preAccountMaster,@PathVariable String pageno, @PathVariable String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
				
				processWebResponse = preAccountMasterService.getRegisterCustomersPagination(preAccountMaster,pageno,rwcount);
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
			//return	 ResponseEntity.ok(processWebResponse);
	    }
		
		//Create API for Register Customer Search Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/registerSearchList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?> getRegisterCustomerList(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
				
				String keyword = requestBody.get("keyword");
				String fromDate = requestBody.get("fromDate");
				String toDate = requestBody.get("toDate");
				if (keyword == null || keyword.isEmpty())
				{
					  return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
				}
				processWebResponse  = preAccountMasterService.getRegisterCustomerSearchList(keyword,fromDate,toDate,pageno, rwcount);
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
