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
import ams.cms.model.AccountTypeCategory;
import ams.cms.services.AccountTypeCategoryService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account-category")
public class AccountTypeCategoryController {
	
	@Autowired
	AccountTypeCategoryService accountTypeCategoryService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addAccountCategory", method = RequestMethod.POST)
//	public ResponseEntity<?> addCurrency(@RequestBody AccountTypeCategory accountTypeCategory) 
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCategory accountTypeCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCategory.class);
			
			Boolean alreadyExist = accountTypeCategoryService.isCategoryExists(accountTypeCategory);
			if(!alreadyExist)
			{
				accountTypeCategory = accountTypeCategoryService.addCategory(accountTypeCategory);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("SuccesFully Added.");
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Already Exists.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/viewAccountCategory", method = RequestMethod.POST)
//	public ResponseEntity<?> viewAccountCategory(@RequestBody AccountTypeCategory accountTypeCategory) 
	public ResponseEntity<?> viewAccountCategory(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			
			List<AccountTypeCategory> accountTypeCategoryList = accountTypeCategoryService.getAccountCategoryList();
			if(accountTypeCategoryList.size() > 0)
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("SuccesFully Added.");
				processResponse.setAccountTypeCategoryList(accountTypeCategoryList);
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Already Exists.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}

}
