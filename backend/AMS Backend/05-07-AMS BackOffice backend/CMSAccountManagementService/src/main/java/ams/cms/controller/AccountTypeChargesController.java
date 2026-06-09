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
import ams.cms.model.AccountTypeCategory;
import ams.cms.model.AccountTypeCharges;
import ams.cms.services.AccountTypeChargesService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/accountTypeCharges")
public class AccountTypeChargesController 
{
	@Autowired
	AccountTypeChargesService accountTypeChargesService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
//	public ResponseEntity<?> addChargingConfigData(@RequestBody AccountTypeCharges accountTypeCharges)
	public ResponseEntity<?> addChargingConfigData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			accountTypeCharges = accountTypeChargesService.addChargingConfigData(accountTypeCharges);
			if(accountTypeCharges.getStrId() != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeCharges);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
			
		}catch (Exception e) {
			System.out.println("ChargeMasterController.addChargingConfigData()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getSelectedChargesAccountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedChargesAccountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedChargesAccountTypeWise(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			List<AccountTypeCharges> accTypeCharges = accountTypeChargesService.getSelectedChargesAccountTypeWise(accountTypeCharges);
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
	//--------------------------------------------------
	@RequestMapping(value = "/addChargingConfigData", method = RequestMethod.POST)
	public ResponseEntity<?> addChargingConfgData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addChargingConfgData(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			accountTypeCharges = accountTypeChargesService.addChargingConfigData(accountTypeCharges);
			if(accountTypeCharges.getStrId() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setAccountTypeCharges(accountTypeCharges);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
			
		}catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("ChargeMasterController.addChargingConfigData()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getSelectedChargesAcountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedChargesAcountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedChargesAcountTypeWise(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			List<AccountTypeCharges> accTypeCharges = accountTypeChargesService.getSelectedChargesAccountTypeWise(accountTypeCharges);
			if (accTypeCharges != null && accTypeCharges.size()>0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeCharges(accountTypeCharges);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("ChargeMasterController.getSelectedChargesAccountTypeWise()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		
	}	
}
