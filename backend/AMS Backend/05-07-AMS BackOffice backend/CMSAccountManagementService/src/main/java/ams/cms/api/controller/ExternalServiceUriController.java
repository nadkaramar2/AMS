package ams.cms.api.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.ExternalServiceUrlMaster;
import ams.cms.api.service.ExternalUrlService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping(value = "/externalServiceUri")
public class ExternalServiceUriController {
	
	@Autowired
	ExternalUrlService externalUriService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "saveExtServiceUrl" , method = RequestMethod.POST)
	public ResponseEntity<?> saveExtServiceUrl(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveExtServiceUrl(@RequestBody ExternalServiceUrlMaster externalServiceUriMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ExternalServiceUrlMaster externalServiceUriMaster = new ObjectMapper().readValue(decryptPayloadReq, ExternalServiceUrlMaster.class);
			
			boolean isEndPointExist = externalUriService.isServiceNameExist(externalServiceUriMaster);
			if(isEndPointExist)
			{
				 processWebResponse.setCode("E0000");
			     processWebResponse.setStatus("Failed");
			     processWebResponse.setMessage("Duplicate Entry: Service Name Already Exists");
			}
			else
			{
				int count = externalUriService.saveExternalUriService(externalServiceUriMaster);
			      
				if (count > 0) 
		        {
		            processWebResponse.setCode("S0000");
		            processWebResponse.setStatus("Success");
		            processWebResponse.setMessage("Successfully Added.");
		        } 
				else 
		        {
		            processWebResponse.setCode("E0000");
		            processWebResponse.setStatus("Failed");
		            processWebResponse.setMessage("Data Could Not be Saved");
		        }
			}
			
		}
		catch(Exception ex)
		{
			processWebResponse.setCode("E0000");
            processWebResponse.setStatus("Failed");
            processWebResponse.setMessage("Internal Server Error");
			ex.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		System.out.println(processWebResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getExtServiceUrl/pagination/{rwcount}/{pageno}", method = RequestMethod.POST)
	public ResponseEntity<?> getApiEndPointsDataPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> getApiEndPointsDataPagination(@RequestBody ExternalServiceUrlMaster externalServiceUriMaster ,@PathVariable String pageno, @PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse =  new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ExternalServiceUrlMaster externalServiceUriMaster = new ObjectMapper().readValue(decryptPayloadReq, ExternalServiceUrlMaster.class);
			
			processWebResponse =  externalUriService.getExtServiceUrlData(externalServiceUriMaster,rwcount,pageno);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
			
		}catch(Exception e)
		{
			processWebResponse.setCode("E0000");
            processWebResponse.setStatus("Failed");
            processWebResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/updateExtServiceUrlData", method = RequestMethod.POST)
	public ResponseEntity<?> updateExtServiceUrlData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateExtServiceUrlData(@RequestBody ExternalServiceUrlMaster externalServiceUrlMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ExternalServiceUrlMaster externalServiceUrlMaster = new ObjectMapper().readValue(decryptPayloadReq, ExternalServiceUrlMaster.class);
			
			int updateCount = externalUriService.updateExtServiceUrlData(externalServiceUrlMaster);
			
			if(updateCount > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully updated.");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("updation failed");
			}	
		} 
		catch (Exception e) {
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	} 
	
	@RequestMapping(value = "/getExtSeriveUrlDataByID", method = RequestMethod.POST)
	public ResponseEntity<?> getExtSeriveUrlData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getExtSeriveUrlData(@RequestBody ExternalServiceUrlMaster externalServiceUrlMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ExternalServiceUrlMaster externalServiceUrlMaster = new ObjectMapper().readValue(decryptPayloadReq, ExternalServiceUrlMaster.class);
			
			ExternalServiceUrlMaster externalUrlMaster =  externalUriService.getExtSeriveUrlDataByID(externalServiceUrlMaster);
			
			if(externalUrlMaster != null && externalUrlMaster.getServiceName() != null && externalUrlMaster.getServiceName().trim().length() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setExternalServiceUrlMaster(externalUrlMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("No Data Found!");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);	
//		return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/getExtServiceUrlSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//	public  ResponseEntity<?> getExtServiceUrlSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			String fromDate = requestBody.get("fromDate");
			String toDate = requestBody.get("toDate");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
			}
			
			processWebResponse = externalUriService.getExtServiceUrlSearch(keyword,fromDate,toDate,pageno,rwcount);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(transactionBatchStatementList);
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

