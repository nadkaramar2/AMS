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
import ams.cms.model.ConvenienceFeeMaster;
import ams.cms.model.ConvenienceVatTypeMaster;
import ams.cms.services.ConvenienceService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/ConvenienceFeeTypeMaster")
public class ConvenienceFeeController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(FeeTypeMasterController.class);

	@Autowired
	private ConvenienceService convenienceService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/addConvenienceFeeData", method = RequestMethod.POST)
	public ResponseEntity<?> saveConvenienceFeeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveConvenienceFeeData(@RequestBody ConvenienceFeeMaster convenienceFeeMaster) 
	{
	  ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ConvenienceFeeMaster convenienceFeeMaster = new ObjectMapper().readValue(decryptPayloadReq, ConvenienceFeeMaster.class);
			
			String glAccountyp = convenienceFeeMaster.getGlAccountType();
			if(glAccountyp != null && glAccountyp.length() > 0)
			{
				 String[] glAccountypArray = glAccountyp.split("-");
				 convenienceFeeMaster.setGlAccountType(glAccountypArray[0]);
				 convenienceFeeMaster.setGlAccountNumber(glAccountypArray[1]);
			} 
			 ConvenienceFeeMaster conFeeMaster =  convenienceService.addConvenienceFeeData(convenienceFeeMaster);
			 if(conFeeMaster != null && conFeeMaster.getConvenienceFeeType() != null)
				{
					
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Added.");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Fetched ");
				}
		} 
		catch (Exception e) {
			System.out.println("Exception in saveConvenienceFeeData::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getConvenienceFeesTypeList" , method=RequestMethod.POST )
	public ResponseEntity<?> getConvenienceFeesTypeList(@RequestBody ConvenienceFeeMaster convenienceFeeMaster )
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<ConvenienceFeeMaster> list =  convenienceService.getConvenienceFeeTypeList();
			if(list != null && list.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setConvenienceFeeTypeList(list);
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
