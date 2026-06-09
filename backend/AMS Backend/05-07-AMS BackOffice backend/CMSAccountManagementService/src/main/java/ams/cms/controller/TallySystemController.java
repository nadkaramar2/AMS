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
import ams.cms.model.ControlAccountTallyDetails;
import ams.cms.model.SummaryModel;
import ams.cms.services.TallySystemService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/systemtally") 
public class TallySystemController {
	
	@Autowired
	private TallySystemService tallySystemService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/summarydetails", method = RequestMethod.POST) 
	//public ResponseEntity<?> getSummaryDetailsBasedOnDate(@RequestBody SummaryModel summaryModel) 
	public ResponseEntity<?> getSummaryDetailsBasedOnDate(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			SummaryModel summaryModel = new ObjectMapper().readValue(decryptPayloadReq, SummaryModel.class);
			
			ProcessResponse summaryModelData = tallySystemService.getSummaryDetailsBasedOnDate(summaryModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(summaryModelData);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//	return ResponseEntity.ok(summaryModelData);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToCharge::"+e);
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(null); 
	}
	
	@RequestMapping(value = "/details", method = RequestMethod.POST) 
	//public ResponseEntity<?> getTallyUntallyDetailsBasedOnTxn(@RequestBody SummaryModel summaryModel) 
	
	public ResponseEntity<?> getTallyUntallyDetailsBasedOnTxn(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			SummaryModel summaryModel = new ObjectMapper().readValue(decryptPayloadReq, SummaryModel.class);
			
			ProcessResponse summaryModelData = tallySystemService.getTallyUntallyDetailsBasedOnTxn(summaryModel);	
			//return ResponseEntity.ok(summaryModelData);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(summaryModelData);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToCharge::"+e);
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(null); 
	}
	
	@RequestMapping(value = "/controlaccount", method = RequestMethod.POST) 
	public ResponseEntity<?> getTallyControlAccount() 
	{ 
		try
		{ 
			ProcessResponse summaryModelData = tallySystemService.getTallyControlAccount();	
			//return ResponseEntity.ok(summaryModelData);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(summaryModelData);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToCharge::"+e);
			e.printStackTrace(); 
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(null); 
	}
	
	@RequestMapping(value = "/getcontrolaccounttally", method = RequestMethod.POST) 
	//public ResponseEntity<?> getControlAccountTallyDetails(@RequestBody ControlAccountTallyDetails controlAccountTallyDetails)
	public ResponseEntity<?> getControlAccountTallyDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{ 
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ControlAccountTallyDetails controlAccountTallyDetails = new ObjectMapper().readValue(decryptPayloadReq, ControlAccountTallyDetails.class);
			
			ProcessResponse summaryModelData = tallySystemService.getControlAccountTallyDetails(controlAccountTallyDetails);	
			//return ResponseEntity.ok(summaryModelData);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(summaryModelData);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToCharge::"+e);
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(null); 
	}
	
	@RequestMapping(value = "/generatetallyeport", method = RequestMethod.POST) 
//	public ResponseEntity<?> generateTallyReport(String test) 
	public ResponseEntity<?> generateTallyReport(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String test = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			
			ProcessResponse summaryModelData = tallySystemService.generateTallyReport(test);	
			//return ResponseEntity.ok(summaryModelData);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(summaryModelData);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToCharge::"+e);
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(null); 
	}
	
	

}
