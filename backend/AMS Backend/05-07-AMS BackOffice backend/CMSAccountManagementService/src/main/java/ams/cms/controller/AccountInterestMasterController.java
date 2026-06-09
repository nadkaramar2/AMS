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
import ams.cms.model.AccountInterestMaster;
import ams.cms.services.AccountInterestMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account-wise-credit-interest")
public class AccountInterestMasterController 
{
	@Autowired
	private AccountInterestMasterService accountInterestMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getOutStandingInterest", method = RequestMethod.POST)
	public ResponseEntity<?> getOutStandingInterestList(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getOutStandingInterestList(@RequestBody AccountInterestMaster accountInterestMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountInterestMaster accountInterestMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountInterestMaster.class);
			
			List<AccountInterestMaster> accountInterestMasters = accountInterestMasterService.getOutStandingInterestList(accountInterestMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInterestMasters);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getOutStandingIntrest", method = RequestMethod.POST)
	public ResponseEntity<?> getOutStandingIntrestList(HttpServletRequest request, @RequestBody PayloadRequest req)
//  public ResponseEntity<?> getOutStandingIntrestList(@RequestBody AccountInterestMaster accountInterestMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountInterestMaster accountInterestMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountInterestMaster.class);
			
			List<AccountInterestMaster> accountInterestMasters = accountInterestMasterService.getOutStandingInterestList(accountInterestMaster);
			if(accountInterestMasters != null && accountInterestMasters.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountInterestMasters(accountInterestMasters);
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
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
}
