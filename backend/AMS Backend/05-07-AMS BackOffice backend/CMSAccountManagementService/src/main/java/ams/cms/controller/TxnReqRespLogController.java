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

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.services.TxnReqRespLogMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/transactionReqResLog")
public class TxnReqRespLogController 
{
	@Autowired
	TxnReqRespLogMasterService txnReqRespLogMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	//Added By prashant Tayde 01Sep2023
	
	@RequestMapping(value = "/getTxnReqResLogsList", method = RequestMethod.POST)
	//public ResponseEntity<?> getTxnReqResLogsListData(@RequestBody TxnReqRespLogMaster txnReqRespLogMaster) 
	public ResponseEntity<?> getTxnReqResLogsListData(HttpServletRequest request, @RequestBody PayloadRequest req)

	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TxnReqRespLogMaster txnReqRespLogMaster = new ObjectMapper().readValue(decryptPayloadReq, TxnReqRespLogMaster.class);
			
			List<TxnReqRespLogMaster> getTxnReqResLogsList = txnReqRespLogMasterService.getTxnReqResLogs(txnReqRespLogMaster);
			if(getTxnReqResLogsList != null && getTxnReqResLogsList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Sucesss");
				processWebResponse.setMessage("Data Successfully Retreived.");
				processWebResponse.setGetTxnReqResLogsList(getTxnReqResLogsList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data Not Retreived.");
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getTxnReqResLogsListDataPag/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReqResLogsListDataPag(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> getTxnReqResLogsListDataPag(@RequestBody TxnReqRespLogMaster txnReqRespLogMaster,@PathVariable String pageno, @PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TxnReqRespLogMaster txnReqRespLogMaster = new ObjectMapper().readValue(decryptPayloadReq, TxnReqRespLogMaster.class);
			
			processWebResponse = txnReqRespLogMasterService.getTxnReqResLogspagination(txnReqRespLogMaster,pageno,rwcount);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getTxnReqResLogsSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public  ResponseEntity<?> getTxnReqResLogsSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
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
				return ResponseEntity.badRequest().body("Please Check Insert Parameter"); 
			}
			processWebResponse = txnReqRespLogMasterService.getTxnReqResLogsSearch(keyword,fromDate,toDate,pageno,rwcount);
			//return ResponseEntity.ok(transactionBatchStatementList);
			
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
