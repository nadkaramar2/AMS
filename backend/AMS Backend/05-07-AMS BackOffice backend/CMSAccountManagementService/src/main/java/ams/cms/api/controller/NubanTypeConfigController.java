package ams.cms.api.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.NubanTypeConfig;
import ams.cms.api.service.NubanTypeConfigService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.util.ProcessWebResponse;



@RestController
@RequestMapping(value = "/nubanType")
public class NubanTypeConfigController {

	@Autowired
	private NubanTypeConfigService nubanTypeConfigService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/getType", method = RequestMethod.GET)
	public ResponseEntity<?> getNubanTypes()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		List<NubanTypeConfig> nubanTypes = nubanTypeConfigService.getNubanTypes();
		if(nubanTypes.size() > 0 && nubanTypes != null)
		{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully.");
			processWebResponse.setNubanTypes(nubanTypes);
		}
		else
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Data not Found.");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getDescription", method = RequestMethod.POST)
	public ResponseEntity<?> getNubanTypeDescription(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNubanTypeDescription(@RequestBody NubanTypeConfig nubanTypeConfig)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NubanTypeConfig nubanTypeConfig = new ObjectMapper().readValue(decryptPayloadReq, NubanTypeConfig.class);
			NubanTypeConfig nubanTypes = nubanTypeConfigService.getNubanTypeDescription(nubanTypeConfig);
			if( nubanTypes != null && nubanTypes.getStrId() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully.");
				processWebResponse.setNubanTypeConfig(nubanTypes);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found.");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
}
