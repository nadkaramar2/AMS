package ams.cms.api.controller;

import java.util.List;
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

import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.api.service.ApiEndPointLogConfigService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreation;
import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping(value = "/apiEndPointConfig")
public class ApiEndPointLogController {
	
	@Autowired
	ApiEndPointLogConfigService apiEndPointLogConfigService;
	
	@Autowired
	DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "saveApiEndPoint" , method = RequestMethod.POST)
//	public ResponseEntity<?> saveApiEndPoints(@RequestBody ApiEndPointLogConfig apiEndPointLogConfig)
	public ResponseEntity<?> saveApiEndPoints(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApiEndPointLogConfig apiEndPointLogConfig = new ObjectMapper().readValue(decryptPayloadReq, ApiEndPointLogConfig.class);
			
			boolean isEndPointExist = apiEndPointLogConfigService.isEndPointExist(apiEndPointLogConfig);
			if(isEndPointExist)
			{
				 processWebResponse.setCode("E0000");
			     processWebResponse.setStatus("Failed");
			     processWebResponse.setMessage("Duplicate Entry: End Point Already Exists");
			}
			else
			{
				 int addTransactionTypelist = apiEndPointLogConfigService.saveApiEndPointLogConfig(apiEndPointLogConfig);
			        if (addTransactionTypelist > 0) 
			        {
			            processWebResponse.setCode("S0000");
			            processWebResponse.setStatus("Success");
			            processWebResponse.setMessage("Successfully Added.");
			        } else 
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
	
	@RequestMapping(value = "/getApiEndPointsData/pagination/{rwcount}/{pageno}", method = RequestMethod.POST)
	public ResponseEntity<?> getApiEndPointsDataPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	//public ResponseEntity<?> getApiEndPointsDataPagination(@RequestBody ApiEndPointLogConfig apiEndPointLogConfig ,@PathVariable String pageno, @PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApiEndPointLogConfig apiEndPointLogConfig = new ObjectMapper().readValue(decryptPayloadReq, ApiEndPointLogConfig.class);
			
			processWebResponse =  apiEndPointLogConfigService.getApiEndPointsData(apiEndPointLogConfig,rwcount,pageno);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
            processWebResponse.setStatus("Failed");
            processWebResponse.setMessage("Internal Server Error");

		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		processWebResponse =  apiEndPointLogConfigService.getApiEndPointsData(processWebResponse,rwcount,pageno);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/updateApiEndPointsData", method = RequestMethod.POST)
	public ResponseEntity<?> getApiEndPointsDataPagination(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateApiEndPointsData(@RequestBody ApiEndPointLogConfig apiEndPointLogConfig) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApiEndPointLogConfig apiEndPointLogConfig = new ObjectMapper().readValue(decryptPayloadReq, ApiEndPointLogConfig.class);
			
			int updateCount = apiEndPointLogConfigService.updateApiEndPointsData(apiEndPointLogConfig);
			
			if(updateCount > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Tran Type Successfully updated.");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Tran Type updation failed");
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
	
	@RequestMapping(value = "/getApiEndPointModules", method = RequestMethod.POST)
	public ResponseEntity<?> getApiEndPointModulesData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getApiEndPointModulesData(@RequestBody ApiEndPointModule apiEndPointModule) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApiEndPointModule apiEndPointModule = new ObjectMapper().readValue(decryptPayloadReq, ApiEndPointModule.class);
			
			List<ApiEndPointModule> apiEndPointModuleList= apiEndPointLogConfigService.getApiEndPointModulesData(apiEndPointModule);
			
			if(apiEndPointModuleList !=null && apiEndPointModuleList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setApiEndPointsModuleList(apiEndPointModuleList);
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
	
	@RequestMapping(value = "/getApiEndPointsDataByID", method = RequestMethod.POST)
	public ResponseEntity<?> getApiEndPointsData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getApiEndPointsData(@RequestBody ApiEndPointLogConfig apiEndPointLogConfig) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApiEndPointLogConfig apiEndPointLogConfig = new ObjectMapper().readValue(decryptPayloadReq, ApiEndPointLogConfig.class);
			
			ApiEndPointLogConfig apiConfig =  apiEndPointLogConfigService.getApiEndPointsDataByID(apiEndPointLogConfig);
			
			if(apiConfig != null && apiConfig.getApiEndpoint() != null && apiConfig.getApiEndpoint().trim().length() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setApiEndPointLogConfig(apiConfig);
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
	
	//Create API for View API End Point Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/viewApiEndPointsDataSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getTxnReportStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Insert Request Parameter"); 
			}
			processWebResponse  = apiEndPointLogConfigService.getApiEndPointsDataSearch(keyword,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);		
	}
}
