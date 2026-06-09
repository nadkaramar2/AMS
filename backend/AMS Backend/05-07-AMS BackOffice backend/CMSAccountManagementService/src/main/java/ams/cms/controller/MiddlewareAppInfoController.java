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
import ams.cms.services.MiddlewareAppInfoService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/middleware-app-info")
public class MiddlewareAppInfoController {
	
	@Autowired
	MiddlewareAppInfoService appInfoService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addMiddlewareAppInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addMiddlewareAppInfo(@RequestBody MiddlewareAppInfo middlewareAppInfo)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MiddlewareAppInfo middlewareAppInfo = new ObjectMapper().readValue(decryptPayloadReq, MiddlewareAppInfo.class);

			int isAlreadyExists = appInfoService.isAlreasyExists(middlewareAppInfo);
			if(isAlreadyExists == 0)
			{
				MiddlewareAppInfo middlewareAppInfoRes = appInfoService.addMiddlewareAppInfo(middlewareAppInfo);
			  if(middlewareAppInfoRes != null && middlewareAppInfoRes.getStrID() != null)
			  { 
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Save.");
				  processWebResponse.setParticipantMaster(middlewareAppInfoRes.getStrID());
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
	}
	
	@RequestMapping(value = "/getAllMiddlewareAppInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getAllParticipants(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllParticipants(@RequestBody MiddlewareAppInfo middlewareAppInfo)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			  String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			  MiddlewareAppInfo middlewareAppInfo = new ObjectMapper().readValue(decryptPayloadReq, MiddlewareAppInfo.class);
 
			  List<MiddlewareAppInfo> middlewareAppInfoList =   appInfoService.getAllMiddleWareList(middlewareAppInfo);
			  if(middlewareAppInfoList != null && middlewareAppInfoList.size() > 0)
			  { 
				  processWebResponse.setMiddlewareAppInfoList(middlewareAppInfoList);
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
	}
	
}
