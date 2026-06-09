package ams.cms.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.DormantAccountMaster;
import ams.cms.model.DormantToActiveMaster;
import ams.cms.services.DormantMasterService;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;

@RestController
@RequestMapping("/dormancy")
public class DormancyMasterController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(DormancyMasterController.class);
	
	@Autowired
	private DormantMasterService dormantMasterService;
	
	@Autowired
	private  ApiSecretKeyUtility apiSecretKeyUtility;
	
	@Autowired
	EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	// Shedular Testing 
	@RequestMapping(value = "/shedular", method = RequestMethod.GET)
	public ResponseEntity<?> dormancyChecker() 
	{
		String result = null;
		try {
			dormantMasterService.accountDormancyChecker("Test");

		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);	
	}
	
	
	//
	@RequestMapping(value = "/makerprocess", method = RequestMethod.POST)
	public ResponseEntity<?> makerProcess(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> makerProcess(@RequestBody DormantAccountMaster dormantAccountMaster )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DormantAccountMaster dormantAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, DormantAccountMaster.class);
			
			processResponse = dormantMasterService.makerProcessForDormancy(dormantAccountMaster);
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@RequestMapping(value = "/makervalidation", method = RequestMethod.POST)
//	public ResponseEntity<?> makerProcessDormancy(@RequestBody AccountCreation accountCreation )
	public ResponseEntity<?> makerProcessDormancy(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			processResponse = dormantMasterService.DormancyValidationProcess(accountCreation);
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	
	@RequestMapping(value = "/checkervalidation", method = RequestMethod.POST)
	public ResponseEntity<?> checkerProcessValidation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> checkerProcessValidation(@RequestBody AccountCreation accountCreation )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
			
			processResponse = dormantMasterService.checkerProcessValidation(accountCreation);
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/requestprocessmobile", method = RequestMethod.POST)
	public ResponseEntity<?> makerProcessDormancyMobile(HttpServletRequest request, @RequestBody PayloadReqRes req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			
			ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			
			amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps);
			
			if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			{
				return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			}
			
		String decrypt = encryptDecryptData.decryptPayloadReqRes(req);			
		AccountCreation accountCreation =  new ObjectMapper().readValue(decrypt, AccountCreation.class);
		
		
			processResponse = dormantMasterService.makerProcessForMobileDormancy(accountCreation);
		} 
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Inside MakerRequestProcessMobile processResp2::"+processResponse); 
		}
		
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
		
	}
	
	@RequestMapping(value = "/checkerProcess", method = RequestMethod.POST)
	public ResponseEntity<?> checkerProcess(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> checkerProcess(HttpServletRequest request, @RequestBody PayloadReqRes req)
//	public ResponseEntity<?> checkerProcess(@RequestBody DormantAccountMaster dormantAccountMaster )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DormantAccountMaster dormantAccountMaster =  new ObjectMapper().readValue(decryptPayloadReq, DormantAccountMaster.class);
			
			processResponse = dormantMasterService.checkerProcessForDormancy(dormantAccountMaster);
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	
	@RequestMapping(value = "/status", method = RequestMethod.POST)
//	public ResponseEntity<?> dormantStatusByAccountNo(@RequestBody DormantAccountMaster dormantAccountMaster )
	public ResponseEntity<?> dormantStatusByAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> dormantStatusByAccountNo(HttpServletRequest request, @RequestBody PayloadReqRes req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DormantAccountMaster dormantAccountMaster =  new ObjectMapper().readValue(decryptPayloadReq, DormantAccountMaster.class);
			
			processResponse = dormantMasterService.dormantStatusByAccountNo(dormantAccountMaster);
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/listofaccount/pagination/{pageno}/{rwcount}", method = RequestMethod.GET)
	public ResponseEntity<?> getListOfDormanyAccount(@PathVariable String pageno, @PathVariable String rwcount )
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			processResponse = dormantMasterService.getListOfDormanyAccount(pageno,rwcount);
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	
	
}
