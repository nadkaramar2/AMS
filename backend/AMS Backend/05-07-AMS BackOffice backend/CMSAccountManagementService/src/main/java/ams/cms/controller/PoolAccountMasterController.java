package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.MiddlewareAppInfo;
import ams.cms.model.ParticipantWiseWalletMaster;
import ams.cms.model.PoolAccountMaster;
import ams.cms.services.PoolAccountMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/pool-account-master")
public class PoolAccountMasterController {
	
	@Autowired
	PoolAccountMasterService accountMasterService; 
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addMiddlewareAppInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addMiddlewareAppInfo(@RequestBody PoolAccountMaster poolAccountMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PoolAccountMaster poolAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PoolAccountMaster.class);
			
			int isAlreadyExists = accountMasterService.isAlreasyExists(poolAccountMaster);
			if(isAlreadyExists == 0)
			{
				PoolAccountMaster poolAccountMasterRes =   accountMasterService.addPoolAccountMasterInfo(poolAccountMaster);
			  if(poolAccountMasterRes != null && poolAccountMasterRes.getStrID() != null)
			  { 
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Save.");
				  processWebResponse.setParticipantMaster(poolAccountMasterRes.getStrID());
			  }
			  else 
			  {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Data Not Saved "); 
			  }
			}
			else 
			 {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Participant Already Exists."); 
			 }
		}
		catch (Exception e)
		{
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getAllPoolAccountList", method = RequestMethod.POST)
	public ResponseEntity<?> getAllPoolAccountList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllPoolAccountList(@RequestBody MiddlewareAppInfo middlewareAppInfo)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MiddlewareAppInfo middlewareAppInfo = new ObjectMapper().readValue(decryptPayloadReq, MiddlewareAppInfo.class);
			
			  List<PoolAccountMaster> PoolAccountMasterList =   accountMasterService.getAllPoolAccountList();
			  if(PoolAccountMasterList != null && PoolAccountMasterList.size() > 0)
			  { 
				  processWebResponse.setPoolAccountMasterList(PoolAccountMasterList);
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Retrieved.");
				  processWebResponse.setIsParticipantListEmpty("false");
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
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
	}
}
