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
import ams.cms.model.CardTypeModel;
import ams.cms.model.CardTypeResponse;
import ams.cms.services.CardManagementService;
import ams.cms.services.CardTypeService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/card_type")
public class CardTypeController 
{
	@Autowired
	CardTypeService  cardTypeService;
	
	@Autowired
	CardManagementService  cardManagementService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/getCardTypeList", method = RequestMethod.POST)
	public ResponseEntity<?> getCardTypeBasedOnParticipantId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCardTypeBasedOnParticipantId(@RequestBody CardTypeResponse cardTypeModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardTypeResponse cardTypeModel = new ObjectMapper().readValue(decryptPayloadReq, CardTypeResponse.class);
			
			List<CardTypeResponse> cardtypelistData = cardTypeService.geCardTypeBasedOnParticipantId(cardTypeModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardtypelistData);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getCardTypList", method = RequestMethod.POST)
	public ResponseEntity<?> getCardTypeBasedOnParticipntId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCardTypeBasedOnParticipntId(@RequestBody CardTypeResponse cardTypeModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardTypeResponse cardTypeModel = new ObjectMapper().readValue(decryptPayloadReq, CardTypeResponse.class);
			
			List<CardTypeResponse> cardtypelistData = cardTypeService.geCardTypeBasedOnParticipantId(cardTypeModel);
			if(cardtypelistData != null && cardtypelistData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setCardtypelistData(cardtypelistData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@RequestMapping(value = "/getCardTypedataForLinkage", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getCardTypedataForLinkage(@RequestBody CardTypeModel cardTypeModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardTypeModel cardTypeModel = new ObjectMapper().readValue(decryptPayloadReq, CardTypeModel.class);
			
			List<CardTypeModel> cardtypelistData = cardManagementService.getCardTypedataForLinkage(cardTypeModel);
			if(cardtypelistData != null && cardtypelistData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setCardTypeList(cardtypelistData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardtypelistData);
		  	return ResponseEntity.ok(encryptProcessResponse);
			
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
}
