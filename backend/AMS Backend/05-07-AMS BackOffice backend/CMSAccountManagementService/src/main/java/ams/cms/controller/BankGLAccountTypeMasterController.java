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

import ams.cms.api.model.UpgradeTierReqRes;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.BankGLAccountTypeMaster;
import ams.cms.services.BankGLAccountTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/bankgltypemaster")
public class BankGLAccountTypeMasterController 
{
	
	@Autowired
	BankGLAccountTypeMasterService  bankGLAccountTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/saveBankGLTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> saveBankGLAccountTpypeMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveBankGLAccountTpypeMaster(@RequestBody BankGLAccountTypeMaster bankGLAccountTypeMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BankGLAccountTypeMaster bankGLAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, BankGLAccountTypeMaster.class);
			
            int addBankGLAccountTypeMaster = bankGLAccountTypeMasterService.addBankGLAccountTypeMaster(bankGLAccountTypeMaster);	
			if (addBankGLAccountTypeMaster > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Saved Successfully");
			} else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("failed");
				processWebResponse.setMessage("Data Not Saved");
			}
		} 
		catch (Exception e)
		{
			System.out.println("Exception in getBankGLAccountTypeMasster::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);		
	}
   
	
	@RequestMapping(value = "/viewBankGLTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> viewBnakGLAccountTypeMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewBnakGLAccountTypeMaster(@RequestBody BankGLAccountTypeMaster bankGLAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			BankGLAccountTypeMaster bankGLAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, BankGLAccountTypeMaster.class);
			
			List<BankGLAccountTypeMaster> viewBankGLTypelist = bankGLAccountTypeMasterService.getallBankGLdata(bankGLAccountTypeMaster);
			if(viewBankGLTypelist!=null && viewBankGLTypelist.size()>0) {
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage(" successfully fetched");
				processWebResponse.setViewBankGLTypelist(viewBankGLTypelist);
			}
				else {
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage(" Data not Available  ");
					
				}
	
		} catch (Exception e) 
		{
		e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getBankGlType", method = RequestMethod.POST)
//	public ResponseEntity<?> processToGetGlAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
	public ResponseEntity<?> processToGetGlAccountTypeList()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			List<BankGLAccountTypeMaster> bankGLlist = bankGLAccountTypeMasterService.getAllBankGLType();
			if (bankGLlist!=null && bankGLlist.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully fetched.");
				processWebResponse.setBankGLlist(bankGLlist);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not found ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
}
