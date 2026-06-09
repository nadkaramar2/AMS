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

import ams.cms.config.TransactionConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.JournalTransfer;
import ams.cms.services.JournalTransferService;
import ams.cms.txn.handler.JournalTransferHandler;
import ams.cms.util.ProcessWebResponse;

//created by ankit
@RestController
@RequestMapping("/journalTransfer")
public class JournalTransferController 
{
	@Autowired
	private JournalTransferService journalTransferService;
	
	@Autowired
	JournalTransferHandler journalTransferHandler;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addJournalTransferEntry(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addJournalTransferEntry(@RequestBody JournalTransfer journalTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);

			journalTransfer = journalTransferService.addJournalTransferEntry(journalTransfer);
			if (journalTransfer!=null && journalTransfer.getStrId() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(String.valueOf(journalTransfer.getStrId()));
			    return ResponseEntity.ok(encryptProcessResponse);
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public ResponseEntity<?> approveJournalTransfer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> approveJournalTransfer(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
			journalTransferHandler.processApproveJournalTransfer(journalTransfer);
			TransactionConfig transactionConfig = journalTransfer.getTransactionConfig();
			journalTransfer.setResponseMessage(transactionConfig.getMessage());
			if (transactionConfig!=null && !"S0000".equalsIgnoreCase(transactionConfig.getCode()) ) 
			{
				journalTransfer.setStrTxnStatus("Rejected");
				journalTransfer.setStrRejectReason(transactionConfig.getMessage());
				journalTransferHandler.processRejectJournalTransfer(journalTransfer);
			}
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/reject", method = RequestMethod.POST)
	public ResponseEntity<?> rejectJournalTransfer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> rejectJournalTransfer(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
			journalTransferHandler.processRejectJournalTransfer(journalTransfer);
			TransactionConfig transactionConfig = journalTransfer.getTransactionConfig();
			journalTransfer.setResponseMessage(transactionConfig.getMessage());
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getAccountauthoriselist", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccounts(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createInstanceAccounts(@RequestBody JournalTransfer journalTransfer)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			List<JournalTransfer> authoriseVeriflyAcct = journalTransferService.getAccountVeriflylist(journalTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(authoriseVeriflyAcct);
		    return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}             
	
	@RequestMapping(value = "/getTxnIdAuthoriselist", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthoriseAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAuthoriseAccountTXnID(@RequestBody JournalTransfer journalTransfer)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			List<JournalTransfer> txnIdJournalAccount = journalTransferService.getTxnIdApprovalInfo(journalTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnIdJournalAccount);
		    return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/updateReasonInfo", method = RequestMethod.POST)
	public ResponseEntity<?> UpdateReasonData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> UpdateReasonData(@RequestBody JournalTransfer journalTransfer)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			int  txnIdJournalAccount = journalTransferService.getUpdateReasonlist(journalTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnIdJournalAccount);
		    return ResponseEntity.ok(encryptProcessResponse);
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
		
	}  
	//---------------------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/addJournalTransferEntry", method = RequestMethod.POST)
	public ResponseEntity<?> addJornalTransferEntry(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addJornalTransferEntry(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			journalTransfer = journalTransferService.addJournalTransferEntry(journalTransfer);
			if (journalTransfer!=null && journalTransfer.getStrId() > 0)
			{
			
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setStrID(String.valueOf(journalTransfer.getStrId()));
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
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/aprove", method = RequestMethod.POST)
	public ResponseEntity<?> aproveJournalTransfer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> aproveJournalTransfer(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			journalTransferHandler.processApproveJournalTransfer(journalTransfer);
			TransactionConfig transactionConfig = journalTransfer.getTransactionConfig();
			journalTransfer.setResponseMessage(transactionConfig.getMessage());
			if (transactionConfig!=null && !"S0000".equalsIgnoreCase(transactionConfig.getCode()) ) 
			{
				journalTransfer.setStrTxnStatus("Rejected");
				journalTransfer.setStrRejectReason(transactionConfig.getMessage());
				journalTransferHandler.processRejectJournalTransfer(journalTransfer);
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Rejected.");
				processWebResponse.setJournalTransfer(journalTransfer);
			}
			else
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Sucess.");
				processWebResponse.setMessage("Data Approved ");
				processWebResponse.setJournalTransfer(journalTransfer);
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
	
	@RequestMapping(value = "/rejectJornalTransfer", method = RequestMethod.POST)
	public ResponseEntity<?> rejectJornalTransfer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> rejectJornalTransfer(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			journalTransferHandler.processRejectJournalTransfer(journalTransfer);
			TransactionConfig transactionConfig = journalTransfer.getTransactionConfig();
			if(transactionConfig != null)
			{
				journalTransfer.setResponseMessage(transactionConfig.getMessage());
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Rejected.");
				processWebResponse.setJournalTransfer(journalTransfer);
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
	
	@RequestMapping(value = "/getAccountauthoriselst", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createInstanceAccount(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			List<JournalTransfer> authoriseVeriflyAcct = journalTransferService.getAccountVeriflylist(journalTransfer);
			if(authoriseVeriflyAcct != null && authoriseVeriflyAcct.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setJournalTransferList(authoriseVeriflyAcct);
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
	

	//for Pagination
	@RequestMapping(value = "/getAccountauthoriselst/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccountPaginationData(@RequestBody JournalTransfer journalTransfer,@PathVariable long pageno, @PathVariable long rwcount)
	{
		
		ResponseEntity<?> authoriseVeriflyAcctPaginationData = journalTransferService.createInstanceAccountPaginationData(journalTransfer,pageno,rwcount);
		
		return authoriseVeriflyAcctPaginationData;
	}
	
	@RequestMapping(value = "/getTxnIdAuthoriselst", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthoriseAccountTxnID(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAuthoriseAccountTxnID(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
		
			List<JournalTransfer> txnIdJournalAccount = journalTransferService.getTxnIdApprovalInfo(journalTransfer);
			if(txnIdJournalAccount != null && txnIdJournalAccount.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setJournalTransferList(txnIdJournalAccount);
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
	
	@RequestMapping(value = "/getTxnIdAuthoriselst/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthoriseAccountTxnIDPaginationData(@RequestBody JournalTransfer journalTransfer,@PathVariable long pageno, @PathVariable long rwcount)
	{
		
		ResponseEntity<?> txnIdJournalAccountPaginationData = journalTransferService.getTxnIdApprovalInfoPaginationData(journalTransfer,pageno,rwcount);
		
		return txnIdJournalAccountPaginationData;
	}
	
	@RequestMapping(value = "/updateReasonInf", method = RequestMethod.POST)
	public ResponseEntity<?> UpdateReasnData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> UpdateReasnData(@RequestBody JournalTransfer journalTransfer)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
			int  txnIdJournalAccount = journalTransferService.getUpdateReasonlist(journalTransfer);
			if(txnIdJournalAccount > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Update.");
			processWebResponse.setStrID(txnIdJournalAccount+"");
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
	
	@RequestMapping(value = "/getJournalTxnReport", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthorisAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAuthorisAccountTXnID(@RequestBody JournalTransfer journalTransfer)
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
	public ResponseEntity<?> getAuthorisAccountTXnID(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getAuthorisAccountTXnID(@RequestBody JournalTransfer journalTransfer,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			JournalTransfer journalTransfer = new ObjectMapper().readValue(decryptPayloadReq, JournalTransfer.class);
			
			processWebResponse = journalTransferService.getTxnJournalReportPagination(journalTransfer,pageno,rwcount);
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
	
	//Create API for Journal Txn Report Search Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/journalTxnSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getJournalTxnStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?> getJournalTxnStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno, @PathVariable String rwcount) 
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
				    return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
				}
				processWebResponse = journalTransferService.getJournalTxnSearchList(keyword,fromDate,toDate,pageno,rwcount);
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
	
	
		//Create API for Authorize Journal Transfer Search Data Filter SEARCH Based Keyword
		@RequestMapping(value = "/authJournalTransferSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//		public ResponseEntity<?> getTxnReportStatement(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
		{
			ProcessWebResponse processWebResponse  = new ProcessWebResponse();
			try
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
				
				String keyword = requestBody.get("keyword");
				if (keyword == null || keyword.isEmpty())
				{
				    return ResponseEntity.badRequest().body(null); 
				}
				processWebResponse = journalTransferService.getauthJournalTranSearchList(keyword,pageno, rwcount);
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
