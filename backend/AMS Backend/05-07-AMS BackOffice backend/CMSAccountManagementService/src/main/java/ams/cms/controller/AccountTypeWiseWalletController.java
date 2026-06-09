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
import ams.cms.model.AccountTypeWiseWalletMaster;
import ams.cms.services.AccountTypeWiseWalletService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account_type_wallet")
public class AccountTypeWiseWalletController 
{
	@Autowired
	AccountTypeWiseWalletService accountTypeWiseWalletService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeWiseBlockMCCMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addAccountTypeWiseWallet(@RequestBody AccountTypeWiseWalletMaster accountTypeWiseWalletMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseWalletMaster accountTypeWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseWalletMaster.class);
			
			accountTypeWiseWalletMaster = accountTypeWiseWalletService.addAccountTypeWiseWallet(accountTypeWiseWalletMaster);
			if (accountTypeWiseWalletMaster.getStrID() != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeWiseWalletMaster);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}			
		}
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/accountTypeBasedWallet", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeBasedWallet(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeBasedWallet(@RequestBody AccountTypeWiseWalletMaster accountTypeWiseWalletMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseWalletMaster accountTypeWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseWalletMaster.class);
			
			List<AccountTypeWiseWalletMaster> accountTypeWiseWalletMasters = accountTypeWiseWalletService.getAccountTypeWiseWalletMasterList(accountTypeWiseWalletMaster);
			if (accountTypeWiseWalletMasters != null && accountTypeWiseWalletMasters.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeWiseWalletMasters);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}		
			
		}
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addAccountTypWiseWallet", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountTypWiseWallet(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addAccountTypWiseWallet(@RequestBody AccountTypeWiseWalletMaster accountTypeWiseWalletMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseWalletMaster accountTypeWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseWalletMaster.class);
			
			accountTypeWiseWalletMaster = accountTypeWiseWalletService.addAccountTypeWiseWallet(accountTypeWiseWalletMaster);
			if (accountTypeWiseWalletMaster.getStrID() != null)
			{
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setAccountTypeWiseWalletMaster(accountTypeWiseWalletMaster);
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
			System.out.println("Exception in addAccountTypeWiseWallet::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/accountTypBasedWallet", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypBasedWallet(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypBasedWallet(@RequestBody AccountTypeWiseWalletMaster accountTypeWiseWalletMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseWalletMaster accountTypeWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseWalletMaster.class);
			
			List<AccountTypeWiseWalletMaster> accountTypeWiseWalletMasters = accountTypeWiseWalletService.getAccountTypeWiseWalletMasterList(accountTypeWiseWalletMaster);
			if (accountTypeWiseWalletMasters != null && accountTypeWiseWalletMasters.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountTypeWiseWalletMasters(accountTypeWiseWalletMasters);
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
			System.out.println("Exception in addAccountTypeWiseWallet::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/accountTypBasedWallet/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypBasedWallet(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno,@PathVariable long rwcount)
//	public ResponseEntity<?> getAccountTypBasedWalletPaginationData(@RequestBody AccountTypeWiseWalletMaster accountTypeWiseWalletMaster,@PathVariable long pageno,@PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeWiseWalletMaster accountTypeWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeWiseWalletMaster.class);
			
			processWebResponse = accountTypeWiseWalletService.getAccountTypeWiseWalletMasterListPaginationData(accountTypeWiseWalletMaster,pageno ,rwcount);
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
	}
	
}
