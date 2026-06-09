package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.ConvenienceVatTypeMaster;
import ams.cms.services.ConvenienceVatTypeService;

import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping("/convenienceVatTypeMaster")
public class ConvenienceVatTypeController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(ConvenienceVatTypeController.class);

	@Autowired
	private ConvenienceVatTypeService convenienceVatTypeService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/addConvenienceVatType", method = RequestMethod.POST)
	public ResponseEntity<?> saveConvenienceVatTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveConvenienceVatTypeData(@RequestBody ConvenienceVatTypeMaster convenienceVatTypeMaster) 
	{
	  ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		ConvenienceVatTypeMaster convenienceVatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, ConvenienceVatTypeMaster.class);
			
		String convenienceGlAccounType = convenienceVatTypeMaster.getConvenienceVatGlType();
		if(convenienceGlAccounType != null && convenienceGlAccounType.length() > 0)
		{
			 String[] glAccountypArray = convenienceGlAccounType.split("-");
			 convenienceVatTypeMaster.setConvenienceVatGlType(glAccountypArray[0]);
			 convenienceVatTypeMaster.setConvenienceVatglAccountNumber(glAccountypArray[1]);
		} 
		
		ConvenienceVatTypeMaster convenienceVatType =  convenienceVatTypeService.saveConvenienceVatTypeList(convenienceVatTypeMaster);
		 if(convenienceVatType != null && convenienceVatType.getConvenienceVatType() != null)
			{
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Failed to add data ");
			}
		} 
		catch (Exception e) {
			System.out.println("Exception in saveConvenienceVatTypeData::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getConvenienceVatType", method = RequestMethod.POST)
//	public ResponseEntity<?> getMscVatType(HttpServletRequest request, @RequestBody PayloadRequest req)
	public ResponseEntity<?> getMscVatType(@RequestBody ConvenienceVatTypeMaster convenienceVatTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			List<ConvenienceVatTypeMaster> list =  convenienceVatTypeService.getConvenienceVatTypeList();
			if(list != null && list.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setConvenienceVatTypeList(list);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Data not Retrieved.");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

}
