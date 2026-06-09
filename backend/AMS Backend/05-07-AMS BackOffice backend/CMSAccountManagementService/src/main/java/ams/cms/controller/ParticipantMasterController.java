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
import ams.cms.model.ParticipantMaster;
import ams.cms.services.ParticipantMasterService;
import ams.cms.services.UserMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/participant_master")
public class ParticipantMasterController {

	@Autowired
	ParticipantMasterService participantMasterService;
	
	@Autowired
	UserMasterService userMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addParticipant(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addParticipant(@RequestBody ParticipantMaster participantMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantMaster participantMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantMaster.class);
			
			int isAlreadyExists = participantMasterService.isAlreasyExists(participantMaster);
			if(isAlreadyExists == 0)
			{
			  ParticipantMaster participantMasterObj =   participantMasterService.addParticipant(participantMaster);
			  if(participantMaster != null && participantMasterObj.getStrID() != null)
			  { 
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Save.");
				  processWebResponse.setParticipantMaster(participantMasterObj.getStrID());
			  }
			  else 
			  {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Data Not Saved "); 
			  }
			}
			else 
			 {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Participant Already Exists."); 
			 }
		}
		catch (Exception e)
		{
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getAllParticipantList", method = RequestMethod.POST)
//	public ResponseEntity<?> getAllParticipantList(HttpServletRequest request, @RequestBody PayloadRequest req)
	public ResponseEntity<?> getAllParticipantList(@RequestBody ParticipantMaster participantMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
//			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
//			ParticipantMaster participantMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantMaster.class);
			
			String roleId =	userMasterService.userRole(participantMaster.getLoginid());
			if(roleId != null)
			{
			if(!roleId.equalsIgnoreCase("SuperAdmin"))
			{
			  List<ParticipantMaster> participantMasterList =   participantMasterService.getAllParticipantList(participantMaster);
			
			  if(participantMasterList != null && participantMasterList.size() > 0)
			  { 
				  processWebResponse.setParticipantMasterObj(participantMasterList);
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Retrieved.");
				  processWebResponse.setIsParticipantListEmpty("false");
			  }
			  else 
			  {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Data not Found "); 
			  }
			}
			else
			{
				 processWebResponse.setCode("S0000"); 
				 processWebResponse.setStatus("Success");
				 processWebResponse.setMessage("SuperAdmin"); 
				 processWebResponse.setIsParticipantListEmpty("true");
			}
			}
			else
			{
				 processWebResponse.setCode("E0000"); 
				 processWebResponse.setStatus("Failed");
				 processWebResponse.setMessage("User Not Found"); 
			}
		}
		catch (Exception e)
		{
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
//		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
//  		return ResponseEntity.ok(encryptProcessResponse);
	    return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getAllParticipants", method = RequestMethod.POST)
	public ResponseEntity<?> getAllParticipants(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllParticipants(@RequestBody ParticipantMaster participantMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantMaster participantMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantMaster.class);
			
			  List<ParticipantMaster> participantMasterList =   participantMasterService.getAllParticipantList(participantMaster);
			  if(participantMasterList != null && participantMasterList.size() > 0)
			  { 
				  processWebResponse.setParticipantMasterObj(participantMasterList);
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Retrieved.");
				  processWebResponse.setIsParticipantListEmpty("false");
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
			System.out.println("Exception in ::"+e);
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
