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

import ams.cms.api.model.CountryCodeMaster;
import ams.cms.api.service.CountryCodeMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/country_code_api")
public class CountryCodeMasterController 
{
	@Autowired
	CountryCodeMasterService countryCodeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getCountryCode", method = RequestMethod.POST)
	public ResponseEntity<?> processToGetAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processToGetAccountTypeList(@RequestBody CountryCodeMaster countryCodeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CountryCodeMaster countryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, CountryCodeMaster.class);
			
			List<CountryCodeMaster> listData = countryCodeMasterService.getCountryCode(countryCodeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(listData);
		  	return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("{}");
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getContryCode", method = RequestMethod.POST)
	public ResponseEntity<?> processtoGetAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> processtoGetAccountTypeList(@RequestBody CountryCodeMaster countryCodeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CountryCodeMaster countryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, CountryCodeMaster.class);
			
			List<CountryCodeMaster> listData = countryCodeMasterService.getCountryCode(countryCodeMaster);
			if(listData != null && listData.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCountryCodeMaster(listData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} 
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
}
