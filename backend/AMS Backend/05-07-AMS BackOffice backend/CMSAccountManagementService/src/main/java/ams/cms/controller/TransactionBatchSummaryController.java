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
import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.services.TransactionBatchSummaryService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/txnBatchSummaryMaster")
public class TransactionBatchSummaryController
{

	@Autowired
	private TransactionBatchSummaryService transactionBatchSummaryService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@PostMapping(value = "/addTransactionBatchSummary")
	//public ResponseEntity<?> addTransactionBatchSummary(@RequestBody TransactionBatchSummaryMaster transactionBatchSummaryMaster)
	public ResponseEntity<?> addTransactionBatchSummary(HttpServletRequest request, @RequestBody PayloadRequest req)

	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionBatchSummaryMaster transactionBatchSummaryMaster = new ObjectMapper().readValue(decryptPayloadReq, TransactionBatchSummaryMaster.class);
			
			transactionBatchSummaryService.addTransactionBatchSummary(transactionBatchSummaryMaster);
			processResponse.setCode("S0000");
			processResponse.setMessage("Data Saved Successfully");
			processResponse.setStatus("Success");
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error");
			processResponse.setStatus("Error");
			e.printStackTrace();
		}
		//return ResponseEntity.ok(processResponse);

        EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@PostMapping(value = "/viewTransactionBatchSummary")
	public ResponseEntity<?> viewBatchProcessorSummary()
	{
		
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			List<TransactionBatchSummaryMaster> allTransactionBatchSummaryData = transactionBatchSummaryService.getAllTransactionBatchSummaryData();
			if(allTransactionBatchSummaryData.isEmpty())
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("Data Not Found");
				processResponse.setStatus("Failed");
			}
			else
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Success");
				processResponse.setTransactionBatchSummaryMaster(allTransactionBatchSummaryData);
			}
			return ResponseEntity.ok(processResponse);
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error");
			processResponse.setStatus("Error");
			e.printStackTrace();
		}

        EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	

	@RequestMapping(value = "/viewTransactionBatchSummary/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> viewBatchTxnPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> viewBatchTxnPagination(@RequestBody TransactionBatchSummaryMaster transactionBatchSummaryMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionBatchSummaryMaster transactionBatchSummaryMaster = new ObjectMapper().readValue(decryptPayloadReq, TransactionBatchSummaryMaster.class);	
			processWebResponse= transactionBatchSummaryService.getViewBatchTxnBatchSummaryPagination(transactionBatchSummaryMaster,pageno, rwcount);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setMessage("Internal Server Error");
			processWebResponse.setStatus("Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	} 
	
	//Create API for View Batch Transaction Master Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/batchTxnMasterSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getTxnReportStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
			}
			processWebResponse  = transactionBatchSummaryService.getbatchTxnMasterSearchList(keyword,pageno, rwcount);
			//return ResponseEntity.ok(processWebResponse);	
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
