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
import ams.cms.model.ParticipantWiseWalletMaster;
import ams.cms.model.WalletAccountMaster;
import ams.cms.services.WalletAccountMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/wallet_account")
public class WalletAccountMasterController 
{
	@Autowired
	WalletAccountMasterService walletAccountMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addParticipantWiseWallet(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addParticipantWiseWallet(@RequestBody ParticipantWiseWalletMaster participantWiseWalletMaster)
	{
		String result = null;
		try 
		{
			
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	@RequestMapping(value = "/getLinkedAccountWalletList", method = RequestMethod.POST)
	//public ResponseEntity<?> getLinkedAccountWalletList(@RequestBody WalletAccountMaster walletAccountMaster)
	
	public ResponseEntity<?> getLinkedAccountWalletList(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			WalletAccountMaster walletAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, WalletAccountMaster.class);
			
			List<WalletAccountMaster> walletAccountMasters = walletAccountMasterService.getLinkedAccountWalletList(walletAccountMaster);
			return ResponseEntity.ok(walletAccountMasters);
		}
		catch (Exception e) {
			System.out.println("Exception in getLinkedAccountWalletList::"+e);
			e.printStackTrace();
		}
		 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	//---------------------------------------------------------//
	@RequestMapping(value = "/addParticipantWiseWallet", method = RequestMethod.POST)
	public ResponseEntity<?> addParticipantWisWallet(@RequestBody ParticipantWiseWalletMaster participantWiseWalletMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
	
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	@RequestMapping(value = "/getLinkedAccountWalletLst", method = RequestMethod.POST)
	//public ResponseEntity<?> getLinkedAccountWalletLst(@RequestBody WalletAccountMaster walletAccountMaster)
	public ResponseEntity<?> getLinkedAccountWalletLst(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			WalletAccountMaster walletAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, WalletAccountMaster.class);
			
			List<WalletAccountMaster> walletAccountMasters = walletAccountMasterService.getLinkedAccountWalletList(walletAccountMaster);
			if( walletAccountMasters != null && walletAccountMasters.size() >0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setWalletAccountMasters(walletAccountMasters);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Fetched ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getLinkedAccountWalletList::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
}
