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
import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.services.ProcessorBatchSummaryService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/processorBatchSummaryMaster")
public class ProcessorBatchSummaryController
{

	@Autowired
	private ProcessorBatchSummaryService processorBatchSummaryService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@PostMapping(value = "/addProcessorBatchSummary")
//	public ResponseEntity<?> addProcessorBatchSummary(@RequestBody ProcessorBatchSummaryMaster batchProcessorSummaryMaster)
	public ResponseEntity<?> addProcessorBatchSummary(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ProcessorBatchSummaryMaster batchProcessorSummaryMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorBatchSummaryMaster.class);
			
			processorBatchSummaryService.addBatchProcessorSummary(batchProcessorSummaryMaster);
			processResponse.setCode("S0000");
			processResponse.setMessage("Data Saved Successfully");
			processResponse.setStatus("Success");
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error");
			processResponse.setStatus("Failure");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	
	@PostMapping(value = "/viewProcessorBatchSummary")
	public ResponseEntity<?> viewBatchProcessorSummary(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewBatchProcessorSummary(@RequestBody ProcessorBatchSummaryMaster processorBatchSummaryMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ProcessorBatchSummaryMaster processorBatchSummaryMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorBatchSummaryMaster.class);
			
			List<ProcessorBatchSummaryMaster> allBatchProcessorSummaryData = processorBatchSummaryService.getAllBatchProcessorSummaryData();
			if(allBatchProcessorSummaryData.isEmpty())
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("Data Not Found");
				
			}
			else
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Success");
				processResponse.setProcessorBatchSummaryMasterList(allBatchProcessorSummaryData);
			}
			return ResponseEntity.ok(processResponse);
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error");
			processResponse.setStatus("Failure");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/viewProcessorBatchSummary/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> viewPrcoessorBatchSummaryPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> viewPrcoessorBatchSummaryPagination(@RequestBody ProcessorBatchSummaryMaster processorBatchSummaryMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ProcessorBatchSummaryMaster processorBatchSummaryMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorBatchSummaryMaster.class);
			
			processWebResponse = processorBatchSummaryService.getViewProcessorBatchSummaryPagination(processorBatchSummaryMaster,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setMessage("Internal Server Error");
			processWebResponse.setStatus("Failure");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processWebResponse);
	} 
	
	//create api for Search Data Filter Based Keyword
		@RequestMapping(value = "/batchProcessorSummaryStatement/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getBatchProcessorSummaryStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?> getBatchProcessorSummaryStatement(@RequestBody Map<String, String> requestBody , @PathVariable String pageno,  @PathVariable String rwcount)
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
					return ResponseEntity.badRequest().body("Please Insert Request Parmaeter!"); 
				}
				processWebResponse = processorBatchSummaryService.getBatchProcessorSummaryStatement(keyword , fromDate , toDate ,pageno , rwcount );
				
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
