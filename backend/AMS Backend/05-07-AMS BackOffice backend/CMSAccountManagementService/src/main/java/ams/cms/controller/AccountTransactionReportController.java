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
import ams.cms.model.GLAccountStatement;
import ams.cms.model.JournalTransfer;
import ams.cms.model.ResponseCodeMaster;
import ams.cms.model.TransactionTypeModel;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.services.AccountTransactionReportService;
import ams.cms.services.JournalTransferService;
import ams.cms.util.PaginatioResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/txnReport")
public class AccountTransactionReportController 
{
	@Autowired
	AccountTransactionReportService accountTransactionReportService;
	
	@Autowired
	AccountTranMasterService  accountTranMasterService;
		
	@Autowired
	JournalTransferService journalTransferService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getAccountTxnType", method = RequestMethod.POST)
    public ResponseEntity<?> TransactionReport(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> TransactionReport(@RequestBody TransactionTypeModel transactionTypeModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
			List<TransactionTypeModel> txnReportlist = accountTransactionReportService.getTxnAccountTypelist(transactionTypeModel);
			if (txnReportlist!=null && txnReportlist.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnReportlist);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}		
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	} 
	
	@RequestMapping(value = "/getTxnReportStatement", method = RequestMethod.POST)
    public ResponseEntity<?> TxnStatementReport(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> TxnStatementReport(@RequestBody AccountTranMaster accountTranMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			List<AccountTranMaster> txnStatementReportlist = accountTranMasterService.getTxnAccountTypelist(accountTranMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnStatementReportlist);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	} 
	
	@RequestMapping(value = "/getJouranalTxnReport", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthoriseAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAuthoriseAccountTXnID(@RequestBody JournalTransfer journalTransfer)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
			List<JournalTransfer> journalTxnlist = journalTransferService.getTxnJournalReport(journalTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(journalTxnlist);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//------------------------------------------
	@RequestMapping(value = "/getAcountTxnType", method = RequestMethod.POST)
    public ResponseEntity<?> TransctionReport(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> TransctionReport(@RequestBody TransactionTypeModel transactionTypeModel)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
			List<TransactionTypeModel> txnReportlist = accountTransactionReportService.getTxnAccountTypelist(transactionTypeModel);
			if (txnReportlist!=null && txnReportlist.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setTxnReportlist(txnReportlist);
			}	
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) 
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	} 
	
	@RequestMapping(value = "/getTxnReportStatment", method = RequestMethod.POST)
    public ResponseEntity<?> TxnStatmentReport(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> TxnStatmentReport(@RequestBody AccountTranMaster accountTranMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
			
			List<AccountTranMaster> txnStatementReportlist = accountTranMasterService.getTxnAccountTypelist(accountTranMaster);
			if(txnStatementReportlist != null && txnStatementReportlist.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setAccountTranMaster(txnStatementReportlist);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) 
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	} 
	
	//Pagination 
		@RequestMapping(value = "/getTxnReportStatment/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	    public ResponseEntity<?> TxnStatmentReport(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno, @PathVariable String rwcount) 
//  public ResponseEntity<?> TxnStatmentReport(@RequestBody AccountTranMaster accountTranMaster,@PathVariable String pageno, @PathVariable String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
				
				processWebResponse= accountTranMasterService.getTxnAccountTypePaginationlist(accountTranMaster,pageno, rwcount);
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
		
		@RequestMapping(value = "/getTxnResponseStatment/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	    public ResponseEntity<?> getTxnResponseStatment(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount) 
//  public ResponseEntity<?> getTxnResponseStatment(@RequestBody AccountTranMaster accountTranMaster,@PathVariable String pageno, @PathVariable String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountTranMaster accountTranMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountTranMaster.class);
					
				processWebResponse= accountTranMasterService.getTxnResponsePaginationlist(accountTranMaster,pageno, rwcount);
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
	
	@RequestMapping(value = "/getJournalTxnReport", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthorisAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAuthorisAccountTXnID(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
			List<JournalTransfer> journalTxnlist = journalTransferService.getTxnJournalReport(journalTransfer);
			if(journalTxnlist != null && journalTxnlist.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setJournalTxnlist(journalTxnlist);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) 
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	//Pagination
	@RequestMapping(value = "/getJournalTxnReport/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthorisAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount) 
//  public ResponseEntity<?> getAuthorisAccountTXnID(@RequestBody JournalTransfer journalTransfer,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
		processWebResponse= journalTransferService.getTxnJournalReportPagination(journalTransfer,pageno,rwcount);
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//Create API for Transaction Report Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/TxnReportSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount) 
//	public ResponseEntity<?> getTxnReportStatement( @RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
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
				  return ResponseEntity.badRequest().body(null); 
			}
			processWebResponse  = accountTranMasterService.getTxnReportSearchList(keyword,fromDate,toDate,pageno,rwcount);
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