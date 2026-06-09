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

import ams.cms.api.model.DenominationMaster;
import ams.cms.api.service.DenominationMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping("/denomination_master")
public class DenominationMasterController
{
	@Autowired
	DenominationMasterService denominationMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getTxnDenominationDetails", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnDenominationDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTxnDenominationDetails(@RequestBody DenominationMaster denominationMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DenominationMaster denominationMaster = new ObjectMapper().readValue(decryptPayloadReq, DenominationMaster.class);
			
			List<DenominationMaster> denominationMasterResp = denominationMasterService.getTxnDenominationDetails(denominationMaster);
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(denominationMasterResp);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	
	@RequestMapping(value = "/getTxnDenominationDetailsbyAgent", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnDenominationDetailsbyAgent(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTxnDenominationDetailsbyAgent(@RequestBody DenominationMaster denominationMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DenominationMaster denominationMaster = new ObjectMapper().readValue(decryptPayloadReq, DenominationMaster.class);
			
			List<DenominationMaster> denominationMasterResp = denominationMasterService.getTxnDenominationDetailsbyAgent(denominationMaster);
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(denominationMasterResp);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
	//------------------------------------------------------------//
	
	@RequestMapping(value = "/getTxnDenominationDetail", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnDenominationDetail(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTxnDenominationDetail(@RequestBody DenominationMaster denominationMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DenominationMaster denominationMaster = new ObjectMapper().readValue(decryptPayloadReq, DenominationMaster.class);
			
			List<DenominationMaster> denominationMasterResp = denominationMasterService.getTxnDenominationDetails(denominationMaster);
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0)
			{
			
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setDenominationMasterResp(denominationMasterResp);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	//for Pagination

	@RequestMapping(value = "/getTxnDenominationDetail/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	//public ResponseEntity<?> getTxnDenominationDetails(@RequestBody DenominationMaster denominationMaster,@PathVariable String pageno, @PathVariable String rwcount)
	//public ResponseEntity<?> getTxnDenominationDetails(@RequestBody DenominationMaster denominationMaster,@PathVariable String pageno, @PathVariable String rwcount)
	public ResponseEntity<?> getTxnDenominationDetails(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse(); 
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DenominationMaster denominationMaster = new ObjectMapper().readValue(decryptPayloadReq, DenominationMaster.class);
			
			processWebResponse = denominationMasterService.getTxnDenominationPaginationData(denominationMaster,pageno,rwcount);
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
	
	
	@RequestMapping(value = "/getTxnDenominationDetailsbyAgnt", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnDenominationDetailsbyAgnt(@RequestBody DenominationMaster denominationMaster)
//	public ResponseEntity<?> getTxnDenominationDetailsbyAgnt(@RequestBody DenominationMaster denominationMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<DenominationMaster> denominationMasterResp = denominationMasterService.getTxnDenominationDetailsbyAgent(denominationMaster);
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setDenominationMasterResp(denominationMasterResp);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//Create API for CashDeposit Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/cashDeptSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getSearchCashDepositSerach(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getSearchCashDepositSerach(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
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
			ProcessWebResponse  cashDeptsearchList = denominationMasterService.getCashDeptSearchList(keyword,fromDate,toDate,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cashDeptsearchList);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
}
