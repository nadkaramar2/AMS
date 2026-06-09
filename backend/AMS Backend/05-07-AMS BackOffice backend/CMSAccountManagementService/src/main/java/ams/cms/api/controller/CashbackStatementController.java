package ams.cms.api.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.api.model.CashbackAccountStatementResponse;
import ams.cms.api.service.CashbackStatementService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;

@RestController
@RequestMapping("/cashback")
public class CashbackStatementController 
{
	
	@Autowired
	private CashbackStatementService cashbackStatementService;
	
	@Autowired
	DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/statement", method = RequestMethod.POST)
	public ResponseEntity<?> getCashbackStatement(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCashbackStatement(@RequestBody CashbackAccountStatement cashbackAccountStatement )
	{
		CashbackAccountStatementResponse processResponse = new CashbackAccountStatementResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CashbackAccountStatement cashbackAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, CashbackAccountStatement.class);
			
			processResponse = cashbackStatementService.getCashbackStatement(cashbackAccountStatement);
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setSuccess(false);
			processResponse.setMessage("Internal Server Error - "+e.getMessage());
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}

}
