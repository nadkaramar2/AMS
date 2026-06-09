package ams.cms.controller;

import java.util.List;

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
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountTranMaster;
import ams.cms.services.AccountTranMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/accountTxnMaster")
public class AccountTranMasterController 
{
	@Autowired
	AccountTranMasterService accountTranMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountTransactionMasterData(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> addAccountTransactionMasterData(@RequestBody AccountTranMaster accountTranMaster) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			accountTranMaster = accountTranMasterService.addAccountTransactionData(accountTranMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTranMaster.getStrID());
	  		return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/searchTransactionByTxnId", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionByTxnId(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getTransactionByTxnId(@RequestBody AccountTranMaster accountTranMaster) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			List<AccountTranMaster> txnbyId = accountTranMasterService.getTransactionByTxnId(accountTranMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnbyId);
	  		return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addData", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountTransactionMastrData(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> addAccountTransactionMastrData(@RequestBody AccountTranMaster accountTranMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			accountTranMaster = accountTranMasterService.addAccountTransactionData(accountTranMaster);
			if(accountTranMaster != null && accountTranMaster.getStrID() != null )
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
			processWebResponse.setStrID(accountTranMaster.getStrID());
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
	
	@RequestMapping(value = "/searchTransationByTxnId", method = RequestMethod.POST)
	public ResponseEntity<?> getTransationByTxnId(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getTransationByTxnId(@RequestBody AccountTranMaster accountTranMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			List<AccountTranMaster> txnbyId = accountTranMasterService.getTransactionByTxnId(accountTranMaster);
			if(txnbyId != null && txnbyId.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTranMaster(txnbyId);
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
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	  //for Pagination
		@RequestMapping(value = "/searchTransationByTxnId/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable long pageno, @PathVariable long rwcount) 
		//  public ResponseEntity<?> getTransationByTxnIdpaginationData(@RequestBody AccountTranMaster accountTranMaster,@PathVariable long pageno, @PathVariable long rwcount)
		{
			ProcessWebResponse ProcessWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
				
				ProcessWebResponse processWebResponse=accountTranMasterService.getTransationByTxnIdpaginationData(accountTranMaster,pageno,rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  		return ResponseEntity.ok(encryptProcessResponse);
		  		
			}
			catch(Exception e)
			{
				ProcessWebResponse.setCode("E0000");
				ProcessWebResponse.setStatus("Failed");
				ProcessWebResponse.setMessage("Internal Server Error ");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(ProcessWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
			
		}
	}
