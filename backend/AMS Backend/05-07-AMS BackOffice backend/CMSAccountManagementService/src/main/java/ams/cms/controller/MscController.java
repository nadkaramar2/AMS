package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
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
import ams.cms.model.MscMaster;
import ams.cms.services.MscService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/mscTypeMaster")
public class MscController
{

	private AMSLogger amsLogger = AMSLogger.getInstance(FeeTypeMasterController.class);

	@Autowired
	private MscService mscService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/saveMscTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> saveTxnTypeCreationdata(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveTxnTypeCreationdata(@RequestBody MscMaster mascMaster) 
	{
	  ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MscMaster mascMaster = new ObjectMapper().readValue(decryptPayloadReq, MscMaster.class);

			String glAccountyp = mascMaster.getGlAccountType();
			if(glAccountyp != null && glAccountyp.length() > 0)
			{
				 String[] glAccountypArray = glAccountyp.split("-");
				 mascMaster.setGlAccountType(glAccountypArray[0]);
				 mascMaster.setGlAccountNumber(glAccountypArray[1]);
			} 
			MscMaster mscTypeMaster =  mscService.addMscTypelist(mascMaster);
			 if(mscTypeMaster != null && mscTypeMaster.getMscType() != null)
				{
					
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Added.");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Fetched ");
				}
		} 
		catch (Exception e) {
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@PostMapping("/getMscTypeMaster")
	public ResponseEntity<?> getAllMscTypeMaster()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
       try 
       {
    	   List<String> allMscTypeMaster = mscService.getAllMscTypeMaster();
    	   if(allMscTypeMaster.size()>0) {
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Fetch Scussefully");
				processWebResponse.setMscType(allMscTypeMaster);
				//processWebResponse.setAllMscTypeMaster(allMscTypeMaster);	
			}else {
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("No Msc Type Found ");
			}	
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
       EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}

}

