package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreditCardTransactionModel;
import ams.cms.model.AccountCreditLimitCategory;
import ams.cms.services.AccountCreditCardTxnServices;
import ams.cms.services.AccountCreditLimitCategoryService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account-credit-card-txn")
public class AccountCreditCardTxnController 
{
	@Autowired
	private AccountCreditCardTxnServices accountCreditCardTxnServices;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getCreditCardTxnWise", method = RequestMethod.POST)
	public ResponseEntity<?> getCreditCardTxnWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getCreditCardTxnWise(@RequestBody AccountCreditCardTransactionModel accountCreditCardTransactionModel)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditCardTransactionModel accountCreditCardTransactionModel = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditCardTransactionModel.class);
			
			List<AccountCreditCardTransactionModel> accountCreditLimitCategoriesList = accountCreditCardTxnServices.getAccountCreditCardTxn(accountCreditCardTransactionModel);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountCreditLimitCategoriesList);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getCreditCrdTxnWise", method = RequestMethod.POST)
	public ResponseEntity<?> getCreditCrdTxnWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getCreditCrdTxnWise(@RequestBody AccountCreditCardTransactionModel accountCreditCardTransactionModel)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditCardTransactionModel accountCreditCardTransactionModel = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditCardTransactionModel.class);
			
			List<AccountCreditCardTransactionModel> accountCreditLimitCategoriesList = accountCreditCardTxnServices.getAccountCreditCardTxn(accountCreditCardTransactionModel);
			if(accountCreditLimitCategoriesList != null && accountCreditLimitCategoriesList.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountCreditCardTransactionList(accountCreditLimitCategoriesList);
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
}
