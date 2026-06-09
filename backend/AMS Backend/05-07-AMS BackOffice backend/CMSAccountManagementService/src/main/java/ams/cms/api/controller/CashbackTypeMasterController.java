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
import ams.cms.api.service.CashbackTypeMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/cashback")
public class CashbackTypeMasterController {
	
	@Autowired
	private CashbackTypeMasterService cashbackTypeMasterService;
	
	@Autowired
	DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	EncryptProcessResponse EncryptProcessResponse;
	
	private AMSLogger amsLogger = AMSLogger.getInstance(CashbackTypeMasterController.class);
	
	
	@RequestMapping(value = "/NGN/TypeCreation", method = RequestMethod.POST)
	public ResponseEntity<?> createCashbackTypeCreation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createCashbackTypeCreation(@RequestBody CashbackTypeMaster cashbackTypeMaster )
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CashbackTypeMaster cashbackTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, CashbackTypeMaster.class);
			
			processResponse = cashbackTypeMasterService.createCashbackTypeCreation(cashbackTypeMaster);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In CashbackTypeMaster Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/NGN/viewTypeCreation", method = RequestMethod.GET)
	public ResponseEntity<?> viewCashbackTypeCreation()
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			processResponse = cashbackTypeMasterService.viewCashbackTypeCreation();
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In CashbackTypeMaster Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/NGN/updateTypeCreation", method = RequestMethod.POST)
	public ResponseEntity<?> updateTypeCreation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateTypeCreation(@RequestBody CashbackTypeMaster cashbackTypeMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CashbackTypeMaster cashbackTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, CashbackTypeMaster.class);
			
			processResponse = cashbackTypeMasterService.updateTypeCreation(cashbackTypeMaster);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In CashbackTypeMaster Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	//Create API for View CashBack Type  Search Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/cashBackTypeSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getcashBackTypeSearchList(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?> getcashBackTypeSearchList(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
		{
			ProcessWebResponse processWebResponse  = new ProcessWebResponse();
			
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
				
				String keyword = requestBody.get("keyword");
				String fromDate = requestBody.get("fromDate");
				String toDate = requestBody.get("toDate");
				if (keyword == null || keyword.isEmpty())
				{
					return ResponseEntity.badRequest().body(null); 
				}
				processWebResponse  = cashbackTypeMasterService.getCashBackTypeSearchList(keyword,fromDate,toDate,pageno, rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
				return ResponseEntity.ok(encryptProcessResponse);
//				return ResponseEntity.ok(processWebResponse);
			}
			catch(Exception e)
			{
				amsLogger.writeExceptionLog("In CashbackTypeMaster Exception occured::" + ExceptionUtils.getStackTrace(e));
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
	    } 
}
