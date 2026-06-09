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

import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.api.service.PreSubAccountMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/preSubAccountMaster")
public class PreSubAccountMasterController
{
	@Autowired
	PreSubAccountMasterService preSubAccountMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/updateIsAccountNoCreatedField", method = RequestMethod.POST)
	public ResponseEntity<?> updateIsAccountNoCreatedField(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateIsAccountNoCreatedField(@RequestBody PreSubAccountMaster preSubAccountMaster)
	{
		int resultCount = 0;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreSubAccountMaster preSubAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreSubAccountMaster.class);
			
			resultCount = preSubAccountMasterService.updateIsAccountNoCreatedField(preSubAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(resultCount);
		}
		catch (Exception e) 
		{
			//processWebResponse.setCode("E0000");
			//processWebResponse.setStatus("Failed");
			//processWebResponse.setMessage("Internal Server Error ");
	  	}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(resultCount);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(resultCount);
	}
	
	@RequestMapping(value = "/getPendingRegCustWithLinkAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getPendingRegCustWithLinkAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPendingRegCustWithLinkAccount(@RequestBody PreSubAccountMaster preSubAccountMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreSubAccountMaster preSubAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreSubAccountMaster.class);
			
			List<PreSubAccountMaster> accountInfoList = preSubAccountMasterService.getPendingRegCustWithLinkAccount(preSubAccountMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountInfoList);
	  		return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(accountInfoList);
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	//----------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/updateIsAcountNoCreatedField", method = RequestMethod.POST)
	public ResponseEntity<?> updateIsAcountNoCreatedField(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateIsAcountNoCreatedField(@RequestBody PreSubAccountMaster preSubAccountMaster)
	{
		int resultCount = 0;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreSubAccountMaster preSubAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreSubAccountMaster.class);
			
			resultCount = preSubAccountMasterService.updateIsAccountNoCreatedField(preSubAccountMaster);
			if(resultCount > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Updated.");
				processWebResponse.setResult(String.valueOf(resultCount));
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
	
	@RequestMapping(value = "/getPendngRegCustWithLinkAccount", method = RequestMethod.POST)
	public ResponseEntity<?> getPendngRegCustWithLinkAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPendngRegCustWithLinkAccount(@RequestBody PreSubAccountMaster preSubAccountMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreSubAccountMaster preSubAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreSubAccountMaster.class);
			
			List<PreSubAccountMaster> accountInfoList = preSubAccountMasterService.getPendingRegCustWithLinkAccount(preSubAccountMaster);
			if(accountInfoList != null && accountInfoList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setPreSubAccountMaster(accountInfoList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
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
	
	//Pagination 
	@RequestMapping(value = "/getPendngRegCustWithLinkAccount/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getPendngRegCustWithLinkAccount(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> getPendngRegCustWithLinkAccount(@RequestBody PreSubAccountMaster preSubAccountMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse(); 
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreSubAccountMaster preSubAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreSubAccountMaster.class);
			processWebResponse = preSubAccountMasterService.getPendingRegCustWithLinkAccountPagination(preSubAccountMaster,pageno,rwcount);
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	//Create API for Register linked Search  Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/registerCustLinkdedSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?> getregisterCustLinkdedSearch(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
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
				ProcessWebResponse registerLinkedList  = preSubAccountMasterService.getRegisterLinkedSearchList(keyword,fromDate,toDate,pageno, rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(registerLinkedList);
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
			//return ResponseEntity.ok(registerLinkedList);			
		}	
}
