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
import ams.cms.model.AccountCreation;
import ams.cms.model.CategoryListModel;
import ams.cms.services.CategoryListModelService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/account_type_category")
public class CategoryListModelController 
{
	@Autowired
	CategoryListModelService categoryListModelService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getAccountTypeCategory", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeCategoryBasedOnParameter(@RequestBody CategoryListModel categoryListModel)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CategoryListModel categoryListModel = new ObjectMapper().readValue(decryptPayloadReq, CategoryListModel.class);
			
			List<CategoryListModel> categoryListModelsList = categoryListModelService.getCategoryListModelsList(categoryListModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(categoryListModelsList);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getAccounttypeCategory", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountTypeCategoryBasedOnParmeter(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountTypeCategoryBasedOnParmeter(@RequestBody CategoryListModel categoryListModel)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CategoryListModel categoryListModel = new ObjectMapper().readValue(decryptPayloadReq, CategoryListModel.class);
			
			List<CategoryListModel> categoryListModelsList = categoryListModelService.getCategoryListModelsList(categoryListModel);
			if(categoryListModelsList != null && categoryListModelsList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCategoryListModelsList(categoryListModelsList);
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
