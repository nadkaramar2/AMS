package ams.cms.api.controller;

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

import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.api.model.CurrencyMaster;
import ams.cms.api.service.CurrencyMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/currency-master")
public class CurrencyMasterController 
{
	
	@Autowired
	CurrencyMasterService currencyMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addCurrency", method = RequestMethod.POST)
	public ResponseEntity<?> addCurrency(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addCurrency(@RequestBody CurrencyMaster currencyMaster)
	{
	    ProcessWebResponse processResponse = new ProcessWebResponse();
	    try  
	    {
	    	String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
	    	CurrencyMaster currencyMaster = new ObjectMapper().readValue(decryptPayloadReq, CurrencyMaster.class);
			
	        Boolean alreadyExist = currencyMasterService.alreadyExist(currencyMaster);
	        if (!alreadyExist) 
	        {
	            if (currencyMaster.getGlAccountType() != null && currencyMaster.getGlAccountType().contains("-")) {
	                String[] glAccType = currencyMaster.getGlAccountType().split("-");
	                currencyMaster.setGlAccountType(glAccType[0].trim());
	                currencyMaster.setGlAccountNumber(glAccType[1].trim());
	            }
	                boolean IsGlAccountTypeExist = currencyMasterService.IsGLAccTypeAlreadyExist(currencyMaster);
	                if (!IsGlAccountTypeExist) 
	                {
	            
			            currencyMaster = currencyMasterService.addCurrency(currencyMaster);
			            processResponse.setCode("S0000");
			            processResponse.setStatus("Success");
			            processResponse.setMessage("Successfully Added.");
			           
	                } 
	           else 
	           {
	            processResponse.setCode("E0000");
	            processResponse.setStatus("Failed");
	            processResponse.setMessage("GL Account Already Linked to Another currencycode");
	            }
	           }
	                else 
	                {
	                	processResponse.setCode("E0000");
	     	            processResponse.setStatus("Failed");
	     	           processResponse.setMessage("currencycode Already Exists ");
	                }
	    } 
	    catch (Exception e) 
	    {
	        processResponse.setCode("E0000");
	        processResponse.setStatus("Failed");
	        processResponse.setMessage("Internal Server Error");
	    }
	    EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//	    return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/updateCurrency", method = RequestMethod.POST)
	public ResponseEntity<?> updateCurrency(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateCurrency(@RequestBody CurrencyMaster currencyMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		Boolean baseCountryExists = false;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
	    	CurrencyMaster currencyMaster = new ObjectMapper().readValue(decryptPayloadReq, CurrencyMaster.class);
	    	
			if("Y".equalsIgnoreCase(currencyMaster.getBaseCountry()))
			{
				baseCountryExists = currencyMasterService.isBaseCountryExists(currencyMaster);
			}
			if(!baseCountryExists)
			{
				Boolean isUpdate = currencyMasterService.updateCurrencyMaster(currencyMaster);
				if(isUpdate)
				{
					processResponse.setCode("S0000");
					processResponse.setStatus("Success");
					processResponse.setMessage("Update SuccesFully.");
				}
				else
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Not Updated");
				}
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Already Base Country Exists.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/getCurrencyList", method = RequestMethod.POST)
	public ResponseEntity<?> getCurrencyList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCurrencyList(@RequestBody CurrencyMaster currencyMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
	    	CurrencyMaster currencyMaster = new ObjectMapper().readValue(decryptPayloadReq, CurrencyMaster.class);
	    	
			List<CurrencyMaster> currencyMasterList = currencyMasterService.getCurrencyList();
				if(currencyMasterList != null && currencyMasterList.size() > 0)
				{
					processResponse.setCode("S0000");
					processResponse.setStatus("Success");
					processResponse.setMessage("Data Retrieve SuccesFully.");
					processResponse.setCurrencyMasterList(currencyMasterList);
				}
				else
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Data not found");
				}
		} 
		catch(Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	//Create API for Currency Master Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/getCurrencySearchList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getCurrencySearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getCurrencySearch(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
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
			processWebResponse  = currencyMasterService.getCurrencySearchList(keyword,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processWebResponse);			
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

