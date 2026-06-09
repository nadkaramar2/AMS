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
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.AccountTypeWiseBlockedMccMaster;
import ams.cms.services.AccountTypeWiseBlockedMccService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/blocked_mcc_account_type_wise")
public class AccountTypeWiseBlockedMccController 
{
	@Autowired
	AccountTypeWiseBlockedMccService accountTypeWiseBlockedMccService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountTypeWiseBlockMccCodes(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addAccountTypeWiseBlockMccCodes(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster)
	{
		String result = null;
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			accountTypeWiseBlockedMccMaster = accountTypeWiseBlockedMccService.addAccountTypeWiseBlockedMcc(accountTypeWiseBlockedMccMaster);
			if (accountTypeWiseBlockedMccMaster.getStrID() != null) {
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeWiseBlockedMccMaster);
		  		return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(accountTypeWiseBlockedMccMaster);
			}
		} catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/addMccCode", method = RequestMethod.POST)
//	public ResponseEntity<?> addAccountTypeWiseBlockMccCode(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster)
	public ResponseEntity<?> addAccountTypeWiseBlockMccCode(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			accountTypeWiseBlockedMccMaster = accountTypeWiseBlockedMccService.addAccountTypeWiseBlockedMcc(accountTypeWiseBlockedMccMaster);
			if (accountTypeWiseBlockedMccMaster.getStrID() != null && accountTypeWiseBlockedMccMaster.getStrID() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setAccountTypeWiseBlockedMccMaster(accountTypeWiseBlockedMccMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
		} catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}

	@RequestMapping(value = "/getUnblockMCC", method = RequestMethod.POST)
	public ResponseEntity<?> getBlockMccData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getBlockMccData(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster)
	{
		String result = null;
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMccMasters = accountTypeWiseBlockedMccService.getAccountTypeWiseUnBlockedMccMaster(accountTypeWiseBlockedMccMaster);

			if (accountTypeWiseBlockedMccMasters != null && accountTypeWiseBlockedMccMasters.size() > 0) {
				
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		  		return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(accountTypeWiseBlockedMccMasters);
			}
		} catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/getUnblockMcc", method = RequestMethod.POST)
	public ResponseEntity<?> getBlockMCCData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getBlockMCCData(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMccMasters = accountTypeWiseBlockedMccService.getAccountTypeWiseUnBlockedMccMaster(accountTypeWiseBlockedMccMaster);

			if (accountTypeWiseBlockedMccMasters != null && accountTypeWiseBlockedMccMasters.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeWiseBlockedMccMasters(accountTypeWiseBlockedMccMasters);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Fetched ");
			}
		} catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}

	@RequestMapping(value = "/getBlockMccAccountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeWiseUnBlockedMccMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeWiseUnBlockedMccMaster(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster) 
	{
		String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMccMasters = accountTypeWiseBlockedMccService
					.getAccountTypeWiseUnBlockedMccMaster(accountTypeWiseBlockedMccMaster);

			if (accountTypeWiseBlockedMccMasters != null && accountTypeWiseBlockedMccMasters.size() > 0) {
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeWiseBlockedMccMasters);
		  		return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(accountTypeWiseBlockedMccMasters);
			}
		} catch (Exception e) {
			System.out.println("Exception in ::::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}

	
	
	
	// Prashant
	@RequestMapping(value = "/getBlockMccListAccountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeWiseBlockMccMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeWiseBlockMccMaster(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster)
	{
		String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMcc = accountTypeWiseBlockedMccService.getBlockMccListAccountTypeWise(accountTypeWiseBlockedMccMaster);

			if (accountTypeWiseBlockedMcc != null && accountTypeWiseBlockedMcc.size() > 0) {
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeWiseBlockedMcc);
		  		return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(accountTypeWiseBlockedMcc);
			}
		} catch (Exception e) {
			System.out.println("Exception in ::::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);

	}
	
	@RequestMapping(value = "/getBlockMccAcountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeWiseUnBlockedMCCMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeWiseUnBlockedMCCMaster(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();

		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMccMasters = accountTypeWiseBlockedMccService.getAccountTypeWiseUnBlockedMccMaster(accountTypeWiseBlockedMccMaster);

			if (accountTypeWiseBlockedMccMasters != null && accountTypeWiseBlockedMccMasters.size() > 0)
			{
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeWiseBlockedMccMasters(accountTypeWiseBlockedMccMasters);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Fetched ");
			}
		} catch (Exception e) {
			System.out.println("Exception in ::::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}

	//for Pagination
	@RequestMapping(value = "/getBlockMccAcountTypeWise/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeWiseUnBlockedMCCMaster(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getAccountTypeWiseUnBlockedMCCMasterPaginationData(@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			processWebResponse = accountTypeWiseBlockedMccService.getAccountTypeWiseUnBlockedMCCMasterPaginationData(accountTypeWiseBlockedMccMaster,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
	  		
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}

	@RequestMapping(value = "/getBlockMccListAcountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeWiseBlockMCCMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeWiseBlockMCCMaster(
//			@RequestBody AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();

		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseBlockedMccMaster.class);
			
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMcc = accountTypeWiseBlockedMccService.getBlockMccListAccountTypeWise(accountTypeWiseBlockedMccMaster);

			if (accountTypeWiseBlockedMcc != null && accountTypeWiseBlockedMcc.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeWiseBlockedMccMasters(accountTypeWiseBlockedMcc);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Fetched ");
			}
		} catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			System.out.println("Exception in ::::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);

	}
}
