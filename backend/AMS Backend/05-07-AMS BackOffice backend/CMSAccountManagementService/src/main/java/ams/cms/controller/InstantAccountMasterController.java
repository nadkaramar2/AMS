package ams.cms.controller;

import java.util.Date;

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
import ams.cms.model.InstantAccountCreation;
import ams.cms.services.InstantAccountMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/instanceAccount")
public class InstantAccountMasterController 
{
	@Autowired
	InstantAccountMasterService instantAccountMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/create", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccounts(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createInstanceAccounts(@RequestBody InstantAccountCreation instantAccountCreation)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			InstantAccountCreation instantAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, InstantAccountCreation.class);

			instantAccountCreation.setStrCreationDate(new Date());
			
			int res = instantAccountMasterService.createInstantAccount(instantAccountCreation);
			
			if (res > 0)
			{
				result = "success";
			}			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			result = "Exception in createInstanceAccounts::"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/createInstantAcount", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createInstanceAccount(@RequestBody InstantAccountCreation instantAccountCreation)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			InstantAccountCreation instantAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, InstantAccountCreation.class);

			instantAccountCreation.setStrCreationDate(new Date());
			
			int res = instantAccountMasterService.createInstantAccount(instantAccountCreation);
			
			if (res > 0)
			{
				result = "success";
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added");
				processWebResponse.setResult(result);
			}	
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			result = "Exception in createInstanceAccounts::"+e.getMessage();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
}
