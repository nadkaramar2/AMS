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
import ams.cms.model.GstTypeMaster;
import ams.cms.services.GstTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/gstTypMaster")
public class GstTypeMasterController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(FeeTypeMasterController.class);

	@Autowired
	GstTypeMasterService gstTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/addGstTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> addGstTypeMapping(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addGstTypeMapping(@RequestBody GstTypeMaster gstTypeMaster) 
	{
	    ProcessWebResponse processResponse = new ProcessWebResponse();
	    try 
	    {
	    	String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
	    	GstTypeMaster gstTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GstTypeMaster.class);

	        boolean isGstTypeExist = gstTypeMasterService.isGstTypeAlreadyExist(gstTypeMaster);
	        if (!isGstTypeExist) 
	        {
	            if (gstTypeMaster.getGlAccountType() != null && gstTypeMaster.getGlAccountType().contains("-")) 
	            {
	                String[] glAccType = gstTypeMaster.getGlAccountType().split("-");
	                gstTypeMaster.setGlAccountType(glAccType[0].trim());
	                gstTypeMaster.setGlAccountNumber(glAccType[1].trim());

	                boolean isGlAccountTypeExist = gstTypeMasterService.isGLAccTypeAlreadyExistOnGstType(gstTypeMaster);
	                if (!isGlAccountTypeExist) 
	                {
	                    GstTypeMaster gstTypeAddlist = gstTypeMasterService.getAddGstTypelist(gstTypeMaster);
	                    if (gstTypeAddlist != null) 
	                    {
	                        processResponse.setCode("S0000");
	                        processResponse.setStatus("success");
	                        processResponse.setMessage("Data Added Successfully");
	                    } else {
	                        processResponse.setCode("E0000");
	                        processResponse.setStatus("success");
	                        processResponse.setMessage("Data Already Exists.");
	                    }
	                } else {
	                    processResponse.setCode("E0000");
	                    processResponse.setStatus("success");
	                    processResponse.setMessage("GL Account Type Already Exists.");
	                }
	            } else {
	                processResponse.setCode("E0000");
	                processResponse.setStatus("failure");
	                processResponse.setMessage("Invalid GL Account Type Format");
	            }
	        } else {
	            processResponse.setCode("E0000");
	            processResponse.setStatus("success");
	            processResponse.setMessage("GST Type Already Exists.");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("Error occurred: " + e);
	        processResponse.setCode("E0000");
	        processResponse.setStatus("failure");
	        processResponse.setMessage("An error occurred while processing the request");
	    }
	    EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	    return ResponseEntity.ok(encryptProcessResponse);

	}
	
	
	@RequestMapping(value = "/getGstTypeAll", method = RequestMethod.GET)
	public ResponseEntity<?> getGstTypeList()
	{	
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<String> gstTypeList = gstTypeMasterService.getGstTypeList();
			if(gstTypeList.size()>0) {
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Fetch Scussefully");
				processWebResponse.setGstTypeList(gstTypeList);	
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
