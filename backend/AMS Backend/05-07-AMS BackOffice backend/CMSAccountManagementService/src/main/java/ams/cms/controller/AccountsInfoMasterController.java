package ams.cms.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.service.AccountsInfoMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@RestController
@RequestMapping("/accountsInfo")
public class AccountsInfoMasterController 
{
	
	@Autowired
	AccountsInfoMasterService accountsInfoMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/viewAccountsInfoData/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
    public ResponseEntity<?> viewAccountsInfoData(HttpServletRequest request, @RequestBody PayloadRequest req , @PathVariable String pageno, @PathVariable String rwcount) 
//  public ResponseEntity<?> viewAccountsInfoData(@RequestBody AccountsInfoMaster accountsInfoMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountsInfoMaster accountsInfoMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountsInfoMaster.class);
			
			processWebResponse = accountsInfoMasterService.getAccountsInfoData(accountsInfoMaster , pageno, rwcount);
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
	
	
	@RequestMapping(value = "/NGN/accountsInfo/add", method = RequestMethod.POST)
	public ResponseEntity<?> makerProcessDormancyMobile(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> makerProcessDormancyMobile(@RequestBody AccountsInfoMaster accountsInfoMaster)
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountsInfoMaster accountsInfoMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountsInfoMaster.class);
			
			BigDecimal txnAmount = Utils.stringToBigDecimal(accountsInfoMaster.getTxnAmount());
			
			Date currentDate = Utils.getCurrentDate();
			
			accountsInfoMaster.setAccountOpenedDate(currentDate);
			accountsInfoMaster.setAccountType("MPA");
			accountsInfoMaster.setClosingBalance(txnAmount);
			
			accountsInfoMaster.setFirstCreditAmount(txnAmount);
			accountsInfoMaster.setFirstCreditDate(currentDate);		
			
			accountsInfoMaster.setLastCreditAmount(txnAmount);		
			accountsInfoMaster.setLastCreditDate(currentDate);
			
			accountsInfoMaster.setParticipantId("MON232070000001");
			
			accountsInfoMaster.setTotalCreditTxnAmounts(txnAmount);//Need to get previous credit txnAmount from same table against account no		
			accountsInfoMaster.setTotalCreditTxnCounts(1);//Need to get previous credit txnAmount from same table against account no
			
			accountsInfoMaster.setTotalDebitTxnAmounts(new BigDecimal("0.00"));//Need to get previous credit txnAmount from same table against account no
			accountsInfoMaster.setTotalDebitTxnCounts(0);//Need to get previous credit txnAmount from same table against account no		
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountsInfoMasterService.addAccountsInfoMaster(accountsInfoMaster));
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
		//return ResponseEntity.ok(accountsInfoMasterService.addAccountsInfoMaster(accountsInfoMaster));
	}
	
	@RequestMapping(value = "/getAccountsInfoData", method = RequestMethod.POST)
    public ResponseEntity<?> getAccountsInfoData(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getAccountsInfoData(@RequestBody AccountsInfoMaster accountsInfoMaster )
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountsInfoMaster accountsInfoMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountsInfoMaster.class);
			
			    AccountsInfoMaster accountsInfo = accountsInfoMasterService.getAccountsInfoDataByAccNumber(accountsInfoMaster);
				System.out.println(accountsInfo);
				
				if(accountsInfo != null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Account Data Fetch Successfully!");
					processWebResponse.setAccountInfoData(accountsInfo);
					
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Account number not found");
				}	
		}
		catch (Exception e) 
		{
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//create api for Account Info Statement Search Data Filter Based Keyword
	@RequestMapping(value = "/accountInfoStatementSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable String pageno,@PathVariable String rwcount) 
//  public ResponseEntity<?> getAccountInfoStatementSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno,@PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		try
		{
		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		//AccountsInfoMaster accountsInfoMaster = new ObjectMapper().readValue(decryptPayloadReq, AccountsInfoMaster.class);
		
		Map<String, String> requestBody = new ObjectMapper()
			    .readValue(decryptPayloadReq, new TypeReference<Map<String, String>>() {});

		
		String keyword = requestBody.get("keyword");
		String fromDate = requestBody.get("fromDate");
		String toDate = requestBody.get("toDate");
		if (keyword == null || keyword.isEmpty())
		{
				return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
		}
		//ProcessWebResponse  transactionBatchStatementList = 
		processWebResponse = accountsInfoMasterService.getAccountInfoStatementSearch(keyword,fromDate,toDate,pageno,rwcount);
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		
		//return ResponseEntity.ok(transactionBatchStatementList);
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
