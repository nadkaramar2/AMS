package ams.cms.api.controller;



import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.service.MerchantTransactionMasterService;
import ams.cms.config.AppInfo;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/merchantTxnMaster")
public class MerchantTransactionMasterController
{
	private AMSLogger amsLogger = AMSLogger.getInstance(MerchantTransactionMasterController.class);
	
	@Autowired
	private MerchantTransactionMasterService merchantTransactionMasterService;
	
	@Autowired
	private	EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	private ApiSecretKeyUtility apiSecretKeyUtility;	
	
	@Autowired
	private	AppInfo appInfo;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	/*
	@RequestMapping(value = "/NGN/merchanttxn/create", method = RequestMethod.POST)
	public ResponseEntity<?> saveMerchantTxmMasterData(HttpServletRequest request, @RequestBody PayloadReqRes req)
	{
		ProcessResponse processResponse = new ProcessResponse();		
		try 
		{
			ProcessResponse	processResp = apiSecretKeyUtility.validateRequestAPI(request, req);
			if ("E0000".equalsIgnoreCase(processResp.getCode()))
			{
				return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResp));
			}
			
			String decrypt = appInfo.getDecryptedPayload();
			amsLogger.writeInfoLog("In saveMerchantTxmMasterData request::"+decrypt);
			
			MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decrypt, MerchantTransactionMaster.class);
			
			merchantTransactionMaster.setParticipantId(appInfo.getStrParticipantId());
			
			processResponse = merchantTransactionMasterService.saveMerchantTxnMasterData(merchantTransactionMaster);
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error!");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	*/
	
	
	@RequestMapping(value = "/NGN/viewMerchantTxns", method = RequestMethod.POST)
	public ResponseEntity<?> saveApiEndPoints(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMerchantTxmMasterDataByAccountNumber( @RequestBody MerchantTransactionMaster merchantTransactionMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantTransactionMaster.class);
			
			processResponse = merchantTransactionMasterService.CreateMerchantTransactionCollectedPaginationResponse(merchantTransactionMaster);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/NGN/viewSettledMerchantTxns", method = RequestMethod.POST)
//	public ResponseEntity<?> viewSettledMerchantTransaction( @RequestBody MerchantTransactionMaster merchantTransactionMaster)
	public ResponseEntity<?> viewSettledMerchantTransaction(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{/*
			ProcessResponse	processResp = apiSecretKeyUtility.validateRequestAPI(request, req);
			if ("E0000".equalsIgnoreCase(processResp.getCode()))
			{
				return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResp));
			}
			
			String decrypt = appInfo.getDecryptedPayload();
			amsLogger.writeInfoLog("In getMerchantTxmMasterDataByAccountNumber request::"+decrypt);
			
			MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decrypt, MerchantTransactionMaster.class);*/
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantTransactionMaster.class);
			
			processResponse = merchantTransactionMasterService.CreateMerchantTransactionSettledPaginationResponse(merchantTransactionMaster);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		//return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	/*
	@PostMapping(value = "/NGN/merchanttxn/settleMerchantTxns")
	public ResponseEntity<ProcessResponse> verifyMerchantTransactions(@RequestBody MerchantTransactionMasterDTO merchantTransactionMasterDto)
	{
		List<MerchantTxnPGReqRes> merchantTransactionAccounts = merchantTransactionMasterDto.getMerchantTxnPGReqRes();
		if(merchantTransactionAccounts.isEmpty())
		{
			ProcessResponse processResponse = new ProcessResponse();
			processResponse.setMessage("Request Data Not Found");
			return ResponseEntity.ok(processResponse);
		}
		else 
		{
			ProcessResponse verifyMerchantTransactions = merchantTransactionMasterService.processMerchantTransactionBulkData(merchantTransactionAccounts);
			return ResponseEntity.ok(verifyMerchantTransactions);
		}
		
	}*/
	
	//changes added by ankit for MONTRA 26-02-24 :START
	@RequestMapping(value = "/NGN/merchanttxn/viewTillManagerCollectedTxns", method = RequestMethod.POST)
	public ResponseEntity<?> getMerchantTxnMasterByTillAccountNumber(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMerchantTxnMasterByTillAccountNumber(MerchantTransactionMaster merchantTransactionMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantTransactionMaster.class);
			
			String tillAccountNumber = merchantTransactionMaster.getTillAccountNumber();
			merchantTransactionMaster.setAssociateAccountNumber(tillAccountNumber);
			processResponse = merchantTransactionMasterService.getMerchantTxnMasterByTillAccountNumber(merchantTransactionMaster);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	//changes added by ankit for MONTRA 26-02-24 :END 
	
	@RequestMapping(value = "/viewAllTillManagerTxn", method = RequestMethod.POST)
	public ResponseEntity<?> getMerchantTxnMasterByTillAccountNumberBackOffice(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMerchantTxnMasterByTillAccountNumberBackOffice(@RequestBody MerchantTransactionMaster merchantTransactionMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantTransactionMaster.class);
			
			String tillAccountNumber = merchantTransactionMaster.getTillAccountNumber();
			merchantTransactionMaster.setAssociateAccountNumber(tillAccountNumber);
			processResponse = merchantTransactionMasterService.getAllMerchantTxnMasterByTillAccountNumber(merchantTransactionMaster);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	//changes added by ankit
	
	//create api for Search Data Filter Based Keyword
	@RequestMapping(value = "/tillManagerTxnSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//	public  ResponseEntity<?> getTillManagerTxnSearch(@RequestBody Map<String, String> requestBody , @PathVariable String pageno,  @PathVariable String rwcount)
	public ResponseEntity<?> getTillManagerTxnSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
	{
		ProcessWebResponse tillManagerTransactionList = new ProcessWebResponse();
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
				tillManagerTransactionList = merchantTransactionMasterService.getTillManagerTxnSearch(keyword,fromDate,toDate,pageno,rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(tillManagerTransactionList);
				return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(tillManagerTransactionList);
		}
		catch(Exception e)
		{
			tillManagerTransactionList.setCode("E0000");
			tillManagerTransactionList.setStatus("Failed");
			tillManagerTransactionList.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(tillManagerTransactionList);
		return ResponseEntity.ok(encryptProcessResponse);
	}
		
	
	//create api for Search Data Filter Based Keyword
		@RequestMapping(value = "/viewMerchantTxnsSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//		public  ResponseEntity<?> getTillManagerTxnSearch(@RequestBody Map<String, String> requestBody , @PathVariable String pageno,  @PathVariable String rwcount)
		public ResponseEntity<?> getViewMerchnatTxnSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
		{
			ProcessWebResponse merchantTxnsSearch = new ProcessWebResponse();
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
					merchantTxnsSearch = merchantTransactionMasterService.getMerchantTxnSearch(keyword,fromDate,toDate,pageno,rwcount);
					EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(merchantTxnsSearch);
					return ResponseEntity.ok(encryptProcessResponse);
//					return ResponseEntity.ok(merchantTxnsSearch);
			}
			catch(Exception e)
			{
				merchantTxnsSearch.setCode("E0000");
				merchantTxnsSearch.setStatus("Failed");
				merchantTxnsSearch.setMessage("Internal Server Error ");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(merchantTxnsSearch);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		
		@RequestMapping(value = "/viewMerchantTxns/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getMerchnatTransactionPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno, @PathVariable String rwcount) 
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try
			{		
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantTransactionMaster.class);
						
				ProcessWebResponse merchnatTxnPaginationData = merchantTransactionMasterService.getMerchantTxnPaginationData(merchantTransactionMaster, pageno, rwcount);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(merchnatTxnPaginationData);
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
		
		@RequestMapping(value = "/viewSettledMerchantTxns/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> viewSettledMerchantTransactionPagination(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno, @PathVariable String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try 
			{	
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				MerchantTransactionMaster merchantTransactionMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantTransactionMaster.class);
				
				processWebResponse = merchantTransactionMasterService.merchantTransactionSettledPaginationResponse(merchantTransactionMaster,pageno,rwcount);
				
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
				return ResponseEntity.ok(encryptProcessResponse);
			}
			catch (Exception e) 
			{
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}

		
	
}
