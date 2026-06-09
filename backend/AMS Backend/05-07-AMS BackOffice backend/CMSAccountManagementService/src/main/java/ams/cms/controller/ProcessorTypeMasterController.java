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
import ams.cms.model.ProcessorTypeMaster;
import ams.cms.services.ProcessorTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/processorTypeMaster")
public class ProcessorTypeMasterController 
{
	
	@Autowired
	ProcessorTypeMasterService processorTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/saveprocessorTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> saveBankGLAccountTpypeMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveBankGLAccountTpypeMaster(@RequestBody ProcessorTypeMaster processorTypeMaster) 
	{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				ProcessorTypeMaster processorTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorTypeMaster.class);
				
				ProcessorTypeMaster addProcessorTypeMaster =  processorTypeMasterService.addProcessorTypeMaster(processorTypeMaster);
				if (addProcessorTypeMaster != null ) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("success");
					processWebResponse.setMessage("Data Saved Successfully");
				} else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("failed");
					processWebResponse.setMessage("Error While Fetching Data");
				}
			} 
			catch (Exception e)
			{
				System.out.println("Exception in getBankGLAccountTypeMasster::" + e);
				e.printStackTrace();
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
		}
	
	@RequestMapping(value = "/viewProcessorTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> viewBankGLAccountTypeMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> viewBankGLAccountTypeMaster(@RequestBody ProcessorTypeMaster processorTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ProcessorTypeMaster processorTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, ProcessorTypeMaster.class);
			
			List<ProcessorTypeMaster> viewProcessorTypelist = processorTypeMasterService.getallProcessorTypedata(processorTypeMaster);
			if(viewProcessorTypelist!=null && viewProcessorTypelist.size()>0) {
				
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage(" successfully fetched");
				processWebResponse.setViewProcessorTypelist(viewProcessorTypelist);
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
		//return ResponseEntity.ok(processWebResponse);
	}
}
