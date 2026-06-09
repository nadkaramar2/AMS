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
import ams.cms.model.AccountTransactionLimitation;
import ams.cms.services.AccountTransactionLimitationService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account-txn-limit")
public class AccountTransactionLimitationController 
{
	@Autowired
	AccountTransactionLimitationService accountTransactionLimitationService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getAccountTxnLimit", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTxnLimitBasedOnParam(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountTxnLimitBasedOnParam(@RequestBody AccountTransactionLimitation accountTransactionLimitation) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTransactionLimitation accountTransactionLimitation = new ObjectMapper().readValue(decryptPayloadReq, AccountTransactionLimitation.class);
			
			AccountTransactionLimitation accountTransactionLimitationObj = accountTransactionLimitationService.getAccountTxnLimitBasedOnParam(accountTransactionLimitation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTransactionLimitationObj);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountTxLimit", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTxLimitBasedOnParam(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountTxLimitBasedOnParam(@RequestBody AccountTransactionLimitation accountTransactionLimitation) 
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTransactionLimitation accountTransactionLimitation = new ObjectMapper().readValue(decryptPayloadReq, AccountTransactionLimitation.class);
			
			AccountTransactionLimitation accountTransactionLimitationObj = accountTransactionLimitationService.getAccountTxnLimitBasedOnParam(accountTransactionLimitation);
			if(accountTransactionLimitationObj != null && accountTransactionLimitationObj.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountTransactionLimitationObj(accountTransactionLimitationObj);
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
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
}
