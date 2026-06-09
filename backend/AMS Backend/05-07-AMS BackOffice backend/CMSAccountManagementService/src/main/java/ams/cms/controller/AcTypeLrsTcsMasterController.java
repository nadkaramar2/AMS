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
import ams.cms.model.AcTypeLrsTcsMaster;
import ams.cms.model.AccountWiseCharges;
import ams.cms.services.AcTypeLrsTcsMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/AcTypeLrsTcsMaster") 
public class AcTypeLrsTcsMasterController {
	
	@Autowired
	AcTypeLrsTcsMasterService acTypeLrsTcsMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addLrsTcs", method = RequestMethod.POST)
	public ResponseEntity<?> addLrsTcs(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addLrsTcs(@RequestBody AcTypeLrsTcsMaster acTypeLrsTcsMaster) 
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			//boolean categorytypeExit = categoryTypeService.isAlreadyExist(acTypeLrsTcsMaster);
		//	if(!categorytypeExit) 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AcTypeLrsTcsMaster acTypeLrsTcsMaster = new ObjectMapper().readValue(decryptPayloadReq, AcTypeLrsTcsMaster.class);
			
				acTypeLrsTcsMaster = acTypeLrsTcsMasterService.addLrsTcs(acTypeLrsTcsMaster);
				if(acTypeLrsTcsMaster!=null ) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Sucessfully Added.");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Added ");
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
