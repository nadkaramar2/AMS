package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.handler.BulkTransferHandler;
import ams.cms.api.model.BulkTransfer;
import ams.cms.api.model.BulkTransferDto;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/bulkTransfer")
public class BulkTransferController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(BulkTransferController.class);
	
	@Autowired
	private BulkTransferHandler bulkTransferHandelr;
	
	@Autowired
	private EncryptDecryptConfig encryptDecryptData;	
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	//oneToMany API request       
	@RequestMapping(value = "/oneToMany", method = RequestMethod.POST)    
	public ResponseEntity<?> addBulkTransferOneAccountToManyAccounts(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addBulkTransferOneAccountToManyAccounts(@RequestBody BulkTransferDto bulkTransferDto)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransferDto bulkTransferDto = new ObjectMapper().readValue(decryptPayloadReq, BulkTransferDto.class);
			
			processResponse = bulkTransferHandelr.bulkTransferOneToMany(bulkTransferDto);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

	//manyToOne API request
	@RequestMapping(value = "/manyToOne", method = RequestMethod.POST)
	public ResponseEntity<?> addBulkTransferManyAccountsToOneAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addBulkTransferManyAccountsToOneAccount(@RequestBody BulkTransferDto bulkTransferDto)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{		
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransferDto bulkTransferDto = new ObjectMapper().readValue(decryptPayloadReq, BulkTransferDto.class);
			
			processResponse = bulkTransferHandelr.bulkTransferManyToOne(bulkTransferDto);
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		//return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//verify request from Back-Office
	@RequestMapping(value = "/verify", method = RequestMethod.POST)
	public ResponseEntity<?> verifyBulkTrasnferEntries(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> verifyBulkTrasnferEntries(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			ProcessWebResponse verifyBulkTransferEntries = bulkTransferHandelr.verifyBulkTransferEntries(bulkTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(verifyBulkTransferEntries);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//approve request from Back-Office
	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public ResponseEntity<?> approveBulkTransfer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> approveBulkTransfer(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			ProcessWebResponse approveBulkTransfer = bulkTransferHandelr.approveBulkTransfers(bulkTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(approveBulkTransfer);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//reject request from Back-Office
	@RequestMapping(value = "/reject", method = RequestMethod.POST)
	public ResponseEntity<?> rejectedBulkTransfer(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> rejectedBulkTransfer(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			ProcessWebResponse rejectBulkTransfer = bulkTransferHandelr.rejectBulkTransfersWithReason(bulkTransfer);		
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(rejectBulkTransfer);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/saveBulkTransferExcelData", method = RequestMethod.POST)
	public ResponseEntity<?> saveBulkTransferExcelData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveBulkTransferExcelData(@RequestBody BulkTransferDto bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransferDto bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransferDto.class);
			
			ProcessWebResponse uploadBulkTransferResp = bulkTransferHandelr.saveBulkTransferExcelData(bulkTransfer);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(uploadBulkTransferResp);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
		
	//For Bulk Transfer Verifly PreTransaction Amount 
	@RequestMapping(value = "/getBulkTransferTransactions", method = RequestMethod.POST)
	public ResponseEntity<?> getPreTransactionIdByTransferAmount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getPreTransactionIdByTransferAmount(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			List<BulkTransfer> findTxnIdAmt = bulkTransferHandelr.getPreTransactionIdByTxnAmount(bulkTransfer);
			if(findTxnIdAmt.size()>0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(findTxnIdAmt);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
			else 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("Bulk Transfer Not Found");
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
	
	
	//for Pagination
			@RequestMapping(value = "/getBulkTransferTransactions/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
			public ResponseEntity<?> getPreTransactionIdByTransferAmount(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//			public ResponseEntity<?> getPreTransactionIdByTransferAmountPaginationData(@RequestBody BulkTransfer bulkTransfer,@PathVariable long pageno, @PathVariable long rwcount)
			{
				ProcessWebResponse processResponse = new ProcessWebResponse();
				try
				{
					String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
					BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
					
					processResponse = bulkTransferHandelr.getPreTransactionIdByTxnAmountpaginationData(bulkTransfer,pageno,rwcount);
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
				  	return ResponseEntity.ok(encryptProcessResponse);
				}
				catch(Exception e)
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Internal Server Error");
				}
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
		
	//For Bulk Transfer Authorize Transfer Amount 
	@RequestMapping(value = "/authorizeBulklist", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthroizeByTransferAmount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAuthroizeByTransferAmount(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			List<BulkTransfer> authorizeBlukTransferlist = bulkTransferHandelr.getAuthorizeBlukTransferList(bulkTransfer);
			if(authorizeBlukTransferlist.size()>0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(authorizeBlukTransferlist);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
			else 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("Bulk Transfer Not Found");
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
	
	//for Pagination
	@RequestMapping(value = "/authorizeBulklist/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthroizeByTransferAmountPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getAuthroizeByTransferAmountPaginationData(@RequestBody BulkTransfer bulkTransfer,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			processResponse = bulkTransferHandelr.getAuthroizeByTransferAmountPaginationData(bulkTransfer,pageno,rwcount);	
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processResponse);
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/findAllByPreTransactionId", method = RequestMethod.POST)
	public ResponseEntity<?> getBulkTransferDetailsByPreTransactionId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getBulkTransferDetailsByPreTransactionId(@RequestBody BulkTransferDto bulkTransferDto)
	{
		
		try
		{
			
		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		BulkTransferDto bulkTransferDto = new ObjectMapper().readValue(decryptPayloadReq, BulkTransferDto.class);
		
		List<BulkTransfer> findAll = bulkTransferHandelr.findAllByPreTransactionId(bulkTransferDto);
		if(findAll.size()>0) 
		{
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(findAll);
		  	return new ResponseEntity<>(findAll,HttpStatus.OK);
			//return new ResponseEntity<>(findAll,HttpStatus.OK);
		}
		else 
		{
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("Bulk Trasnfer Not Found");
			return new ResponseEntity<>(encryptProcessResponse,HttpStatus.OK);
		}
		}
		catch(Exception e)
		{
			ProcessResponse processResponse = new ProcessResponse();
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("Bulk Trasnfer Not Found");
		return new ResponseEntity<>(encryptProcessResponse,HttpStatus.OK);
	}
	
	//get bulk Trasnfer details in front end api 
	@RequestMapping(value = "/findAll", method = RequestMethod.POST)
	public ResponseEntity<?> getBulkTransferDetailsByTransactionId()
	{
		List<BulkTransfer> findAll = bulkTransferHandelr.findAll();
		if(findAll.size()>0)
		{
			return new ResponseEntity<>(findAll,HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity<>("Bulk Trasnfer Not Found",HttpStatus.OK);
		}
	}
	
	//For Bulk Transfer Authorize Transfer Amount 
	@RequestMapping(value = "/authorizePreTxnBulklist", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthroizePreTxnId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAuthroizePreTxnId(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			List<BulkTransfer> authorizePreTxnIdBluklist = bulkTransferHandelr.getAuthorizePreTxnIdBulklist(bulkTransfer);
			if(authorizePreTxnIdBluklist.size()>0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(authorizePreTxnIdBluklist);
				return new ResponseEntity<>(encryptProcessResponse,HttpStatus.OK);
//				return ResponseEntity.ok(authorizePreTxnIdBluklist);
			}
			else 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("Bulk Transfer list Not Found");
				return new ResponseEntity<>(encryptProcessResponse,HttpStatus.OK);
//				return ResponseEntity.ok("Bulk Transfer list Not Found");						
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("{}");
		return new ResponseEntity<>(encryptProcessResponse,HttpStatus.OK);
		//return null;
	}
	
	
	
	//for pagination
	@RequestMapping(value = "/authorizePreTxnBulklist/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAuthroizePreTxnIdPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getAuthroizePreTxnIdPaginationData(@RequestBody BulkTransfer bulkTransfer,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			processResponse = bulkTransferHandelr.getAuthorizePreTxnIdBulklistPaginationData(bulkTransfer,pageno,rwcount);
			return ResponseEntity.ok(processResponse);
		}
		catch(Exception e)
		{
			
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("Bulk Trasnfer Not Found");
		return ResponseEntity.ok(encryptProcessResponse);
	}
		
	
	//For Bulk Transfer Authorize Transfer Amount 
	@RequestMapping(value = "/preTxnBulklistForVerify", method = RequestMethod.POST)
	public ResponseEntity<?> getPreTxnBulklistForVerify(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getPreTxnBulklistForVerify(@RequestBody BulkTransfer bulkTransfer)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BulkTransfer bulkTransfer = new ObjectMapper().readValue(decryptPayloadReq, BulkTransfer.class);
			
			amsLogger.writeInfoLog(">>inside getPreTxnBulklistForVerify bulkTransfer::["+bulkTransfer+"]");
			List<BulkTransfer> authorizePreTxnIdBluklist = bulkTransferHandelr.getPreTxnIdBulklistForVerify(bulkTransfer);
			if(authorizePreTxnIdBluklist.size()>0) 
			{
				
				return ResponseEntity.ok(authorizePreTxnIdBluklist);
			}
			else 
			{
				return ResponseEntity.ok("Bulk Transfer list Not Found");						
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	
	//For Pagination
			@RequestMapping(value = "/preTxnBulklistForVerify/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
			public ResponseEntity<?> getPreTxnBulklistForVerifyPaginationData(@RequestBody BulkTransfer bulkTransfer,@PathVariable long pageno, @PathVariable long rwcount)
			{
				
				ProcessWebResponse processResponse = bulkTransferHandelr.getPreTxnIdBulklistForVerifyPaginationData(bulkTransfer,pageno,rwcount);
			      
				 return ResponseEntity.ok(processResponse);
				}


	@SuppressWarnings("resource")
	@RequestMapping(value = "/uploadExcel", method = RequestMethod.POST)
	//public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file)
	public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file,
			@RequestParam String strBulkMode)	
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
	        
			if(strBulkMode.equals("GTM")) {
				// excel processing for GL To Many
				Workbook workbook = new XSSFWorkbook(file.getInputStream());
				processResponse = bulkTransferHandelr.getBulkTransferExcelReqResForGTM(workbook);
			}
			else if(strBulkMode.equals("MTG"))
			{
				// excel processing for Many To GL
				Workbook workbook = new XSSFWorkbook(file.getInputStream());
				processResponse = bulkTransferHandelr.getBulkTransferExcelReqResForMTG(workbook);
			}
			else if(strBulkMode.equals("OTM"))
			{
				// Create a Workbook object to read the Excel file
				Workbook workbook = new XSSFWorkbook(file.getInputStream());
				processResponse = bulkTransferHandelr.getBulkTransferExcelReqRes(workbook);
				// Create a list to store the TransfersModel objects
			}
			else if(strBulkMode.equals("MTO"))
			{
				// Create a Workbook object to read the Excel file
				Workbook workbook = new XSSFWorkbook(file.getInputStream());
				processResponse = bulkTransferHandelr.getBulkTransferExcelReqRes(workbook);
				// Create a list to store the TransfersModel objects
			}
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("Please Select Bulk Mode");
			}
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.status(HttpStatus.OK).body(processResponse);
	}
	
	@RequestMapping(value = "/getAccountLimitInfoToCompareTransferAmount", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountLimitInfoToCompareTransferAmount(@RequestBody BulkTransferDto bulkTransfer)
	{ 
		try 
		{
			ResponseEntity<?> accountLimitInfo = bulkTransferHandelr.getAccountLimitInfo(bulkTransfer);
			return accountLimitInfo;	
		} 
		catch (Exception e) {
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;		
	}
	
	//not applied
	@RequestMapping(value = "/getCumlativeBalanceCompareTransAmt", method = RequestMethod.POST)
	public ResponseEntity<?> getCumlativeBalanceCompareTransAmt(@RequestBody BulkTransferDto bulkTransfer)
	{
		try 
		{
			ResponseEntity<?> accountCumulativeLimitInfo = bulkTransferHandelr.getCumlativeBalanceCompareTransAmt(bulkTransfer);
			return accountCumulativeLimitInfo;		
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
		//added by ankit 
		@RequestMapping(value = "/glAccToMany", method = RequestMethod.POST)    
		public ResponseEntity<?> addBulkTransferGLToAccounts(HttpServletRequest request, @RequestBody PayloadRequest req)
//		public ResponseEntity<?> addBulkTransferGLToAccounts(@RequestBody BulkTransferDto bulkTransferDto)
		{
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				BulkTransferDto bulkTransferDto = new ObjectMapper().readValue(decryptPayloadReq, BulkTransferDto.class);
				
				ProcessWebResponse bulkTransferOneToMany = bulkTransferHandelr.bulkTransferGLToAccounts(bulkTransferDto);
				
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(bulkTransferOneToMany);
				return ResponseEntity.ok(encryptProcessResponse);
//				return ResponseEntity.ok(bulkTransferOneToMany);
			} catch (Exception e) {
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Internal Server Error");
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processResponse);
		}
		
		@RequestMapping(value = "/manyToGLAccount", method = RequestMethod.POST)    
		public ResponseEntity<?> addBulkTransferAccountsToGL(HttpServletRequest request, @RequestBody PayloadRequest req)
//		public ResponseEntity<?> addBulkTransferAccountsToGL(@RequestBody BulkTransferDto bulkTransferDto)
		{
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				BulkTransferDto bulkTransferDto = new ObjectMapper().readValue(decryptPayloadReq, BulkTransferDto.class);
				
				ProcessWebResponse bulkTransferOneToMany = bulkTransferHandelr.bulkTransferAccountsToGL(bulkTransferDto);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(bulkTransferOneToMany);
				return ResponseEntity.ok(encryptProcessResponse);
//				return ResponseEntity.ok(bulkTransferOneToMany);
			} 
			catch (Exception e) 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Internal Server Error");
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processResponse);
		}
		//added by ankit
}
