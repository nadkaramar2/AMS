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
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountLoadMaster;
import ams.cms.services.AccountLoadMasterService;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account-load")
public class AccountLoadMasterController 
{
	@Autowired
	AccountLoadMasterService accountLoadMasterService;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	AccountTranMasterService accountTranMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountLoadData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addAccountLoadData(@RequestBody AccountLoadMaster accountLoadMaster) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountLoadMaster accountLoadMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountLoadMaster.class);
			
			accountLoadMaster = accountLoadMasterService.saveAccountLoadMasterInfo(accountLoadMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountLoadMaster);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addAccountLoadData", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountLodData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addAccountLodData(@RequestBody AccountLoadMaster accountLoadMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountLoadMaster accountLoadMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountLoadMaster.class);
			
			accountLoadMaster = accountLoadMasterService.saveAccountLoadMasterInfo(accountLoadMaster);
			if(accountLoadMaster != null && accountLoadMaster.getStrID() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setAccountLoadMaster(accountLoadMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} 
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/loadBalance", method = RequestMethod.POST)
//	public ResponseEntity<?> loadAccountData(@RequestBody AccountLoadMaster accountLoadMaster) 
	public ResponseEntity<?> loadAccountData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountLoadMaster accountLoadMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountLoadMaster.class);
			
			accountLoadMaster = accountLoadMasterService.saveAccountLoadMasterInfo(accountLoadMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountLoadMaster);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/loadBalnce", method = RequestMethod.POST)
	public ResponseEntity<?> loadAccountBalData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> loadAccountBalData(@RequestBody AccountLoadMaster accountLoadMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountLoadMaster accountLoadMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountLoadMaster.class);
			
			accountLoadMaster = accountLoadMasterService.saveAccountLoadMasterInfo(accountLoadMaster);
			if(accountLoadMaster != null && accountLoadMaster.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
			processWebResponse.setAccountLoadMaster(accountLoadMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} 
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
}
