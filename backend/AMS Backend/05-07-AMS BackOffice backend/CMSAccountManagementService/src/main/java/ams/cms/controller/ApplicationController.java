package ams.cms.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/applicationName")
public class ApplicationController
{
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/setApplicationName", method = RequestMethod.POST, produces = { "application/json" })
	public ResponseEntity<?> setApplicationName(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> setApplicationName(@RequestBody Map<Object, Object> map)
	{
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<Object, Object> map = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			CommonConstants.applicationName = (String) map.get("appl_name");
			System.out.println(CommonConstants.applicationName);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("success");
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("failed");
  		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@RequestMapping(value = "/setApplictionName", method = RequestMethod.POST, produces = { "application/json" })
//	public ResponseEntity<?> setApplictionName(@RequestBody Map<Object, Object> map)
	public ResponseEntity<?> setApplictionName(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
		
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<Object, Object> map = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
				
			CommonConstants.applicationName = (String) map.get("appl_name");
			System.out.println(CommonConstants.applicationName);
	
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully.");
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
