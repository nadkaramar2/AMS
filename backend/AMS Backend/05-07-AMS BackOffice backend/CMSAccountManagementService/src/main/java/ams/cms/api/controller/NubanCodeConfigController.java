package ams.cms.api.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.NUBANAccountDto;
import ams.cms.api.model.NubanCodeConfig;
import ams.cms.api.service.NubanCodeConfigService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping(value = "/nubanCode")
public class NubanCodeConfigController {

	@Autowired
	private NubanCodeConfigService nubanCodeConfigService;
	
	@Autowired
	AccountTypeMasterService  accountTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addNubanCodeConfig(@RequestBody NubanCodeConfig nubanCodeConfig)
	{
		int addNubanCodeConfig = 0;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NubanCodeConfig nubanCodeConfig = new ObjectMapper().readValue(decryptPayloadReq, NubanCodeConfig.class);
			
			addNubanCodeConfig = nubanCodeConfigService.addNubanCodeConfig(nubanCodeConfig);
//			if(addNubanCodeConfig>0) {
//				return new ResponseEntity<>("Nuban Configured",HttpStatus.OK);
//			}
//			//nubanCodeConfigService.addNewNubanCodeConfig(nubanCodeConfig);
//			return new ResponseEntity<>("Nuban Code already Configured",HttpStatus.OK);
//			return new ResponseEntity<>(addNubanCodeConfig,HttpStatus.OK);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(addNubanCodeConfig);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(addNubanCodeConfig);
		return ResponseEntity.ok(encryptProcessResponse);
		

	}
	
	@RequestMapping(value = "/get", method = RequestMethod.POST)
	public ResponseEntity<?> getNubanCodeConfig(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNubanCodeConfig(@RequestBody NubanCodeConfig nubanCondeConfig)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NubanCodeConfig nubanCondeConfig = new ObjectMapper().readValue(decryptPayloadReq, NubanCodeConfig.class);
			
			List<NubanCodeConfig> nubanCodeConfig = nubanCodeConfigService.getNubanCodeConfig(nubanCondeConfig);
			
			if(nubanCodeConfig != null && nubanCodeConfig.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully.");
				processWebResponse.setNubanCodeConfig(nubanCodeConfig);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Blank Data.");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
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
	
	@RequestMapping(value = "/getNubanCode", method = RequestMethod.POST)
	public ResponseEntity<?> getNubanCodeConfigMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getNubanCodeConfigMaster(@RequestBody NubanCodeConfig nubanCondeConfig)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NubanCodeConfig nubanCondeConfig = new ObjectMapper().readValue(decryptPayloadReq, NubanCodeConfig.class);
			
			NubanCodeConfig nubanCodeConfig = nubanCodeConfigService.getNubanCodeConfgObject(nubanCondeConfig);
			if(nubanCodeConfig != null && nubanCodeConfig.getStrId() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully.");
				processWebResponse.setNubanCodeConfigObject(nubanCodeConfig);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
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
	
	
	@RequestMapping(value = "/getNUBAN", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountNo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountNo(@RequestBody NUBANAccountDto nUBANAccountDto)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NUBANAccountDto nUBANAccountDto = new ObjectMapper().readValue(decryptPayloadReq, NUBANAccountDto.class);
			
			NUBANAccountDto accountNo = nubanCodeConfigService.getAccountNo(nUBANAccountDto);
			if(accountNo != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully.");
				processWebResponse.setnUBANAccountDto(nUBANAccountDto);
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
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/checkConfig", method = RequestMethod.POST)
	public ResponseEntity<?> isConfigCodeExists(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isConfigCodeExists(@RequestBody NubanCodeConfig nubanCodeConfig)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NubanCodeConfig nubanCodeConfig = new ObjectMapper().readValue(decryptPayloadReq, NubanCodeConfig.class);
			
			boolean configCodeExists = nubanCodeConfigService.isConfigCodeExists(nubanCodeConfig);
			if(configCodeExists)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully.");
				processWebResponse.setConfigCodeExists(String.valueOf(configCodeExists));
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Duplicate.");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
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
