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
import ams.cms.model.AccountTranMaster;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.model.ResponseCodeMaster;
import ams.cms.services.ResponseCodeDescrpMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/responseCodeDescrption")
public class ResponseCodeDescrpController {
	
	@Autowired
	ResponseCodeDescrpMasterService codeDescrpMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addResponseCode", method = RequestMethod.POST)
	public ResponseEntity<?> addResponseCode(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addResponseCode(@RequestBody  ResponseCodeDescrptionMaster responseCodeDescrptionMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ResponseCodeDescrptionMaster responseCodeDescrptionMaster = new ObjectMapper().readValue(decryptPayloadReq, ResponseCodeDescrptionMaster.class);
			
			int isAlreadyExits = codeDescrpMasterService.isAlreadyExists(responseCodeDescrptionMaster);
			if(isAlreadyExits == 0)
			{
				responseCodeDescrptionMaster = codeDescrpMasterService.addResponseCode(responseCodeDescrptionMaster);
				if(responseCodeDescrptionMaster != null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Updated.");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Updated ");
				}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Response Code Already Exists ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processWebResponse);
	}
	
	//Added Changes in Query for ResponseCode View UI 
	@RequestMapping(value = "/viewResponseCodes", method = RequestMethod.POST)
//	public ResponseEntity<?> viewAllCodes(@RequestBody  ResponseCodeDescrptionMaster responseCodeDescrptionMaster)
	public ResponseEntity<?> viewAllCodes(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ResponseCodeDescrptionMaster responseCodeDescrptionMaster = new ObjectMapper().readValue(decryptPayloadReq, ResponseCodeDescrptionMaster.class);
			
			List<ResponseCodeDescrptionMaster> responseCodeList = codeDescrpMasterService.viewAllCodes(responseCodeDescrptionMaster);
				if(responseCodeList != null && responseCodeList.size() > 0)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Updated.");
					processWebResponse.setResponseCodeList(responseCodeList);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Updated ");
				}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processWebResponse);
	}
	
	//Added for check Linked View ResponseCode Data
	@RequestMapping(value = "/viewResponseLinkedCodes", method = RequestMethod.POST)
	public ResponseEntity<?> viewResponseLinkedCodes(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewResponseLinkedCodes(@RequestBody  ResponseCodeDescrptionMaster responseCodeDescrptionMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ResponseCodeDescrptionMaster responseCodeDescrptionMaster = new ObjectMapper().readValue(decryptPayloadReq, ResponseCodeDescrptionMaster.class);
			
			List<ResponseCodeDescrptionMaster> responseCodeList = codeDescrpMasterService.viewAllResponseLinkedCodes(responseCodeDescrptionMaster);
				if(responseCodeList != null && responseCodeList.size() > 0)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Updated.");
					processWebResponse.setResponseCodeList(responseCodeList);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Updated ");
				}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/responseTxnReport", method = RequestMethod.POST)
	public ResponseEntity<?> responseTxnReport(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> responseTxnReport(@RequestBody   AccountTranMaster accountTranMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			List<AccountTranMaster> accountTranMasterDataList = codeDescrpMasterService.viewResponseTxnReport(accountTranMaster);	
			if(accountTranMasterDataList != null && accountTranMasterDataList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrive.");
				processWebResponse.setAccountTranMasterDataList(accountTranMasterDataList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Updated ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		
		//return  ResponseEntity.ok(processWebResponse);
	
	}
	
	@RequestMapping(value = "/viewResponseCodeSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public  ResponseEntity<?> getTxnReportStatement(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Check Insert Parameter"); 
			}
			ProcessWebResponse transactionBatchStatementList = codeDescrpMasterService.viewResponseCodeSearch(keyword ,pageno,rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactionBatchStatementList);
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
	
	
	//Pagination
	@RequestMapping(value = "/responseTxnReport/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthorisAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getAuthorisAccountTXnID(@RequestBody AccountTranMaster accountTranMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			processWebResponse = codeDescrpMasterService.getresponseTxnReportPagination(accountTranMaster,pageno,rwcount);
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
