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
import ams.cms.model.ResponseCodeMaster;
import ams.cms.services.ResponseCodeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/responseCodeMaster")
public class ResponseCodeMasterController {
	
	@Autowired
	ResponseCodeMasterService codeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addResponseCode", method = RequestMethod.POST)
	public ResponseEntity<?> addResponseCode(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addResponseCode(@RequestBody  ResponseCodeMaster responseCodeDescrptionMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ResponseCodeMaster responseCodeDescrptionMaster = new ObjectMapper().readValue(decryptPayloadReq, ResponseCodeMaster.class);
			int isAlreadyExits = codeMasterService.isAlreadyExists(responseCodeDescrptionMaster);
			if(isAlreadyExits == 0)
			{
				
				responseCodeDescrptionMaster = codeMasterService.addResponseCode(responseCodeDescrptionMaster);
				if(responseCodeDescrptionMaster != null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Updated.");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Updated ");
				}
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Already Exists.");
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/viewResponseCodes", method = RequestMethod.POST)
	public ResponseEntity<?> viewAllCodes(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewAllCodes(@RequestBody  ResponseCodeMaster responseCodeDescrptionMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ResponseCodeMaster responseCodeDescrptionMaster = new ObjectMapper().readValue(decryptPayloadReq, ResponseCodeMaster.class);
			List<ResponseCodeMaster> responseCodeList = codeMasterService.viewAllCodes(responseCodeDescrptionMaster);
				if(responseCodeList != null && responseCodeList.size() > 0)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Updated.");
					processWebResponse.setResponseCodeMasterList(responseCodeList);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Updated ");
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getResponseCode", method = RequestMethod.GET)
	public ResponseEntity<?> getResponseData(){
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			List<ResponseCodeMaster> responseCode = codeMasterService.getResponseData();
			if(responseCode != null && responseCode.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Updated.");
				processWebResponse.setResponseCode(responseCode);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Updated ");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
}
