package ams.cms.api.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonObject;

import ams.cms.api.service.CommonApiService;
import ams.cms.api.utitlity.Utils;
import ams.cms.config.CommonConstants;
import ams.cms.logger.AMSLogger;
import ams.cms.txn.handler.ExternalServerHandler;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;

@RestController
public class GenerateTokenController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(GenerateTokenController.class);
	
	//Added by Sunny soni for generate token with IV and Phrase Start
	@Autowired
	CommonApiService commonApiService;
	//Added by Sunny soni for generate token with IV and Phrase End
	
	@Autowired
	ExternalServerHandler externalServerHandler;
	
	@Autowired
	private ApiSecretKeyUtility apiSecretKeyUtility;
	
	@RequestMapping(value = "/apiky", method = RequestMethod.POST, produces = {"application/json"})
	public ResponseEntity<?> processApiKeyRequest(@RequestBody Map<String, String> apiKeyRequestParam)
	{
		JsonObject res = new JsonObject();
		JsonObject resObject = new JsonObject();
		try 
		{
			System.out.println("THIS IS BACK OFFICE API SERVICE-------->>>");
			String appName = "AMS";
			String appSuffixName = "AMS";
			
			String genDeviceId = ams.cms.utility.Utils.getNewGeneratedSecretCode(appName, appSuffixName);
			amsLogger.writeInfoLog("Generated DeviceId=["+genDeviceId+"]");
			
			//Added by Sunny Soni for generate token with IV and Phrase Start
			Map<String, String> userhashmap = new HashMap<String, String>();
			String deviceId = apiKeyRequestParam.get("device_Id");
			amsLogger.writeInfoLog("From Request DeviceId=["+genDeviceId+"]");
			try
			{
				String countryName = apiKeyRequestParam.get("countryName");
				//CommonConstants.applicationName = countryName;
				CommonConstants.applicationName = "NIGERIA";
			}
			catch (Exception e) 
			{
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			resObject.addProperty("status", "200");
			deviceId = deviceId.trim();
		//	if (genDeviceId.equalsIgnoreCase(deviceId)) 
			{
				resObject.addProperty("code", "S0000");
				resObject.addProperty("desc", "SUCCESSFUL");
				
				Utils.deviceId = deviceId;
				userhashmap.put("user_name" , deviceId);
				
				//userhashmap.put("user_name", "by-pass-req-api");
				res = commonApiService.getGeneratedJWTTokenWithIVandPhrase(userhashmap);
			}
			/*else 
			{
				resObject.addProperty("code", "E0000");
				resObject.addProperty("desc", "UNSUCCESSFUL");
				res.addProperty("errorMsg", "REQUEST NOT PROPER!");
			}	*/		
			//Added by Sunny Soni for generate token with IV and Phrase End			
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			resObject.addProperty("status", "500");
			resObject.addProperty("code", "E0000");
			resObject.addProperty("desc", "UNABLE_TO_ACCESS_CLAIM");
			e.printStackTrace();
		}
		res.add("response", resObject);
		amsLogger.writeInfoLog("processApiKeyRequest - " + res.toString());
		return ResponseEntity.ok(res.toString());
	}
}
