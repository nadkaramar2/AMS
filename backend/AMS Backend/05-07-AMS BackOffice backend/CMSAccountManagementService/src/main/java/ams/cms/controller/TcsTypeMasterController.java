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
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TcsTypeMaster;
import ams.cms.services.TcsTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/tcsTypeMaster")
public class TcsTypeMasterController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(TcsTypeMasterController.class);

	@Autowired
	private TcsTypeMasterService  tcsTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addTcsType", method = RequestMethod.POST)
	//public ResponseEntity<?> addTcsData(@RequestBody TcsTypeMaster tcsTypeMaster) 
	public ResponseEntity<?> addTcsData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
	    ProcessWebResponse processWebResponse = new ProcessWebResponse();
	    try 
	    {
	    	String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
	    	TcsTypeMaster tcsTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, TcsTypeMaster.class);

			
	        boolean isTcsTypeExist = tcsTypeMasterService.isTcsAlreadyExist(tcsTypeMaster);
	        if (!isTcsTypeExist) 
	        {
	            if (tcsTypeMaster.getGlAccountType() != null && tcsTypeMaster.getGlAccountType().contains("-"))
	            {
	                String[] glAccType = tcsTypeMaster.getGlAccountType().split("-");
	                tcsTypeMaster.setGlAccountType(glAccType[0].trim());
	                tcsTypeMaster.setGlAccountNumber(glAccType[1].trim());
	                
	                boolean IsGlAccountTypeExist = tcsTypeMasterService.IsGLAccTypeAlreadyExistOnTcsType(tcsTypeMaster);
	                if (!IsGlAccountTypeExist) 
	                {
	                    tcsTypeMaster = tcsTypeMasterService.addData(tcsTypeMaster);
	                    processWebResponse.setCode("S0000");
	                    processWebResponse.setStatus("success");
	                    processWebResponse.setMessage("TcsType Saved Successfully ");
	                    
	                    
	                } else {
	                    processWebResponse.setCode("E0000");
	                    processWebResponse.setStatus("Failed");
	                    processWebResponse.setMessage("GL Account Already Linked to Another Tcs Type ");
	                }
	            } 
	        } else {
	            processWebResponse.setCode("E0000");
	            processWebResponse.setStatus("Failed");
	            processWebResponse.setMessage("TcsType Already Exists ");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	    //return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getGlType", method = RequestMethod.GET)
	public ResponseEntity<?> processToGetGlAccountTypeList()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<GLAccountTypeMaster> listData = tcsTypeMasterService.getAllGlTypeMasterList();
			if (listData!=null && listData.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully fetched.");
				processWebResponse.setListData(listData);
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
		//return ResponseEntity.ok(processWebResponse);
	}
  
	@RequestMapping(value = "/getTcsType", method = RequestMethod.GET)
	public ResponseEntity<?> getTcsType(){
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			List<String> tcsTypeList = tcsTypeMasterService.getTcsType();
			if(tcsTypeList.size()>0) {
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Fetch Scussefully");
				processWebResponse.setTcsTypeList(tcsTypeList);
				
			}else {
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("No Charge Type Found ");
			}
		
		} catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processWebResponse);	
		
	}
}
