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
import ams.cms.model.ChargeTypeMaster;
import ams.cms.services.ChargeTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/chargetype")
public class ChargeTypeMasterController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(ChargeTypeMasterController.class);

	
	@Autowired
	private ChargeTypeMasterService chargeTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addchargetype", method = RequestMethod.POST)
//	public ResponseEntity<?> addChargeType(@RequestBody ChargeTypeMaster chargeTypeMaster)
	public ResponseEntity<?> addChargeType(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeTypeMaster chargeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeTypeMaster.class);
			
			boolean isTcsTypeExist = chargeTypeMasterService.isChargeTypeAlready(chargeTypeMaster);
		if(!isTcsTypeExist) {
			
			if (chargeTypeMaster.getGlAccountType() != null && chargeTypeMaster.getGlAccountType().indexOf("-") != -1)
			{
				String glAccType[] = chargeTypeMaster.getGlAccountType().split("-");
				chargeTypeMaster.setGlAccountType(glAccType[0].trim());
				chargeTypeMaster.setGlAccountNumber(glAccType[1].trim());
				
				boolean IsGlAccountTypeExist = chargeTypeMasterService.IsGLAccTypeAlreadyExistOnChargeType(chargeTypeMaster);
				if (!IsGlAccountTypeExist)
				{
					chargeTypeMaster = chargeTypeMasterService.addChargeTypeMaster(chargeTypeMaster);
					
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("success");
					processWebResponse.setMessage("Charge Type Saved Successfully ");
					
				}else {
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("success");
					processWebResponse.setMessage("GL Account Already Link to Another Charge Type");
				}
			}else {
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("GL Account Not Found");
			}
				
			}
	
		else {	
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Charge Type Already Exists ");
		}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}	
	
	@RequestMapping(value = "/getchargetype", method = RequestMethod.POST)
	public ResponseEntity<?> getchargetype(){
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			List<String> chargeTypeList = chargeTypeMasterService.getchargetype();
			if(chargeTypeList.size()>0) {
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Fetch Scussefully");
				processWebResponse.setChargeTypeList(chargeTypeList);
				
			}else {
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("No Charge Type Found ");
			}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

}
