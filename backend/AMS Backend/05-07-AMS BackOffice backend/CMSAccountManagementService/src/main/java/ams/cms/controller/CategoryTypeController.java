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
import ams.cms.model.CategoryListModel;
import ams.cms.model.Categorytype;
import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.services.CategoryListModelService;
import ams.cms.services.CategoryTypeService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/category_type")
public class CategoryTypeController {
	
	@Autowired
	CategoryTypeService categoryTypeService;
	
	@Autowired
	CategoryListModelService categoryListModelService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/categoryTypeData", method = RequestMethod.POST)
	public ResponseEntity<?> Categorytypedata(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> Categorytypedata(@RequestBody Categorytype categorytype)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Categorytype categorytype = new ObjectMapper().readValue(decryptPayloadReq, Categorytype.class);
			
			List<Categorytype> category = categoryTypeService.getAllListOfcategorytype(categorytype);
			if (category!=null && category.size() > 0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(category);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}	
	
	@RequestMapping(value = "/categoryTypedata", method = RequestMethod.POST) //categoryTypeDatabyWeb 
	public ResponseEntity<?> CategoryTypedata(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> CategoryTypedata(@RequestBody Categorytype categorytype)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Categorytype categorytype = new ObjectMapper().readValue(decryptPayloadReq, Categorytype.class);
			
			List<Categorytype> category = categoryTypeService.getAllListOfcategorytype(categorytype);
			if (category!=null && category.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Sucessfully Retrieved.");
				processWebResponse.setCategory(category);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			  	return ResponseEntity.ok(encryptProcessResponse);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}	

	@RequestMapping(value = "/categorytypeExit", method = RequestMethod.POST)
	public ResponseEntity<?> categorytypeExit(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> categorytypeExit(@RequestBody CategoryListModel categoryListModel) 
	{
		Boolean categorytypeExit = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CategoryListModel categoryListModel = new ObjectMapper().readValue(decryptPayloadReq, CategoryListModel.class);
			
			categorytypeExit = categoryTypeService.isCategoryTypeAlreadyExist(categoryListModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(categorytypeExit);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(categorytypeExit);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/categoryTypeExit", method = RequestMethod.POST)
	public ResponseEntity<?> categoryTypeExit(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> categoryTypeExit(@RequestBody CategoryListModel categoryListModel)
	{
		Boolean categorytypeExit = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CategoryListModel categoryListModel = new ObjectMapper().readValue(decryptPayloadReq, CategoryListModel.class);
			
			categorytypeExit = categoryTypeService.isCategoryTypeAlreadyExist(categoryListModel);
			if(categorytypeExit)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Sucessfully Value Retrieved.");
			processWebResponse.setCategorytypeExit(String.valueOf(categorytypeExit));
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

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public ResponseEntity<?> saveCategoryType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveCategoryType(@RequestBody CategoryListModel categoryListModel) 
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CategoryListModel categoryListModel = new ObjectMapper().readValue(decryptPayloadReq, CategoryListModel.class);
			
			categoryListModel = categoryListModelService.saveCategoryListModel(categoryListModel);
			if(categoryListModel!=null && categoryListModel.getId()>0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(categoryListModel);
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
	
	@RequestMapping(value = "/saveCategoryTyp", method = RequestMethod.POST)
	public ResponseEntity<?> saveCategoryTyp(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveCategoryTyp(@RequestBody Categorytype categorytype) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Categorytype categorytype = new ObjectMapper().readValue(decryptPayloadReq, Categorytype.class);
			
			boolean categorytypeExit = categoryTypeService.isAlreadyExist(categorytype);
			if(!categorytypeExit) 
			{
			 categorytype = categoryTypeService.addService(categorytype);
				if(categorytype!=null ) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Sucessfully Added.");
					processWebResponse.setCategorytype(categorytype);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Added ");
				}
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data Already Exists.");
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
