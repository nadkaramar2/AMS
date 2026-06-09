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
import ams.cms.model.TaxConfigModel;
import ams.cms.services.TaxConfigModelService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/tax_type_config")
public class TaxConfigModelController 
{
	@Autowired
	TaxConfigModelService taxConfigModelService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getTaxTypeConfig", method = RequestMethod.POST)
//	public ResponseEntity<?> getTaxTypeConfigModelsList(@RequestBody TaxConfigModel taxConfigModel)
	public ResponseEntity<?> getTaxTypeConfigModelsList(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TaxConfigModel taxConfigModel = new ObjectMapper().readValue(decryptPayloadReq, TaxConfigModel.class);
			
			List<TaxConfigModel> categoryListModelsList = taxConfigModelService.getTaxTypeConfigModelsList(taxConfigModel);
			//return ResponseEntity.ok(categoryListModelsList);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(categoryListModelsList);
	  		return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(null);
	}
	@RequestMapping(value = "/getTaxtypeConfig", method = RequestMethod.POST)
	//public ResponseEntity<?> getTaxtypeConfigModelsList(@RequestBody TaxConfigModel taxConfigModel)
	public ResponseEntity<?> getTaxtypeConfigModelsList(HttpServletRequest request, @RequestBody PayloadRequest req)

	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TaxConfigModel taxConfigModel = new ObjectMapper().readValue(decryptPayloadReq, TaxConfigModel.class);
			
			List<TaxConfigModel> categoryListModelsList = taxConfigModelService.getTaxTypeConfigModelsList(taxConfigModel);
			if(categoryListModelsList != null && categoryListModelsList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setCategoryListModelsListByTaxConfig(categoryListModelsList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Fetched ");
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);	
	}
}
