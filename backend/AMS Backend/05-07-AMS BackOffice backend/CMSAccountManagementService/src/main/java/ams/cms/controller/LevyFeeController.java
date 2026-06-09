package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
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
import ams.cms.logger.AMSLogger;
import ams.cms.model.LevyfeeTypeMaster;
import ams.cms.services.LevyFeeTypeService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/LevyFeeTypeMaster")
public class LevyFeeController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(FeeTypeMasterController.class);

	@Autowired
	private LevyFeeTypeService levyFeeTypeService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/saveLevyFeeTypeData", method = RequestMethod.POST)
	public ResponseEntity<?> saveLevyFeeTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveLevyFeeTypeData(@RequestBody LevyfeeTypeMaster levyfeeTypeMaster) 
	{
	  ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			LevyfeeTypeMaster levyfeeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, LevyfeeTypeMaster.class);

			String glAccountyp = levyfeeTypeMaster.getGlAccountType();
			if(glAccountyp != null && glAccountyp.length() > 0)
			{
				 String[] glAccountypArray = glAccountyp.split("-");
				 levyfeeTypeMaster.setGlAccountType(glAccountypArray[0]);
				 levyfeeTypeMaster.setGlAccountNumber(glAccountypArray[1]);
			} 
			LevyfeeTypeMaster LevyfeeMaster =  levyFeeTypeService.saveLevyTypeList(levyfeeTypeMaster);
			 if(LevyfeeMaster != null && LevyfeeMaster.getLevyFeeType() != null)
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
	
	@RequestMapping(value = "/getLevyFeeTypeList" , method=RequestMethod.POST )
	public ResponseEntity<?> getLevyFeeTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLevyFeeTypeList(@RequestBody LevyfeeTypeMaster levyfeeTypeMaster )
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			LevyfeeTypeMaster levyfeeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, LevyfeeTypeMaster.class);

			List<LevyfeeTypeMaster> list =  levyFeeTypeService.getLevyTypeList();
			if(list != null && list.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setLevyFeeTypeList(list);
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
