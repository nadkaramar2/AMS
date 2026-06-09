package ams.cms.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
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
import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.services.ProcessorBatchIdMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/processorBatchIdSummaryMaster")
public class ProcessorBatchIdMasterController
{

	@Autowired
	private ProcessorBatchIdMasterService processorBatchIdMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@PostMapping(value = "/addProcessorBatchId")
	public ResponseEntity<?> addProcessorBatchIdMasterData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addProcessorBatchIdMasterData(@RequestBody ProcessorBatchIdMaster processorBatchIdMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ProcessorBatchIdMaster processorBatchIdMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorBatchIdMaster.class);
			
			processorBatchIdMasterService.addProcessorBatchId(processorBatchIdMaster);		
			processResponse.setMessage("Sucess");
			processResponse.setCode("S0000");
			processResponse.setStatus("Success");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	
	@PostMapping(value = "/viewProcessorBatchId")
	public ResponseEntity<?> viewBatchProcessorSummary(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewBatchProcessorSummary(@RequestBody ProcessorBatchIdMaster processorBatchIdMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			
			List<ProcessorBatchIdMaster> allProcessorBatchIdData = processorBatchIdMasterService.getAllProcessorBatchIdData();
			if(allProcessorBatchIdData.size()>0)
			{
				processResponse.setMessage("Sucess");
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setProcessorBatchIdMasterList(allProcessorBatchIdData);
			}
			else
			{
				processResponse.setMessage("Data Does not Exist");
				processResponse.setCode("E0000");
				processResponse.setStatus("Error");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return ResponseEntity.ok(null);
	}
	
	@RequestMapping(value = "/viewProcessorBatchId/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> viewBatchProcessorSummary(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//    public ResponseEntity<?> viewProcessorBatchIdPagination(@RequestBody ProcessorBatchIdMaster processorBatchIdMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ProcessorBatchIdMaster processorBatchIdMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorBatchIdMaster.class);
			
			processWebResponse = processorBatchIdMasterService.getViewProcessorBatchIdPagination(processorBatchIdMaster,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setMessage("Internal Server Error");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	//create api for Search Data Filter Based Keyword
		@RequestMapping(value = "/processorBatchSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getSearchProcessorBatchStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?>  getSearchProcessorBatchStatement(@RequestBody Map<String, String> requestBody , @PathVariable String pageno,  @PathVariable String rwcount) 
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
	            return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
	        }
	        processWebResponse = processorBatchIdMasterService.getSearchProcessorBatchStatement( keyword,fromDate,toDate,pageno,rwcount);
	        EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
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
