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
import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.services.TransactionBatchIdMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/txnBatchIdMaster")
public class TransactionBatchIdController
{
	
	@Autowired
	private TransactionBatchIdMasterService transactionBatchIdMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@PostMapping(value = "/addTransactionBatchId")
	//public ResponseEntity<?> addTransactionBatchSummary(@RequestBody TransactionBatchIdMaster transactionBatchIdMaster)
	public ResponseEntity<?> addTransactionBatchSummary(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionBatchIdMaster transactionBatchIdMaster = new ObjectMapper().readValue(decryptPayloadReq, TransactionBatchIdMaster.class);

			transactionBatchIdMasterService.addTransactionBatchIdData(transactionBatchIdMaster);
			processResponse.setCode("S0000");
			processResponse.setMessage("Data Saved Successfully");
			processResponse.setStatus("Success");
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
		//return ResponseEntity.ok(processResponse);
	}
	
	@PostMapping(value = "/viewTransactionBatchId")
	public ResponseEntity<?> viewBatchProcessorSummary(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			//AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);

			
			List<TransactionBatchIdMaster> allTransactionBatchIdData = transactionBatchIdMasterService.getAllTransactionBatchIdData();
			if(allTransactionBatchIdData.isEmpty())
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("Data Not Found");
				
			}
			else
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Success");
				processResponse.setTransactionBatchIdMasterList(allTransactionBatchIdData);
			}
			return ResponseEntity.ok(processResponse);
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
		//return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/viewTransactionBatchId/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> viewTxnMasterPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//    public ResponseEntity<?> viewTxnMasterPagination(@RequestBody TransactionBatchIdMaster transactionBatchIdMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionBatchIdMaster transactionBatchIdMaster = new ObjectMapper().readValue(decryptPayloadReq, TransactionBatchIdMaster.class);
			
			processWebResponse = transactionBatchIdMasterService.getViewTransactionBatchIdPagination(transactionBatchIdMaster,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	//create api for Search Data Filter Based Keyword
	@RequestMapping(value = "/transactionBatchStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionBatchMasterStatementSerch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getTransactionBatchMasterStatementSerch(@RequestBody Map<String, String> requestBody , @PathVariable String pageno,  @PathVariable String rwcount)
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
		    processWebResponse = transactionBatchIdMasterService.getTransactionBatchMasterStatementSearch(keyword,fromDate,toDate,pageno,rwcount );
		//    return ResponseEntity.ok(transactionBatchStatementList);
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