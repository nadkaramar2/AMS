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
import ams.cms.model.ParticipantWiseWalletMaster;
import ams.cms.services.ParticipantWiseWalletService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/participant_wallet")
public class ParticipantWiseWalletController 
{
	@Autowired
	ParticipantWiseWalletService participantWiseWalletService;
	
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
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantWiseWalletMaster participantWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantWiseWalletMaster.class);
			
			participantWiseWalletMaster = participantWiseWalletService.addParticipantWiseWallet(participantWiseWalletMaster);
			if (participantWiseWalletMaster.getStrID()!=null)
			{
				return ResponseEntity.ok(participantWiseWalletMaster);
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/getParticipantBasedMcc", method = RequestMethod.POST)
	public ResponseEntity<?> getParticipantBasedMccListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getParticipantBasedMccListData(@RequestBody ParticipantWiseWalletMaster participantWiseWalletMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantWiseWalletMaster participantWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantWiseWalletMaster.class);
			
			//List<ParticipantWiseWalletMaster> mccListData = participantWiseWalletService.getParticipantBasedMcc(participantWiseWalletMaster);
			List<ParticipantWiseWalletMaster> mccListData = participantWiseWalletService.getParticipantBasedMccAndDescr(participantWiseWalletMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				return ResponseEntity.ok(mccListData);
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	@RequestMapping(value = "/getParticpantBasedMcc", method = RequestMethod.POST)
	public ResponseEntity<?> getParticpantBasedMccListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getParticpantBasedMccListData(@RequestBody ParticipantWiseWalletMaster participantWiseWalletMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantWiseWalletMaster participantWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantWiseWalletMaster.class);
			
			List<ParticipantWiseWalletMaster> mccListData = participantWiseWalletService.getParticipantBasedMccAndDescr(participantWiseWalletMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMccParticipantListData(mccListData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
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
	
	
	//added for pagination -done-
		@RequestMapping(value = "/getParticpantBasedMcc/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getParticpantBasedMccListDataPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//		public ResponseEntity<?> getParticpantBasedMccListDataPaginationData(
//		@RequestBody ParticipantWiseWalletMaster participantWiseWalletMaster,@PathVariable long pageno, @PathVariable long rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				ParticipantWiseWalletMaster participantWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantWiseWalletMaster.class);
				
				processWebResponse = participantWiseWalletService.getParticipantBasedMccAndDescrPaginationData(participantWiseWalletMaster,pageno,rwcount);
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
		
	
	@RequestMapping(value = "/addPartcipantWiseWallet", method = RequestMethod.POST)
	public ResponseEntity<?> addPartcipantWiseWallet(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addPartcipantWiseWallet(@RequestBody ParticipantWiseWalletMaster participantWiseWalletMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantWiseWalletMaster participantWiseWalletMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantWiseWalletMaster.class);
			
			participantWiseWalletMaster = participantWiseWalletService.addParticipantWiseWallet(participantWiseWalletMaster);
			if (participantWiseWalletMaster.getStrID()!=null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setParticipantWiseWalletMaster(participantWiseWalletMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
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
	
}
