package ams.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.model.CustomerIdTable;
import ams.cms.services.CustomerIdTableService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/customerIdTable")
public class CustomerIdTableController {
	
	@Autowired
	CustomerIdTableService customerIdTableService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/updateCustId", method = RequestMethod.POST)
	public ResponseEntity<?> insertCustId(@RequestBody CustomerIdTable customerIdTable)
	{
		Integer count = 0;
		try 
		{
			 count = customerIdTableService.updateCustIdTable(customerIdTable);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(count);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/updatCustId", method = RequestMethod.POST)
	public ResponseEntity<?> insrtCustId(@RequestBody CustomerIdTable customerIdTable)
	{
		Integer count = 0;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			 count = customerIdTableService.updateCustIdTable(customerIdTable);
			 if(count > 0)
			 {
			 processWebResponse.setCode("S0000");
			 processWebResponse.setStatus("Success");
			 processWebResponse.setMessage("Successfully Update.");
			 processWebResponse.setResult(count+"");	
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
