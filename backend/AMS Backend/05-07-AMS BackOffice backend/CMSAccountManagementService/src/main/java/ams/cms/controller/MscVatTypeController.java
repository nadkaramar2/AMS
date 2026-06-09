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
import ams.cms.model.MscVatTypeMaster;
import ams.cms.services.MscVatTypeService;

import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping("/mscVatTypeMaster")
public class MscVatTypeController
{
	private AMSLogger amsLogger = AMSLogger.getInstance(MscVatTypeController.class);

	@Autowired
	private MscVatTypeService mscVatTypeService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/saveMscVatType", method = RequestMethod.POST)
	public ResponseEntity<?> saveMscTypeMasterData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveMscTypeMasterData(@RequestBody MscVatTypeMaster mscVatTypeMaster) 
	{
	  ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MscVatTypeMaster mscVatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, MscVatTypeMaster.class);

			String mscGlAccounType = mscVatTypeMaster.getMscVatGlType();
			if(mscGlAccounType != null && mscGlAccounType.length() > 0)
			{
				 String[] glAccountypArray = mscGlAccounType.split("-");
				 mscVatTypeMaster.setMscVatGlType(glAccountypArray[0]);
				 mscVatTypeMaster.setMscVatglAccountNumber(glAccountypArray[1]);
			} 
			MscVatTypeMaster mscVatType =  mscVatTypeService.saveMscVatTypeList(mscVatTypeMaster);
			 if(mscVatType != null && mscVatType.getMscVatType() != null)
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
			System.out.println("Exception in saveMscTypeMasterData::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getMscVatType", method = RequestMethod.POST)
	public ResponseEntity<?> getMscVatType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMscVatType(@RequestBody MscVatTypeMaster mscVatTypeMaster)
	{
		amsLogger.writeExceptionLog("getMscVatType inside pramod" );
		amsLogger.writeInfoLog("infologs Pramod");
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MscVatTypeMaster mscVatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, MscVatTypeMaster.class);

			List<MscVatTypeMaster> list =  mscVatTypeService.getMscVatTypeList();
			if(list != null && list.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMscVatTypeList(list);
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
