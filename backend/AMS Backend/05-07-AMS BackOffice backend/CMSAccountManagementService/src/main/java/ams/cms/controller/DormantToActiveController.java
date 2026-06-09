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

import ams.cms.api.model.FeeTypeMaster;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.DormantToActiveMaster;
import ams.cms.services.DormantToActiveService;
import ams.cms.util.ProcessResponse;

@RestController
@RequestMapping("/dormantToActive")
public class DormantToActiveController 
{

	@Autowired
	DormantToActiveService dormantToActiveService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/getPendingCheckerUserList", method = RequestMethod.GET)
	public ResponseEntity<?> getPendingCheckerUserList() 
	{
		ProcessResponse processResponse = new ProcessResponse();
		//String result = null;
		try {
			DormantToActiveMaster dormantToActiveMaster = new DormantToActiveMaster();
			List<DormantToActiveMaster> dormantToActiveMasters = dormantToActiveService.getPendingCheckerUserList(dormantToActiveMaster);
			
			if (dormantToActiveMasters.size() > 0) 
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetch Scussefully");
				processResponse.setDormantToActiveMasters(dormantToActiveMasters);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
				return ResponseEntity.ok(encryptProcessResponse);
			}else {
			
				processResponse.setCode("E0000");
				processResponse.setMessage("No Data Found");
				
			}

		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAuthorizedList", method = RequestMethod.POST)
	public ResponseEntity<?> getDormantAuthorizedList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getDormantAuthorizedList(@RequestBody DormantToActiveMaster dormantToActiveMaster) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		//String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DormantToActiveMaster dormantToActiveMaster = new ObjectMapper().readValue(decryptPayloadReq, DormantToActiveMaster.class);
			
			List<DormantToActiveMaster> dormantToActiveMasters = dormantToActiveService.getDormantAuthorizedList(dormantToActiveMaster);
			
			if (dormantToActiveMasters.size() > 0) 
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetch Scussefully");
				processResponse.setDormantToActiveMasters(dormantToActiveMasters);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
				return ResponseEntity.ok(encryptProcessResponse);
			}else {
			
				processResponse.setCode("E0000");
				processResponse.setMessage("No Data Found");
				
			}

		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getRejectedList", method = RequestMethod.POST)
	public ResponseEntity<?> getDormantRejectedList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getDormantRejectedList(@RequestBody DormantToActiveMaster dormantToActiveMaster) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		//String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DormantToActiveMaster dormantToActiveMaster = new ObjectMapper().readValue(decryptPayloadReq, DormantToActiveMaster.class);
	
			List<DormantToActiveMaster> dormantToActiveMasters = dormantToActiveService.getDormantRejectedList(dormantToActiveMaster);
			
			if (dormantToActiveMasters.size() > 0) 
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetch Scussefully");
				processResponse.setDormantToActiveMasters(dormantToActiveMasters);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
				return ResponseEntity.ok(encryptProcessResponse);
			}else {
			
				processResponse.setCode("E0000");
				processResponse.setMessage("No Data Found");
				
			}

		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

}
