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
import ams.cms.model.AccountStatement;
import ams.cms.services.AccountStatementService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account-statement")
public class AccountStatementController
{
	@Autowired
	AccountStatementService accountStatementService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountStatementData(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> addAccountStatementData(@RequestBody AccountStatement accountStatement) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			accountStatement = accountStatementService.addAccountTransactionData(accountStatement);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountStatement);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountStatementList", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatementListData(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountStatementListData(@RequestBody AccountStatement accountStatement) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			List<AccountStatement> accountStatementList = accountStatementService.getAccountStatementBasedonParameter(accountStatement);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountStatementList);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountStatements", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatements(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountStatements(@RequestBody AccountStatement accountStatement) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			List<AccountStatement> accountStatementList = accountStatementService.getAccountStatements(accountStatement);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountStatementList);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getAccountStatementsDateWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatementsDateWise(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountStatementsDateWise(@RequestBody AccountStatement accountStatement) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			List<AccountStatement> accountStatementList = accountStatementService.getAccountStatementByDate(accountStatement);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountStatementList);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//getAccountStatements
	@RequestMapping(value = "/addstatement", method = RequestMethod.POST)
	public ResponseEntity<?> addAccountStatement(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> addAccountStatement(@RequestBody AccountStatement accountStatement) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			accountStatement = accountStatementService.addAccountTransactionData(accountStatement);
			if(accountStatement != null && accountStatement.getStrID() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
			processWebResponse.setAccountStatement(accountStatement);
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
	}
	
	@RequestMapping(value = "/getAccountStatementLst", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatementLstData(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountStatementLstData(@RequestBody AccountStatement accountStatement) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			List<AccountStatement> accountStatementList = accountStatementService.getAccountStatementBasedonParameter(accountStatement);
			if(accountStatementList != null && accountStatementList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountStatementList(accountStatementList);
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
	}
	
	@RequestMapping(value = "/getAccountStatement", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatement(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountStatement(@RequestBody AccountStatement accountStatement) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			List<AccountStatement> accountStatementList = accountStatementService.getAccountStatements(accountStatement);
			if(accountStatementList != null && accountStatementList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountStatementList(accountStatementList);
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
	}
	
	// for pagination
	@RequestMapping(value = "/getAccountStatement/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatementPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno, @PathVariable String rwcount) 
//  public ResponseEntity<?> getAccountStatementPaginationData(@RequestBody AccountStatement accountStatement,@PathVariable String pageno, @PathVariable String rwcount)
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			ProcessWebResponse accountStatementPaginationData = accountStatementService.getAccountStatementPaginationData(accountStatement, pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountStatementPaginationData);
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
	
	
	
	@RequestMapping(value = "/getAccountStatementDateWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatementDateWise(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountStatementDateWise(@RequestBody AccountStatement accountStatement) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			List<AccountStatement> accountStatementList = accountStatementService.getAccountStatementByDate(accountStatement);
			if(accountStatementList != null && accountStatementList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountStatementList(accountStatementList);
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

	}
	
	//Create API for Account Statement Search Data Filter SEARCH Based Keyword
	 @RequestMapping(value = "/acctStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST) 
	 public ResponseEntity<?> getSearchAccountStatement(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno,@PathVariable String rwcount )
//	 public ResponseEntity<?> getSearchAccountStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		 ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
		        String keyword = requestBody.get("keyword");
		        String fromDate = requestBody.get("fromDate");
				String toDate = requestBody.get("toDate");
		        if (keyword == null || keyword.isEmpty())
		        {
		            return ResponseEntity.badRequest().body("Please Insert Request Prameter!"); 
		        }
		        processWebResponse = accountStatementService.getAccountStatementSearchList(keyword,fromDate,toDate,pageno, rwcount);
		        EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
				return ResponseEntity.ok(encryptProcessResponse);
//		        return ResponseEntity.ok(processWebResponse);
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
		
	//  Serch Api for  Reward account Statement Sunil Yadav - [07-05-2024]
	@RequestMapping(value = "/rewardPointAccountStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
    public ResponseEntity<?> serchByRewardAccountStatement(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno,@PathVariable String rwcount ) 
//	public ResponseEntity<?> serchByRewardAccountStatement(@RequestBody Map<String, String> requestBody, @PathVariable String pageno,@PathVariable String rwcount ) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			  if (keyword == null || keyword.isEmpty())
			  {
			       return ResponseEntity.badRequest().body("Please Insert Request Prameter!"); 
			  }
	          processWebResponse  = accountStatementService.serchByRewardAccountStatement(keyword,pageno,rwcount);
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
	
	//  Serch Api for  cashback account Statement Sunil Yadav - [07-05-2024]
     @RequestMapping(value = "/cashbackAccountStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
     public ResponseEntity<?> serchByCashBackAccountStatement(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno,@PathVariable String rwcount )
//     public ResponseEntity<?>  serchByCashBackAccountStatement(@RequestBody Map<String, String> requestBody ,  @PathVariable String pageno,  @PathVariable String rwcount) 
	 {
    	 ProcessWebResponse processWebResponse = new ProcessWebResponse();
    	 try
    	 {
    		 String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
    		 Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
    		  
    		 String keyword = requestBody.get("keyword");
    		 String fromDate = requestBody.get("fromDate");
 			 String toDate = requestBody.get("toDate");
    		  if (keyword == null || keyword.isEmpty())
    		  {
    		       return ResponseEntity.badRequest().body("Please Insert Request Prameter!"); 
    		  }
    		  processWebResponse = accountStatementService.serchByCashBackAccountStatement(keyword,fromDate,toDate,pageno,rwcount);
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
  