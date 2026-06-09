package ams.cms.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.handler.AccountWiseChargesHandler;
import ams.cms.model.AccountTypeWiseWalletMaster;
import ams.cms.model.AccountWiseCharges;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/accountWiseCharge") 
public class AccountWiseChargesController 
{
	@Autowired
	AccountWiseChargesHandler accountWiseChargesHandler;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/processToCharge", method = RequestMethod.POST) 
	public ResponseEntity<?> getAccountTypBasedWallet(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToCharge(@RequestBody AccountWiseCharges accountWiseCharges) 
	{ 
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountWiseCharges accountWiseCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountWiseCharges.class);
			
			AccountWiseCharges accountWiseChargesReq = accountWiseChargesHandler.processToCharge(accountWiseCharges);	
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountWiseChargesReq);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToCharge::"+e);
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/procesToCharge", method = RequestMethod.POST) 
	public ResponseEntity<?> procesToCharge(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> procesToCharge(@RequestBody AccountWiseCharges accountWiseCharges) 
	{ 
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountWiseCharges accountWiseCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountWiseCharges.class);
			
			AccountWiseCharges accountWiseChargesReq = accountWiseChargesHandler.processToCharge(accountWiseCharges);
			if(accountWiseChargesReq != null && accountWiseChargesReq.getStrTransactionId() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Processed.");
			processWebResponse.setAccountWiseCharges(accountWiseChargesReq);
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
			System.out.println("Exception in processToCharge::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
}
