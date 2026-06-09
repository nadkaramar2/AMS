package ams.cms.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonObject;

import ams.cms.api.controller.GenerateTokenController;
import ams.cms.api.service.CommonApiService;
import ams.cms.api.utitlity.Utils;
import ams.cms.config.CommonConstants;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.logger.AMSLogger;

@RestController
@RequestMapping("/tokenGenerate")
public class TokenGeneratorController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(GenerateTokenController.class);
	
	@Autowired
	CommonApiService commonApiService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/apikey", method = RequestMethod.POST, produces = { "application/json" })
	public ResponseEntity<?> processApiKyRequest(@RequestBody Map<String, String> apiKeyRequestParam)
	{
		JsonObject res = new JsonObject();
		JsonObject resObject = new JsonObject();

		try {
				String appName = "Proteus";
				String appSuffixName = "AMS";
				
				String genDeviceId = ams.cms.utility.Utils.getNewGeneratedSecretCode(appName, appSuffixName);
			
				Map<String, String> userhashmap = new HashMap<String, String>();
				String deviceId = apiKeyRequestParam.get("device_Id");
				
				try
				{
					String countryName = apiKeyRequestParam.get("countryName");
					CommonConstants.applicationName = countryName;
				}
				catch (Exception e) 
				{
					amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
				}
				
				deviceId = deviceId.trim();
				if (genDeviceId.equalsIgnoreCase(deviceId)) 
				{
					resObject.addProperty("code", "S0000");
					resObject.addProperty("desc", "SUCCESSFUL");
					
					Utils.deviceId = deviceId;
					userhashmap.put("user_name" , deviceId);
					
					//userhashmap.put("user_name", "by-pass-req-api");
					res = commonApiService.getGeneratedJWTTokenWithIVandPhrase(userhashmap);
				}
				else 
				{
					resObject.addProperty("code", "E0000");
					resObject.addProperty("desc", "UNSUCCESSFUL");
					res.addProperty("errorMsg", "REQUEST NOT PROPER!");
				}			
		} 
		catch (Exception e) {
			e.printStackTrace();
			resObject.addProperty("status", "500");
			resObject.addProperty("code", "E0000");
			resObject.addProperty("desc", "UNABLE_TO_ACCESS_CLAIM");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		res.add("response", resObject);
		amsLogger.writeInfoLog("processApiKeyRequest - " + res.toString());
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(res.toString());
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(res.toString());
	}
}
