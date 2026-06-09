package ams.cms.controller;

//Created by Prashant Tayde for Charge Related Master Data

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
import ams.cms.model.ChargeRelatedMaster;
import ams.cms.services.ChargeRelatedMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/chargeRelatedMaster")
public class ChargeRelatedMasterController {

	
	@Autowired
	ChargeRelatedMasterService chargeRelatedService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	
	//changes added by prashant for getting chargeRelated List Data
	
	@RequestMapping(value = "/getchargeRelatedList", method = RequestMethod.POST)
	public ResponseEntity<?> getchargeRelatedList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getchargeRelatedList(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			List<ChargeRelatedMaster> chargeRelatedList = chargeRelatedService.getChargeRelatedList(chargeRelatedMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(chargeRelatedList);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getchargeReltedList", method = RequestMethod.POST)
	public ResponseEntity<?> getchargeReltedList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getchargeReltedList(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			List<ChargeRelatedMaster> chargeRelatedList = chargeRelatedService.getChargeRelatedList(chargeRelatedMaster);
			if(chargeRelatedList != null && chargeRelatedList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setChargeRelatedList(chargeRelatedList);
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
	
	
	@RequestMapping(value = "/getChargeRelatedDescription", method = RequestMethod.POST)
	public ResponseEntity<?> getChargeRelatedDescription(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getChargeRelatedDescription(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			result = chargeRelatedService.getChargeRelatedDescription(chargeRelatedMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getChargeReltedDescription", method = RequestMethod.POST)
	public ResponseEntity<?> getChargeReltedDescription(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getChargeReltedDescription(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			result = chargeRelatedService.getChargeRelatedDescription(chargeRelatedMaster);
			if(result != null)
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
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/addChargeRelated", method = RequestMethod.POST)
	public ResponseEntity<?> addChargeRelated(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addChargeRelated(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	{
		String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			chargeRelatedMaster = chargeRelatedService.addChargeRelated(chargeRelatedMaster);
			if(chargeRelatedMaster.getStrID() != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(chargeRelatedMaster.getStrID());
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
			
		}catch (Exception e) {
			System.out.println("ChargeRelatedMasterController.addChargeRelated()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addChargeRelted", method = RequestMethod.POST)
	public ResponseEntity<?> addChargeRelted(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addChargeRelted(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			chargeRelatedMaster = chargeRelatedService.addChargeRelated(chargeRelatedMaster);
			if(chargeRelatedMaster.getStrID() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setStrID(chargeRelatedMaster.getStrID());
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
			
		}catch (Exception e) {
			System.out.println("ChargeRelatedMasterController.addChargeRelated()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/validateChargeRelated", method = RequestMethod.POST)
//	public ResponseEntity<?> validateChargeRelated(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	public ResponseEntity<?> validateChargeRelated(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			Boolean validateChargeRelated = chargeRelatedService.validateChargeRelated(chargeRelatedMaster);
			System.out.println("validateChargeRelated:::"+validateChargeRelated);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(validateChargeRelated);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/validateChargeRelted", method = RequestMethod.POST)
//	public ResponseEntity<?> validateChargeRelted(@RequestBody ChargeRelatedMaster chargeRelatedMaster)
	public ResponseEntity<?> validateChargeRelted(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeRelatedMaster chargeRelatedMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeRelatedMaster.class);
			
			Boolean validateChargeRelated = chargeRelatedService.validateChargeRelated(chargeRelatedMaster);
			System.out.println("validateChargeRelated:::"+validateChargeRelated);
			if(validateChargeRelated)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Validated.");
			processWebResponse.setValidateChargeRelated(String.valueOf(validateChargeRelated));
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
	
	
}
