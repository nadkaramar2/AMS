package ams.cms.api.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.api.service.RewardPointTypeMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping("/rewardPoints")
public class RewardPointTypeMasterController {
	
	@Autowired
	private RewardPointTypeMasterService rewardPointTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	private AMSLogger amsLogger = AMSLogger.getInstance(RewardPointTypeMasterController.class);
	
	
	@RequestMapping(value = "/NGN/typeCreation", method = RequestMethod.POST)
	public ResponseEntity<?> createPointsTypeCreation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createPointsTypeCreation(@RequestBody RewardPointTypeMaster rewardPointTypeMaster )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RewardPointTypeMaster rewardPointTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, RewardPointTypeMaster.class);
			
			processResponse = rewardPointTypeMasterService.createPointsTypeCreation(rewardPointTypeMaster);
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error ");
			amsLogger.writeExceptionLog("In RewardPoint Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/NGN/viewTypeCreation", method = RequestMethod.GET)
	public ResponseEntity<?> viewRewardPointTypeCreation( )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			
			processResponse = rewardPointTypeMasterService.viewRewardPointTypeCreation();
		} 
		catch (Exception e) 
		{
			
			amsLogger.writeExceptionLog("In RewardPoint Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/NGN/updateTypeCreation", method = RequestMethod.POST)
	public ResponseEntity<?> updateTypeCreation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateTypeCreation(@RequestBody RewardPointTypeMaster rewardPointTypeMaster )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RewardPointTypeMaster rewardPointTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, RewardPointTypeMaster.class);
			
			processResponse = rewardPointTypeMasterService.updateTypeCreation(rewardPointTypeMaster);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In CashbackTypeMaster Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	
	//API FOR VIEW REWARD POINT SERACH API
	@RequestMapping(value = "/viewRewardPointSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getcashBackTypeSearchList(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> viewRewardPointSearchList(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body(null); 
			}
		    processWebResponse  = rewardPointTypeMasterService.getRewardPointSearchList(keyword,pageno, rwcount);
			return ResponseEntity.ok(processWebResponse);			
		}
		catch(Exception e)
		{
			amsLogger.writeExceptionLog("In CashbackTypeMaster Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

}
