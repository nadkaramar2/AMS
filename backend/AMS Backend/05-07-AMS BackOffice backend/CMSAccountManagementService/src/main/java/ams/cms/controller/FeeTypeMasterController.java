package ams.cms.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.FeeTypeMaster;
import ams.cms.api.service.FeeTypeService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/feeTypeMaster")
public class FeeTypeMasterController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(FeeTypeMasterController.class);

	@Autowired
	FeeTypeService feeTypeService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/getFeesCollected", method = RequestMethod.POST)
	public ResponseEntity<?> getFeeCollectedBalance(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getFeeCollectedBalance(@RequestBody FeeTypeMaster feeTypeMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			FeeTypeMaster feeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, FeeTypeMaster.class);
				
			feeTypeMaster.setDate(Utils.getLocalDate());
			feeTypeMaster.setTime(Utils.getCurrentSqlTime());
			List<FeeTypeMaster> feeCollectedList = feeTypeService.getFeeCollectedBalance(feeTypeMaster);
			
			if (feeCollectedList != null && feeCollectedList.size() > 0) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("success");
				processResponse.setMessage("Data Fetched Successfully");
				processResponse.setFeeCollectedList(feeCollectedList);
			} else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("failed");
				processResponse.setMessage("Error While Fetching Data");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/validateFeeType", method = RequestMethod.POST)
//	public ResponseEntity<?> validateFeeType(@RequestBody FeeTypeMaster feeTypeMaster)
	public ResponseEntity<?> validateFeeType(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			FeeTypeMaster feeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, FeeTypeMaster.class);
		
			Boolean validateFeeType = feeTypeService.validateFeeType(feeTypeMaster);
			System.out.println("validateVatType:::"+validateFeeType);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(validateFeeType);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/addFeeTypeMapping", method = RequestMethod.POST)
//	public ResponseEntity<?> addFeeTypeMapping(@RequestBody FeeTypeMaster feeTypeMaster)
	public ResponseEntity<?> addFeeTypeMapping(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			FeeTypeMaster feeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, FeeTypeMaster.class);
			
			Boolean validateFeeType = feeTypeService.validateFeeType(feeTypeMaster);
			if(!validateFeeType)
			{
				feeTypeMaster.setCreatedDate(Utils.getCurrentDate());
				feeTypeMaster = feeTypeService.saveFeeTypeMappingData(feeTypeMaster);
				if(feeTypeMaster.getStrID() != null)
				{
					processResponse.setCode("S0000");
					processResponse.setStatus("success");
					processResponse.setMessage("Data Added Successfully");
				}
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("success");
				processResponse.setMessage("Data Already Exists.");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("FeeTypeMasterController.addFeeTypeMapping()"+e);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/isVatTypeAlreadyExist", method = RequestMethod.POST)
//	public ResponseEntity<?> isVatTypeAlreadyExist(@RequestBody FeeTypeMaster feeTypeMaster)
	public ResponseEntity<?> isVatTypeAlreadyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		boolean isVatTypeAlreadyExist = false;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			FeeTypeMaster feeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, FeeTypeMaster.class);
		
			isVatTypeAlreadyExist = feeTypeService.isVatTypeAlreadyExist(feeTypeMaster);			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isVatTypeAlreadyExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isVatTypeAlreadyExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getFeesCollected/Pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getFeeCollectedBalance(@RequestBody FeeTypeMaster feeTypeMaster,@PathVariable String pageno, @PathVariable String rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			feeTypeMaster.setDate(Utils.getLocalDate());
			feeTypeMaster.setTime(Utils.getCurrentSqlTime());
			processResponse = feeTypeService.getFeeCollectedBalance(feeTypeMaster,pageno,rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
    
    @RequestMapping(value = "/getFeeAccountType", method = RequestMethod.GET)
	public ResponseEntity<?> getFeeAccountTypeList()
 // public ResponseEntity<?> getFeeAccountTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
    {	
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<String> feeTypeList = feeTypeService.getAllFeeAccountTypes();
			if(feeTypeList.size()>0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
				processWebResponse.setMessage("Data Fetch Scussefully");
				processWebResponse.setFeeTypeList(feeTypeList);
				
			}
			else 
			{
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
    
    @RequestMapping(value = "/getFeesCollectedSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
    public ResponseEntity<?> getFeesCollectedSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//    public ResponseEntity<?> getFeesCollectedSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
    {
    	ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Check Insert Parameter"); 
			}
			processWebResponse = feeTypeService.getFeesCollectedSearch(keyword ,  pageno , rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
}
