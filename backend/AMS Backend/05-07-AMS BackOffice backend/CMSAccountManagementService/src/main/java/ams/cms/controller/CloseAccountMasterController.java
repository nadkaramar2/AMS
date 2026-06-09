package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.AccountMaster;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.CloseAccountMaster;
import ams.cms.model.CloseAccountResponse;
import ams.cms.services.CloseAccountMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;
import org.apache.commons.lang3.exception.ExceptionUtils;
@RestController
@RequestMapping("/accountclouser")
public class CloseAccountMasterController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(CloseAccountMasterController.class);
	
	@Autowired
	private CloseAccountMasterService closeAccountMasterService;

	@Autowired
	private EncryptDecryptConfig encryptDecryptData;

	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	///added By Sunil Y to save the request of closer
	@RequestMapping(value = "/request", method = RequestMethod.POST)
	public ResponseEntity<?> addChargeType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addClosureRequest(@RequestBody CloseAccountMaster closeAccountMaster)
	{
		ProcessWebResponse processWebResponse=new ProcessWebResponse();
		CloseAccountResponse closeAccountResponse = null;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CloseAccountMaster closeAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, CloseAccountMaster.class);
			
			closeAccountResponse = closeAccountMasterService.saveCloseAccountData(closeAccountMaster);
		    if (closeAccountResponse!=null ) 
						{
					    	processWebResponse.setCode("S0000");
					    	processWebResponse.setStatus("Success");
					    	processWebResponse.setMessage("Successfully Fetched  Details");
					    	processWebResponse.setCloseAccountResponse(closeAccountMaster);
						}
						else 
						{
							processWebResponse.setCode("E0000");
							processWebResponse.setStatus("Failed");
							processWebResponse.setMessage("Data Not Found");
						}
					
					} 
		
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In addClosureRequest Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}

	// added By Sunil Y , Checker Process
	@RequestMapping(value = "/checkerprocess", method = RequestMethod.POST)
	public ResponseEntity<?> makerProcessToAccountClouser(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> makerProcessToAccountClouser(@RequestBody CloseAccountMaster closeAccountMaster) 
	{
		String result = null;
		ProcessWebResponse processWebResponse=new ProcessWebResponse();
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CloseAccountMaster closeAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, CloseAccountMaster.class);
			
			CloseAccountResponse closeAccountResponses = closeAccountMasterService.makerProcessToAccountClouser(closeAccountMaster);
			 if (closeAccountResponses!=null ) 
			    	
				{
					
			    	processWebResponse.setCode("S0000");
			    	processWebResponse.setStatus("Success");
			    	processWebResponse.setMessage("Successfully Fetched  Details");
			    	processWebResponse.setCloseAccountResponses(closeAccountResponses);
			    	
				}
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data Not Found");
				}
				
		} catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

	// added By Sunil Y , Maker Process for mobile 
		@RequestMapping(value = "/makerprocessformobile", method = RequestMethod.GET)
//		public ResponseEntity<?> addChargeType(HttpServletRequest request, @RequestBody PayloadRequest req)
		public ResponseEntity<?> makerProcessToAccountClouserForMobile(@RequestBody PayloadReqRes req)
		{
			ProcessResponse processResponse = new ProcessResponse();
			try {
				
				String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
				CloseAccountMaster closeAccountMaster = new ObjectMapper().readValue(decrypt, CloseAccountMaster.class);
				 processResponse = closeAccountMasterService.makerProcessToAccountClouserForMobile(closeAccountMaster);
				 
			} catch (Exception e) {
				e.printStackTrace();
			}
		
			return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
			
		}

	//added by sunil Y , for getting list from clouserAccountMaster
	@RequestMapping(value = "/accountmasterclouserlist", method = RequestMethod.GET)
	public ResponseEntity<?> getListOfAccountClouserMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getListOfAccountClouserMaster(CloseAccountMaster closeAccountMaster) 
	{
		ProcessWebResponse processWebResponse =new ProcessWebResponse();
		String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CloseAccountMaster closeAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, CloseAccountMaster.class);
			
			List<CloseAccountMaster> listOfAccountClousers = closeAccountMasterService.getListOfAccountClouserMaster(closeAccountMaster);
			   if (listOfAccountClousers!=null && listOfAccountClousers.size()>0)
			    	
				{
					
			    	processWebResponse.setCode("S0000");
			    	processWebResponse.setStatus("Success");
			    	processWebResponse.setMessage("Successfully Fetched  Details");
			    	processWebResponse.setListOfAccountClousers(listOfAccountClousers);
			    	
				}
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data Not Found");
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	//added by sunil Y , getting all data to show on view while closing the account 
		@RequestMapping(value = "/getdataforclosingaccount", method = RequestMethod.POST)
//		public ResponseEntity<?> getDataOfAccountClouserMaster(@RequestBody CloseAccountMaster closeAccountMaster) 
		public ResponseEntity<?> getDataOfAccountClouserMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
		{
			
			ProcessWebResponse processWebResponse =new ProcessWebResponse();
			String result = null;
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				CloseAccountMaster closeAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, CloseAccountMaster.class);
				
			    CloseAccountMaster listOfAccountClouser = closeAccountMasterService.getDataOfAccountClouserMaster(closeAccountMaster);
			    
			    if (listOfAccountClouser!=null ) 
			    	
				{
					
			    	processWebResponse.setCode("S0000");
			    	processWebResponse.setStatus("Success");
			    	processWebResponse.setMessage("Successfully Fetched  Details");
			    	processWebResponse.setListOfAccountClouser(listOfAccountClouser);
			    	
				}
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data Not Found");
				}
				
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
	
		@RequestMapping(value = "/getCloseAccountMasterDetails", method = RequestMethod.POST)
		public ResponseEntity<?> getCloseAccountMasterDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//		public ResponseEntity<?> getCloseAccountMasterDetails(@RequestBody CloseAccountMaster closeAccountMaster) 
		{
			String result = null;
			ProcessWebResponse processWebResponse =new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				CloseAccountMaster closeAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, CloseAccountMaster.class);
				
			    CloseAccountMaster listOfAccountClouser = closeAccountMasterService.getCloseAccountMasterDetails(closeAccountMaster);
                  if (listOfAccountClouser!=null ) 
				{
			    	processWebResponse.setCode("S0000");
			    	processWebResponse.setStatus("Success");
			    	processWebResponse.setMessage("Successfully Fetched  Details");
			    	processWebResponse.setListOfAccountClouser(listOfAccountClouser);
				}
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data Not Found");
				}
			
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
			
		}
		
		@RequestMapping(value = "/getLinkedAccount", method = RequestMethod.POST)
		public ResponseEntity<?> getLinkedAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//		public ResponseEntity<?> getLinkedAccount(@RequestBody AccountMaster accountMaster) 
		{
			List<AccountMaster> accountList = new ArrayList<AccountMaster>();
			
			ProcessWebResponse processWebResponse=new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountMaster accountMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountMaster.class);
				
			   accountList = closeAccountMasterService.getLinkAccountList(accountMaster);
			   
			   if (accountList !=null ) 
				{
			    	processWebResponse.setCode("S0000");
			    	processWebResponse.setStatus("Success");
			    	processWebResponse.setMessage("Successfully Fetched  Details");
			    	processWebResponse.setAccountList(accountList);
				}
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data Not Found");
				}
			   
			}
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
}
