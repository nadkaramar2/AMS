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
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.VatTypeMaster;
import ams.cms.api.service.VatTypeService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.UserAccessMenuRequest;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/vatTypeMaster")
public class VatTypeMasterController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(VatTypeMasterController.class);
	
	@Autowired
	VatTypeService vatTypeService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/getVatCollected", method = RequestMethod.POST)
	public ResponseEntity<?> getVatCollectedBalance(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getVatCollectedBalance(@RequestBody VatTypeMaster vatTypeMaster)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			VatTypeMaster vatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, VatTypeMaster.class);
			
			vatTypeMaster.setDate(Utils.getLocalDate());
			vatTypeMaster.setTime(Utils.getCurrentSqlTime());
			List<VatTypeMaster> vatCollectedList = vatTypeService.getVatCollectedBalance(vatTypeMaster);
			if(vatCollectedList !=null && vatCollectedList.size() > 0)
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("success");
				processResponse.setMessage("Data Fetched Successfully");
				processResponse.setVatCollectedList(vatCollectedList);
			}
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("failed");
				processResponse.setMessage("Error While Fetching Data");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processResponse);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	
	@RequestMapping(value = "/getVatTypeList", method = RequestMethod.POST)
	public ResponseEntity<?> getVatTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getVatTypeList(@RequestBody VatTypeMaster vatTypeMaster)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			VatTypeMaster vatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, VatTypeMaster.class);
			
			List<VatTypeMaster> vatTypeList = vatTypeService.getVatTypeList(vatTypeMaster);
			if(vatTypeList != null && vatTypeList.size() > 0)
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("success");
				processResponse.setMessage("Data Fetched Successfully");
				processResponse.setVatCollectedList(vatTypeList);
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Data not Retrieved.");
				processResponse.setVatCollectedList(vatTypeList);
			}
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	

	@RequestMapping(value = "/validateVatType", method = RequestMethod.POST)
	public ResponseEntity<?> validateVatType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> validateVatType(@RequestBody VatTypeMaster vatTypeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			VatTypeMaster vatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, VatTypeMaster.class);
			
			Boolean validateVatType = vatTypeService.validateVatType(vatTypeMaster);
			System.out.println("validateVatType:::"+validateVatType);
			return ResponseEntity.ok(validateVatType);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(result);
	}

	@RequestMapping(value = "/addVatTypeMapping", method = RequestMethod.POST)
	public ResponseEntity<?> addVatTypeMapping(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addVatTypeMapping(@RequestBody VatTypeMaster vatTypeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			VatTypeMaster vatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, VatTypeMaster.class);
			
			Boolean validateVatType = vatTypeService.validateVatType(vatTypeMaster);
			if(!validateVatType)
			{
				
				vatTypeMaster.setCreatedDate(Utils.getCurrentDate());
				vatTypeMaster = vatTypeService.saveVatTypeMappingData(vatTypeMaster);
				if(vatTypeMaster.getStrID() != null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("success");
					processWebResponse.setMessage("Data Saved Successfully");
				}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data Already Exists.");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("VatTypeMasterController.addVatTypeMapping()"+e);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getVatCollected/Pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> addVatTypeMapping(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> getVatCollectedBalancePagination(@RequestBody VatTypeMaster vatTypeMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			VatTypeMaster vatTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, VatTypeMaster.class);
			
			vatTypeMaster.setDate(Utils.getLocalDate());
			vatTypeMaster.setTime(Utils.getCurrentSqlTime());
			processResponse = vatTypeService.getVatCollectedBalancePagination(vatTypeMaster,pageno,rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(processResponse);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/getVatCollectedSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//	public  ResponseEntity<?> getVatCollectedSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
	public ResponseEntity<?> getVatCollectedSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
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
			ProcessWebResponse transactionBatchStatementList = vatTypeService.getVatCollectedSearch(keyword ,  pageno , rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactionBatchStatementList);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(transactionBatchStatementList);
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
