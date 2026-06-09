package ams.cms.controller;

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

import ams.cms.api.response.TallySinglePageResponse;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.APIDataRecord;
import ams.cms.services.TransactionTallyService;
import ams.cms.txn.service.TallySinglePageViewService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/txnTallyRecord")
public class TransactionTallyApiController 
{
	@Autowired
	TransactionTallyService transactionTallyService;

    @Autowired
    private TallySinglePageViewService tallySinglePageViewService;
    
    @Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
    
	@RequestMapping(value ="/getTransactionTally" , method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionApiTallyList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTransactionApiTallyList(@RequestBody APIDataRecord apiDataRecord)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			APIDataRecord apiDataRecord = new ObjectMapper().readValue(decryptPayloadReq, APIDataRecord.class);
			
		  List<APIDataRecord> apiRecordList = transactionTallyService.getApiDataRecordList(apiDataRecord);
		  if(apiRecordList != null && apiRecordList.size() >0)
		  {
			  processWebResponse.setCode("S0000");
			  processWebResponse.setStatus("Sucess");
			  processWebResponse.setMessage("Sucessfully Added.");
			  processWebResponse.setApiRecordList(apiRecordList);
		  }
		  else
		  {
			  processWebResponse.setCode("E0000");
			  processWebResponse.setStatus("Failed");
			  processWebResponse.setMessage("Data Not Fetched");
			  
		  }		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

        EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	//for pagination for apiRecordList Display
	@RequestMapping(value = "/getViewApiRecordList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionApiTallyList(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	//public ResponseEntity<?> getAccountStatementPaginationData(@RequestBody APIDataRecord apiDataRecord,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse apiRecordPaginationData = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			APIDataRecord apiDataRecord = new ObjectMapper().readValue(decryptPayloadReq, APIDataRecord.class);
			
			apiRecordPaginationData = transactionTallyService.getApiRecordPaginationData(apiDataRecord, pageno, rwcount);
			//return ResponseEntity.ok(apiRecordPaginationData);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(apiRecordPaginationData);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}catch(Exception e)
		{
			apiRecordPaginationData.setCode("E0000");
			apiRecordPaginationData.setStatus("Failed");
			apiRecordPaginationData.setMessage("Data Not Fetched");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(apiRecordPaginationData);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//for Single view api Based On TranId
	@RequestMapping(value="/viewApiRecordByTxnId", method = RequestMethod.POST)
	public ResponseEntity<?> viewApiRecordByTxnId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewApiRecordByTxnId(@RequestBody APIDataRecord apiDataRecordIns)
	{
		TallySinglePageResponse processWebResponse = new TallySinglePageResponse(); 
		try
		{
	      String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
	      APIDataRecord apiDataRecordIns = new ObjectMapper().readValue(decryptPayloadReq, APIDataRecord.class);
		
		  processWebResponse = tallySinglePageViewService.getSinglePageView(apiDataRecordIns);
		  //  return ResponseEntity.ok(processWebResponse);
		  EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Data Not Fetched");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//Create API for Transaction Tally Search Report Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/txnTallySearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnTallySearch(HttpServletRequest request, @RequestBody PayloadRequest req , @PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getTxnTallySearch(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		    Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
		    System.err.println("Tally Search Called");
			String keyword = requestBody.get("keyword");
			String fromDate = requestBody.get("fromDate");
			String toDate = requestBody.get("toDate");
		    if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Check Insert Parameter"); 
			}
			processWebResponse = transactionTallyService.getTxnTallySearchList(keyword,fromDate,toDate,pageno, rwcount);
			//return ResponseEntity.ok(processWebResponse);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Data Not Fetched");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
}
