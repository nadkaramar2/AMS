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

import ams.cms.api.model.AccountStatementHeader;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.GLAccountStatement;
import ams.cms.services.GLAccountStatementService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/gl-account-statement")
public class GlAccountStatementController {
	
	@Autowired
	GLAccountStatementService glAccountStatementService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addGLAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addGLAccountType(@RequestBody GLAccountStatement glAccountStatement)
	{
		String result = null;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
			
			GLAccountStatement glAccountStatementObj = glAccountStatementService.addGlAccountStatementData(glAccountStatement);			
			if(glAccountStatementObj != null &&	glAccountStatementObj.getStrID() != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountStatementObj);
				return ResponseEntity.ok(encryptProcessResponse);
			}			
		}
		catch (Exception e)
		{
			System.out.println("addGLAccountType::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/getGLAccountStatementList", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAccountStatementListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAccountStatementListData(@RequestBody GLAccountStatement glAccountStatement) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
		
			List<GLAccountStatement> gLAccountStatementList = glAccountStatementService.getGLAccountStatement(glAccountStatement);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(gLAccountStatementList);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountStatementandGlAccountStatementHeader", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountStatementAndGlAccountStatementHeader(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountStatementAndGlAccountStatementHeader(@RequestBody GLAccountStatement glAccountStatement) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
		
			List<AccountStatementHeader> gLAccountStatementList = glAccountStatementService.getGLAccountStatementData(glAccountStatement.getStrAccountNumber());
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(gLAccountStatementList);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//----------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/addGLAccountType", method = RequestMethod.POST)
	public ResponseEntity<?> addGLAcountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addGLAcountType(@RequestBody GLAccountStatement glAccountStatement)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
		
			GLAccountStatement glAccountStatementObj = glAccountStatementService.addGlAccountStatementData(glAccountStatement);			
			if(glAccountStatementObj != null &&	glAccountStatementObj.getStrID() != null)
			{
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setGlAccountStatement(glAccountStatementObj);
			}		
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
		}
		catch (Exception e)
		{
			System.out.println("addGLAccountType::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/getGLAcountStatementList", method = RequestMethod.POST)
	public ResponseEntity<?> getAcountStatementListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAcountStatementListData(@RequestBody GLAccountStatement glAccountStatement) 
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			    String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			    GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
		
				List<GLAccountStatement> gLAccountStatementList = glAccountStatementService.getGLAccountStatement(glAccountStatement);
				if(gLAccountStatementList != null && gLAccountStatementList.size() > 0)
				{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setgLAccountStatementList(gLAccountStatementList);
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
	
	
		//Pagination 
		@RequestMapping(value = "/getGLAcountStatementList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getAcountStatementListData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//		public ResponseEntity<?>  getAcountStatementListData(@RequestBody GLAccountStatement glAccountStatement,@PathVariable String pageno, @PathVariable String rwcount) 
		{
			
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
				    
				//List<GLAccountStatement>  gLAccountStatementPaginationList = glAccountStatementService.getGLAccountStatementPaginationlist(glAccountStatement,pageno,rwcount);
				//return gLAccountStatementPaginationList;
				processWebResponse = glAccountStatementService.getGLAccountStatementPaginationlist(glAccountStatement,pageno, rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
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
	
	@RequestMapping(value = "/getAcountStatementandGlAccountStatementHeader", method = RequestMethod.POST)
	public ResponseEntity<?> getAcountStatementAndGlAccountStatementHeader(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAcountStatementAndGlAccountStatementHeader(@RequestBody GLAccountStatement glAccountStatement) 
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			    String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		        GLAccountStatement glAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, GLAccountStatement.class);
		    
				List<AccountStatementHeader> gLAccountStatementList = glAccountStatementService.getGLAccountStatementData(glAccountStatement.getStrAccountNumber());
				if(gLAccountStatementList != null && gLAccountStatementList.size() > 0)
				{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountStatementHeader(gLAccountStatementList);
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
	
	//Create API for GL Account Statement Search Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/glAcctStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount) 
//		public ResponseEntity<?> getSearchAccountStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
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
		        processWebResponse = glAccountStatementService.getGlAccountStatementSearchList(keyword,fromDate,toDate,pageno, rwcount);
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
