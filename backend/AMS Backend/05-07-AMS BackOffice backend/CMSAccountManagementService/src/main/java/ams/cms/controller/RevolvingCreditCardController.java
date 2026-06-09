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
import ams.cms.model.RevolvingCreditCardMaster;
import ams.cms.services.RevolvingCreditCardService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/revolvingCreditCard")
public class RevolvingCreditCardController
{
	@Autowired
	RevolvingCreditCardService revolvingCreditCardService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addRevolvingCreditCard", method = RequestMethod.POST)
	//public ResponseEntity<?> addRevolvingCreditCardData(@RequestBody RevolvingCreditCardMaster revolvingCreditCardMaster)
	public ResponseEntity<?> addRevolvingCreditCardData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RevolvingCreditCardMaster revolvingCreditCardMaster = new ObjectMapper().readValue(decryptPayloadReq, RevolvingCreditCardMaster.class);
			
			revolvingCreditCardMaster.setStrDateOfCreation(new Date());
			System.out.println("revolvingCreditCardMaster::"+revolvingCreditCardMaster);
			
			revolvingCreditCardMaster = revolvingCreditCardService.addRevolvingCreditCardData(revolvingCreditCardMaster);
			if(revolvingCreditCardMaster.getStrId() > 0)
			{
				return ResponseEntity.ok(revolvingCreditCardMaster.getStrId()+"");  
			}
			
		}catch (Exception e) {
			System.out.println("RevolvingCreditCardController.addRevolvingCreditCardData()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/validateRevolvingCreditCard", method = RequestMethod.POST)
	//public ResponseEntity<?> validateRevolvingCreditCard(@RequestBody RevolvingCreditCardMaster revolvingCreditCardMaster)
	public ResponseEntity<?> validateRevolvingCreditCard(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RevolvingCreditCardMaster revolvingCreditCardMaster = new ObjectMapper().readValue(decryptPayloadReq, RevolvingCreditCardMaster.class);
			
			Boolean revolvingCreditCardMasters = revolvingCreditCardService.validateRevolvingCreditCard(revolvingCreditCardMaster);
			System.out.println("revolvingCreditCardMaster:::"+revolvingCreditCardMasters);
			return ResponseEntity.ok(revolvingCreditCardMasters);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	//------------------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/addRevolvngCreditCard", method = RequestMethod.POST)
//	public ResponseEntity<?> addRevolvngCreditCardData(@RequestBody RevolvingCreditCardMaster revolvingCreditCardMaster)
	public ResponseEntity<?> addRevolvngCreditCardData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RevolvingCreditCardMaster revolvingCreditCardMaster = new ObjectMapper().readValue(decryptPayloadReq, RevolvingCreditCardMaster.class);
			
			revolvingCreditCardMaster.setStrDateOfCreation(new Date());
			System.out.println("revolvingCreditCardMaster::"+revolvingCreditCardMaster);
			
			revolvingCreditCardMaster = revolvingCreditCardService.addRevolvingCreditCardData(revolvingCreditCardMaster);
			if(revolvingCreditCardMaster.getStrId() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setStrID(revolvingCreditCardMaster.getStrId()+"");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
			
		}catch (Exception e) {
			System.out.println("RevolvingCreditCardController.addRevolvingCreditCardData()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/validateRevolvngCreditCard", method = RequestMethod.POST)
	//public ResponseEntity<?> validateRevolvngCreditCard(@RequestBody RevolvingCreditCardMaster revolvingCreditCardMaster)
	public ResponseEntity<?> validateRevolvngCreditCard(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RevolvingCreditCardMaster revolvingCreditCardMaster = new ObjectMapper().readValue(decryptPayloadReq, RevolvingCreditCardMaster.class);
			
			Boolean revolvingCreditCardMasters = revolvingCreditCardService.validateRevolvingCreditCard(revolvingCreditCardMaster);
			System.out.println("revolvingCreditCardMaster:::"+revolvingCreditCardMasters);
			if(revolvingCreditCardMasters)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setRevolvingCreditCardMastersValidate(revolvingCreditCardMasters+"");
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
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
}
