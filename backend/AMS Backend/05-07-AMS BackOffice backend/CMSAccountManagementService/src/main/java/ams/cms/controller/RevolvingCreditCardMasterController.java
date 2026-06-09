package ams.cms.controller;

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
import ams.cms.model.RevolvingCreditCardTxnMaster;
import ams.cms.services.RevolvingCreditCardMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/revolvingCreditCardMstr")
public class RevolvingCreditCardMasterController {
	
	@Autowired
	RevolvingCreditCardMasterService revolvingCreditCardMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getGracePeriod", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountStatementData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGracePeriod(@RequestBody String accountType)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String accountType = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			result = revolvingCreditCardMasterService.getGracePeriod(accountType);
			if (result != null) 
			{
				return ResponseEntity.ok(result);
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
	
	@RequestMapping(value = "/getGracPeriod", method = RequestMethod.POST)
	public ResponseEntity<?> getGracPeriod(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGracPeriod(@RequestBody String accountType)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String accountType = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			result = revolvingCreditCardMasterService.getGracePeriod(accountType);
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
				processWebResponse.setMessage("Data not Added ");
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
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}

}
