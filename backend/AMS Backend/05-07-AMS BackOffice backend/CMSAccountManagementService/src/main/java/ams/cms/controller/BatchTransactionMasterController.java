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
import ams.cms.model.BankGLAccountTypeMaster;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.services.BatchTransactionMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/batchTxnMaster")
public class BatchTransactionMasterController
{

	@Autowired
	private BatchTransactionMasterService batchTransactionMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@PostMapping(value = "/addBatchTransaction")
	public ResponseEntity<?> processToGetGlAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addTransactionBatchSummary(@RequestBody BatchTransactionMaster batchTransactionMaster)
	{
		
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BatchTransactionMaster batchTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, BatchTransactionMaster.class);
			
			batchTransactionMasterService.addBatchTransaction(batchTransactionMaster);
			processResponse.setStatus("S0000");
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
	}
	
	@PostMapping(value = "/viewBatchTransaction")
	public ResponseEntity<?> viewBatchProcessorSummary()
	{
		
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			
			
			List<BatchTransactionMaster> allBatchTransactionData = batchTransactionMasterService.getAllBatchTransactionData();
			if(allBatchTransactionData.isEmpty())
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("Data Not Found");
				processResponse.setStatus("Failed");
			}
			else
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Success");
				processResponse.setBatchTransactionMaster(allBatchTransactionData);
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			processResponse.setStatus("E0000");
			processResponse.setMessage("Internal Server Error");
			processResponse.setStatus("Error");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/viewBatchTransaction/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> viewTxnMasterPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> viewTxnMasterPagination(@RequestBody BatchTransactionMaster batchTransactionMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BatchTransactionMaster batchTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, BatchTransactionMaster.class);
			
			processWebResponse= batchTransactionMasterService.getViewBatchTransactionPagination(batchTransactionMaster,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setStatus("E0000");
			processWebResponse.setMessage("Internal Server Error");
			processWebResponse.setStatus("Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	} 
	
	//Create Search API for View Transaction Batch Master 
	@RequestMapping(value = "/transactionBatchSummaryStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionBatchSummaryStatementSerch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getTransactionBatchSummaryStatementSerch(@RequestBody Map<String, String> requestBody,@PathVariable String pageno, @PathVariable String rwcount)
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
			ProcessWebResponse transactionBatchSummaryStatementList = batchTransactionMasterService.getTransactionBatchSummaryStatementSearch(keyword,fromDate,toDate,pageno, rwcount);                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactionBatchSummaryStatementList);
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
