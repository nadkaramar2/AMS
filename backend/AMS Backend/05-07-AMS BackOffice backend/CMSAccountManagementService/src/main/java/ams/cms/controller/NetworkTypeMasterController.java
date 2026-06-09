package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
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
import ams.cms.logger.AMSLogger;
import ams.cms.model.NetworkTypeMaster;
import ams.cms.services.NetworkTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/networktype")
public class NetworkTypeMasterController {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(NetworkTypeMasterController.class);

	
	@Autowired
	private NetworkTypeMasterService networkTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addnetworktype", method = RequestMethod.POST)
	public ResponseEntity<?> addNetworkTypeMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addNetworkTypeMaster(@RequestBody NetworkTypeMaster networkTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			NetworkTypeMaster networkTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, NetworkTypeMaster.class);
			
			boolean isTcsTypeExist = networkTypeMasterService.isNetworkTypeAlreadyExist(networkTypeMaster);
		if(!isTcsTypeExist) {
			
			if (networkTypeMaster.getGlAccountType() != null && networkTypeMaster.getGlAccountType().indexOf("-") != -1)
			{
				String glAccType[] = networkTypeMaster.getGlAccountType().split("-");
				networkTypeMaster.setGlAccountType(glAccType[0].trim());
				networkTypeMaster.setGlAccountNumber(glAccType[1].trim());
				
				boolean IsGlAccountTypeExist = networkTypeMasterService.IsGLAccTypeAlreadyExistOnNetworkType(networkTypeMaster);
				if (!IsGlAccountTypeExist)
				{
					networkTypeMaster = networkTypeMasterService.addNetworkTypeMaster(networkTypeMaster);
					
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("success");
					processWebResponse.setMessage("Network Type Saved Successfully ");
					
				}else {
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("GL Account Already Link to Another Network Type ");
				}
			}else {
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("GL Account Not Found ");
			}
			
		}
		else {
			
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Network Type Already Exists ");
		}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);	
		
	}
	
	@RequestMapping(value = "/getNetworkTypelist", method = RequestMethod.GET)
	public ResponseEntity<?> getNetworkTypeList()
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{		
			List<String> networkTypeList = networkTypeMasterService.getNetworkTypeList();
			if(networkTypeList.size()>0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Fetch Scussefully");
				processWebResponse.setNetworkTypeList(networkTypeList);
				
			}else {
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("No Charge Type Found ");		
			}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	
		
	}

}
