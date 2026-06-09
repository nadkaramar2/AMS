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
import ams.cms.model.RevolvingCreditInterestTxn;
import ams.cms.services.RevolvingCreditInterestTxnService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/revolvingCreditInterestTxn")
public class RevolvingCreditInterestTxnController {
	
	@Autowired
	RevolvingCreditInterestTxnService revolvingCreditInterestTxnService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	//public ResponseEntity<?> addAccountStatementData(@RequestBody RevolvingCreditInterestTxn revolvingCreditInterestTxn) 
	public ResponseEntity<?> addAccountStatementData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RevolvingCreditInterestTxn revolvingCreditInterestTxn = new ObjectMapper().readValue(decryptPayloadReq, RevolvingCreditInterestTxn.class);
			
			revolvingCreditInterestTxn = revolvingCreditInterestTxnService.addAccountTransactionData(revolvingCreditInterestTxn);
			return ResponseEntity.ok(revolvingCreditInterestTxn);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	//------------------------------------------------------------------------//
	@RequestMapping(value = "/addAccountStatmentData", method = RequestMethod.POST)
	//public ResponseEntity<?> addAccountStatmentData(@RequestBody RevolvingCreditInterestTxn revolvingCreditInterestTxn) 
	public ResponseEntity<?> addAccountStatmentData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{	
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RevolvingCreditInterestTxn revolvingCreditInterestTxn = new ObjectMapper().readValue(decryptPayloadReq, RevolvingCreditInterestTxn.class);
			
			revolvingCreditInterestTxn = revolvingCreditInterestTxnService.addAccountTransactionData(revolvingCreditInterestTxn);
			if(revolvingCreditInterestTxn != null && revolvingCreditInterestTxn.getStrId() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setRevolvingCreditInterestTxn(revolvingCreditInterestTxn);
			} 
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
		}
		catch (Exception e) {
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
