package ams.cms.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.CountryCodeMaster;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.CurrencyConversionTable;
import ams.cms.services.CurrencyConversionService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/currency_ConversionController")
public class CurrecncyConversionController {
	
	@Autowired
	CurrencyConversionService currencyConversionService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addCurrencyConversion", method = RequestMethod.POST)
	public ResponseEntity<?> processToGetAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addCurrencyConversionData(@RequestBody CurrencyConversionTable currencyConversionTable)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CurrencyConversionTable currencyConversionTable = new ObjectMapper().readValue(decryptPayloadReq, CurrencyConversionTable.class);
			
			if (!currencyConversionTable.getFromcurrency().equals(currencyConversionTable.getTocurrency()))
			{
				boolean isCurrencyConversionExit = currencyConversionService.isCurrencyConversionAlreadyExit(currencyConversionTable);
				if(isCurrencyConversionExit == true) 
				{
					
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage(" Currency Already Exists  ");
					
				}
				else
				{
					CurrencyConversionTable currencyConversionTableobj = currencyConversionService.addCurrencyConversionData(currencyConversionTable);
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("success");
					processWebResponse.setMessage("Currency Data Saved Successfully ");
					
			}
			}
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("From Currency & To Currency Is Same");
			}
			
		}
			catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
}
