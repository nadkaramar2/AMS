
package ams.cms.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.config.CommonConstants;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.config.TransactionHandler;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.handler.AccountLoadMasterHandler;
import ams.cms.handler.LoadMasterHandler;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.FundTransferIn;
import ams.cms.model.LoadBalanceModel;
import ams.cms.model.TxnData;
import ams.cms.model.TxnReqRes;
import ams.cms.services.AccountMasterService;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/transactionHandler") 
public class TransactionHandlerController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(TransactionHandlerController.class);

	@Autowired 
	TransactionHandler transactionHandler;
	
	@Autowired
	AccountLoadMasterHandler accountLoadMasterHandler;
	
	@Autowired
	LoadMasterHandler loadMasterHandler;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	ApiSecretKeyUtility apiSecretKeyUtility;
	
	@Autowired
	private EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/processTxn", method = RequestMethod.POST) 
	//public ResponseEntity<?> processTransactionData(HttpServletRequest request,@RequestBody TxnReqRes txnReqRes) 
	public ResponseEntity<?> processTransactionData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TxnReqRes txnReqRes = new ObjectMapper().readValue(decryptPayloadReq, TxnReqRes.class);
			
			TxnReqRes txnReqResponse = transactionHandler.processTransaction(txnReqRes);	
			//return ResponseEntity.ok(txnReqResponse);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnReqResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processTransactionData::"+e);
			e.printStackTrace(); 
		} 
		return ResponseEntity.ok(null); 
	} 
	
	@RequestMapping(value = "/processToLoadBalance", method = RequestMethod.POST) 
//	public ResponseEntity<?> processToLoadBalance(@RequestBody TxnReqRes txnReqRes)
	//public ResponseEntity<?> processToLoadBalance(@RequestBody LoadBalanceModel loadBalanceModel)
	public ResponseEntity<?> processToLoadBalance(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			LoadBalanceModel loadBalanceModel = new ObjectMapper().readValue(decryptPayloadReq, LoadBalanceModel.class);
			
//			loadBalanceModel.setStrParticipantId(sessionDTO.getParticipantid());
//			loadBalanceModel.setStrCreatedBy(sessionDTO.getLoginID());
			
			AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
			accountTypeMaster.setStrAccountType(loadBalanceModel.getStrAccountType());
			
			AccountCreation accountCreation = new AccountCreation();
			accountCreation.setStrAccountType(loadBalanceModel.getStrAccountType());
			accountCreation.setStrAccountNumber(loadBalanceModel.getStrAccountNumber());
			accountCreation = accountMasterService.getAccountInformation(accountCreation);
			
			if(accountCreation.getStrID() == null)
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Account Number Not found");
			}
			else
			{
				TxnReqRes traReqRes = new TxnReqRes();
				TxnData txnData = new TxnData();
				
				txnData.setAccountNumber(loadBalanceModel.getStrAccountNumber());
				txnData.setAccountType(loadBalanceModel.getStrAccountType());
				txnData.setDe004_amount(loadBalanceModel.getStrLoadedBalance());
				
		   	if (loadBalanceModel.getStrChannel()!=null && loadBalanceModel.getStrChannel().trim().length() > 0) 
				{
					if (loadBalanceModel.getStrChannel().indexOf("-")!=-1) 
					{
						String channelArr[] = loadBalanceModel.getStrChannel().split("-");
						txnData.setChannel(channelArr[0]);
						txnData.setChannelCode(channelArr[1]);
					}  
					else
					{
						txnData.setChannel(loadBalanceModel.getStrChannel());
					}
				}

				txnData.setParticipant_id(loadBalanceModel.getStrParticipantId());
				traReqRes.setTxnData(txnData);
				txnData.setParticipant_id(loadBalanceModel.getStrParticipantId());
				CommonConstants.applicationName = "NIGERIA";
				TxnReqRes txnReqResponse = accountLoadMasterHandler.processTransactionToLoadBalance(traReqRes);	
				
				if ("S0000".equalsIgnoreCase(txnReqResponse.getResponse().getCode()))
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setMessage("Sucessfully Loaded.");
					processWebResponse.setStatus("Success");
					processWebResponse.setTxnReqRes(txnReqResponse);
				}
				
				//return ResponseEntity.ok(processWebResponse);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnReqResponse);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToLoadBalance::"+e);
			e.printStackTrace(); 
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		} 
		return ResponseEntity.ok(null); 
	}
	//------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/processTransactionData", method = RequestMethod.POST) 
//	public ResponseEntity<?> processTransactnData(@RequestBody TxnReqRes txnReqRes) 
	public ResponseEntity<?>processTransactnData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{ 
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{ 
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TxnReqRes txnReqRes = new ObjectMapper().readValue(decryptPayloadReq, TxnReqRes.class);
			
			CommonConstants.applicationName = "NIGERIA"; 
			TxnReqRes txnReqResponse = transactionHandler.processTransaction(txnReqRes);
			
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Process.");
			processWebResponse.setTxnReqResponse(txnReqResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processTransactionData::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processWebResponse); 
	} 
	
	@RequestMapping(value = "/fundtransferIn", method = RequestMethod.POST) 
	public ResponseEntity<?> processToLoadBalnce(@RequestBody FundTransferIn fundTransferIn) 
	{ 
		TxnReqRes txnReqResp = new TxnReqRes();
		txnReqResp.setFundTransferIn(fundTransferIn);
		try
		{ 
			CommonConstants.applicationName = "NIGERIA";
			txnReqResp = loadMasterHandler.processTransactionToLoadBalance(txnReqResp);	
		}
		catch (Exception e) 
		{
			System.out.println("Exception in processToLoadBalance::"+e);
			fundTransferIn.setCode("E0000");
			fundTransferIn.setSuccess("Failed");
			fundTransferIn.setMessage("Cummulative Balance Limit Breached.");
			e.printStackTrace(); 
		} 
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(txnReqResp.getFundTransferIn());
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(txnReqResp.getFundTransferIn()); 
	}
}
