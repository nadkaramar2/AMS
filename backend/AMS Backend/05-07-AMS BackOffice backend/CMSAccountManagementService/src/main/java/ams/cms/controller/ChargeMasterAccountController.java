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
import ams.cms.model.AccountTypeCharges;
import ams.cms.services.ChargeMasterService;
import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping("/accountType")
public class ChargeMasterAccountController {

	
	@Autowired
	ChargeMasterService chargeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/getSelectedChargesAccountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedChargesAccountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedChargesAccountTypeWise(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			List<AccountTypeCharges> accTypeCharges = chargeMasterService.getSelectedChargesAccountTypeWise(accountTypeCharges);
			if (accTypeCharges != null && accTypeCharges.size()>0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accTypeCharges);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}			
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getSelectedChargesAccountTypeWise()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@RequestMapping(value = "/getSelectedChargeAccountTypeWise", method = RequestMethod.POST)
//	public ResponseEntity<?> getSelectedChargeAccountTypeWise(@RequestBody AccountTypeCharges accountTypeCharges)
	public ResponseEntity<?> getSelectedChargeAccountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			List<AccountTypeCharges> accTypeCharges = chargeMasterService.getSelectedChargesAccountTypeWise(accountTypeCharges);
			if (accTypeCharges != null && accTypeCharges.size()>0)
			{
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAcountTypeChargesList(accTypeCharges);
			}		
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getSelectedChargesAccountTypeWise()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
}
