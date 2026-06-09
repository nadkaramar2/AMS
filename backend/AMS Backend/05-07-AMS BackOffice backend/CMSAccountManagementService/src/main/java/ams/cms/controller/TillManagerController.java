package ams.cms.controller;

import java.util.ArrayList;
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

import ams.cms.api.model.TillManager;
import ams.cms.api.service.TillManagerService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/tillManager")
public class TillManagerController 
{
	
	private AMSLogger amsLogger = AMSLogger.getInstance(TillManager.class);

	@Autowired
	TillManagerService tillManagerService;
	
	@Autowired
	AccountTypeMasterService accountTypeMasterService;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getTillManagers", method = RequestMethod.GET)
	//public ResponseEntity<?> processToGetGlAccountTypeList(TillManager tillManager)
	public ResponseEntity<?> processToGetGlAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)

	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TillManager tillManager = new ObjectMapper().readValue(decryptPayloadReq, TillManager.class);
			
			List<TillManager> listData = tillManagerService.getTillManagerList(tillManager);
			if (listData!=null && listData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully fetched.");
				processWebResponse.setTillManagerList(listData);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not found ");
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/NGN/addTillManager", method = RequestMethod.POST, produces = {"application/json"})
//	public ResponseEntity<?> addAdditionalAccountTillManagr(TillManager tillManager ) 
	public ResponseEntity<?> addAdditionalAccountTillManagr(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		processResponse.setCode("S0000");
		processResponse.setStatus("Success");
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TillManager tillManager = new ObjectMapper().readValue(decryptPayloadReq, TillManager.class);
			
			
			List<String> requestList = new ArrayList<>();
			requestList.add(tillManager.getTillMangerAccountType().trim());
			
			List<AccountTypeMaster> accountTypeObjectList = new ArrayList<>();
	//		if (accountTypeObjectList != null && accountTypeObjectList.size() > 0)
			{
				AccountTypeMaster accountTypeObject = accountTypeObjectList.get(0);
				
				AccountCreation accountDetails = new AccountCreation();
				accountDetails.setStrAccountNumber(tillManager.getParentAccountNumber());
				
				accountDetails = accountMasterService.getAccountInformation(accountDetails);
				
				if (accountDetails == null ) 
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Parent Account Not Found !");
				}
				
				if ("S0000".equalsIgnoreCase(processResponse.getCode())) 
				{
					ProcessResponse processResp = new ProcessResponse();
					
				//	processResp = accountMasterService.generateCustomerAccounNo(accountTypeObject, processResponse);
					tillManager.setTillMangerAccountNo(processResp.getAccountNumber());
					
					tillManagerService.createTillManagerData(tillManager);
					
					if ("S0000".equalsIgnoreCase(processResponse.getCode()))
					{
						processResponse.setCust_id(tillManager.getCustId());
						processResponse.setMessage("Successfully Till Account Number Generated.");
					}	
				}
			}
		
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok( processResponse);
	}
	
	@RequestMapping(value = "/getTillManagers/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//    public ResponseEntity<?> getTillManagersData(@RequestBody TillManager tillManager,@PathVariable String pageno, @PathVariable String rwcount)
    public ResponseEntity<?> addAdditionalAccountTillManagr(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TillManager tillManager = new ObjectMapper().readValue(decryptPayloadReq, TillManager.class);
			
			processWebResponse= tillManagerService.getTillManagersData(tillManager , pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		
	//	return ResponseEntity.ok(processWebResponse);
	}
	
	//create api for Search Data Filter Based Keyword
		@RequestMapping(value = "/tillManagerSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTillManagerSerch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//		public  ResponseEntity<?> getTillManagerSerch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount)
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
				processWebResponse = tillManagerService.getTillManagerSerch(keyword,fromDate,toDate,pageno,rwcount);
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
			//return ResponseEntity.ok(transactionBatchStatementList);
		}
}

	
