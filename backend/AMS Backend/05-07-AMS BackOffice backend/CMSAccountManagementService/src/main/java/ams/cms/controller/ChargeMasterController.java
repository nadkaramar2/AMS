package ams.cms.controller;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountTypeCharges;
import ams.cms.model.AccountTypeChargesBulk;
import ams.cms.model.ChargeMaster;
import ams.cms.services.AccountTypeChargesService;
import ams.cms.services.ChargeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/getChargeMasterList")
public class ChargeMasterController
{
	@Autowired
	ChargeMasterService chargeMasterService;
	
	@Autowired
	AccountTypeChargesService accountTypeChargesService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addChargingConfigData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addChargingConfigData(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		String result = null;
		try {
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			accountTypeCharges = chargeMasterService.addChargingConfigData(accountTypeCharges);
			
			 if(accountTypeCharges.getStrId() != null)
			{
				 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountTypeCharges);
				 return ResponseEntity.ok(encryptProcessResponse);
			}
			
		}catch (Exception e) {
			System.out.println("ChargeMasterController.addChargingConfigData()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	
		//added by sumit new one for add Config
		@RequestMapping(value = "/addConfig", method = RequestMethod.POST)
		public ResponseEntity<?> addChargingConfgDataBulk(HttpServletRequest request, @RequestBody PayloadRequest req)
//		public ResponseEntity<?> addChargingConfgDataBulk(@RequestBody AccountTypeChargesBulk accountTypeBulk)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try {
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountTypeChargesBulk accountTypeBulk = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeChargesBulk.class);
				
				List<AccountTypeCharges> accountTypeChargesBulkData = accountTypeBulk.getAccountTypeChargesBulkData();
				Serializable addChargeConfigDataList = accountTypeChargesService.addChargeConfigDataList(accountTypeChargesBulkData);
				if(addChargeConfigDataList != null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Added.");
					//processWebResponse.setAccountTypeCharges(accountTypeCharges);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Added ");
				}
				
			}catch (Exception e) {
				System.out.println("ChargeMasterController.addChargingConfigData()"+e);
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Internal Server Error ");
				e.printStackTrace();
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);  
			
		}
		
	//not in use right now 
	//@RequestMapping(value = "/addConfig", method = RequestMethod.POST)
	public ResponseEntity<?> addChargingConfgData(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			 accountTypeCharges = chargeMasterService.addChargingConfigData(accountTypeCharges);
			if(accountTypeCharges.getStrId() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setAccountTypeCharges(accountTypeCharges);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
			
		}catch (Exception e) {
			System.out.println("ChargeMasterController.addChargingConfigData()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		return ResponseEntity.ok(processWebResponse);  
	}
	
	@RequestMapping(value = "/addChargeType", method = RequestMethod.POST)
	public ResponseEntity<?> addChargeType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addChargeType(@RequestBody ChargeMaster chargeMaster)
	{
		String result = null;
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			chargeMaster.setStrDateOfCreation(new Date());
			System.out.println("chargeMaster::"+chargeMaster);
			chargeMaster = chargeMasterService.addChargeType(chargeMaster);
			if(chargeMaster.getStrID() != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(chargeMaster.getStrID());
				return ResponseEntity.ok(encryptProcessResponse);
				//return ResponseEntity.ok(chargeMaster.getStrID());  
			}
			
		}catch (Exception e) {
			System.out.println("ChargeMasterController.addChargeType()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addChargType", method = RequestMethod.POST)
	public ResponseEntity<?> addChargType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addChargType(@RequestBody ChargeMaster chargeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			chargeMaster.setStrDateOfCreation(new Date());
			System.out.println("chargeMaster::"+chargeMaster);
			chargeMaster = chargeMasterService.addChargeType(chargeMaster);
			if(chargeMaster.getStrID() != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setStrID(chargeMaster.getStrID());
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
			
		}catch (Exception e) {
			System.out.println("ChargeMasterController.addChargeType()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);  
	}
	
	@RequestMapping(value = "/validateChargeType", method = RequestMethod.POST)
	public ResponseEntity<?> validateChargeType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> validateChargeType(@RequestBody ChargeMaster chargeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			Boolean test = chargeMasterService.validateChargeType(chargeMaster);
			System.out.println("test:::"+test);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(test);
			return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(test);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}

	@RequestMapping(value = "/validateChargType", method = RequestMethod.POST)
	public ResponseEntity<?> validateChargType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> validateChargType(@RequestBody ChargeMaster chargeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			Boolean test = chargeMasterService.validateChargeType(chargeMaster);
			System.out.println("test:::"+test);
			if(test)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully validate.");
			processWebResponse.setResult(String.valueOf(test));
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	
	@RequestMapping(value = "/getSelectedChargesAccountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedChargesAccountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedChargesAccountTypeWise(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			List<AccountTypeCharges> accTypeCharges = chargeMasterService.getSelectedChargesAccountTypeWise(accountTypeCharges);
			if (accTypeCharges != null && accTypeCharges.size()>0)
			{
				return ResponseEntity.ok(accTypeCharges);
			}			
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getSelectedChargesAccountTypeWise()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/getSelectedChargeAccountTypeWise", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedChargeAccountTypeWise(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedChargeAccountTypeWise(@RequestBody AccountTypeCharges accountTypeCharges)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountTypeCharges accountTypeCharges = new ObjectMapper().readValue(decryptPayloadReq, AccountTypeCharges.class);
			
			List<AccountTypeCharges> accTypeCharges = chargeMasterService.getSelectedChargesAccountTypeWise(accountTypeCharges);
			if (accTypeCharges != null && accTypeCharges.size()>0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully validate.");
				processWebResponse.setAccTypeCharges(accTypeCharges);
			}	
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getSelectedChargesAccountTypeWise()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getChargeMasterList", method = RequestMethod.POST)
	public ResponseEntity<?> getChargMasterList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getChargMasterList(@RequestBody ChargeMaster chargeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			List<ChargeMaster> chargeMasters = chargeMasterService.getChargeMasterList(chargeMaster);
			if (chargeMasters != null && chargeMasters.size()>0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setChargeMasters(chargeMasters);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getChargeMasterList()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	
	//for pagination
		@RequestMapping(value = "/getChargeMasterList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getChargMasterListPaginationData(@RequestBody ChargeMaster chargeMaster,@PathVariable long pageno,@PathVariable long rwcount)
		{
				ProcessWebResponse processWebResponse = chargeMasterService.getChargeMasterListPaginationData(chargeMaster,pageno,rwcount);
				return ResponseEntity.ok(processWebResponse);
		}
		
	@RequestMapping(value = "/getChargesMasterList", method = RequestMethod.POST)
	public ResponseEntity<?> getChargeMasterList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getChargeMasterList(@RequestBody ChargeMaster chargeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			List<ChargeMaster> chargeMasters = chargeMasterService.getChargeMasterList(chargeMaster);
			if (chargeMasters != null && chargeMasters.size()>0)
			{
				return ResponseEntity.ok(chargeMasters);
			}			
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getChargeMasterList()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/getTransactionChargeList", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionChargeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTransactionChargeList(@RequestBody ChargeMaster chargeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			List<ChargeMaster> chargeMasters = chargeMasterService.getTransactionChargeList(chargeMaster);
			if (chargeMasters != null && chargeMasters.size()>0)
			{
				return ResponseEntity.ok(chargeMasters);
			}			
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getTransactionChargeList()"+e);
			e.printStackTrace();
		}
		
		return ResponseEntity.ok(result);
	}
	
	@RequestMapping(value = "/getTransactionChargList", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionChargList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTransactionChargList(@RequestBody ChargeMaster chargeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			List<ChargeMaster> chargeMasters = chargeMasterService.getTransactionChargeList(chargeMaster);
			if (chargeMasters != null && chargeMasters.size()>0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setChargeMasters(chargeMasters);
			}	
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getTransactionChargeList()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	
	//for pagination
		@RequestMapping(value = "/getTransactionChargList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
		public ResponseEntity<?> getTransactionChargListPaginationData(
				@RequestBody ChargeMaster chargeMaster,
				@PathVariable long pageno, @PathVariable long rwcount)
		{
			ProcessWebResponse processWebResponse =  chargeMasterService.getTransactionChargeListPaginationData(
						chargeMaster,
						pageno,
						rwcount);	
			return ResponseEntity.ok(processWebResponse);
		}
	
	
	@RequestMapping(value = "/getFuelChargeList", method = RequestMethod.POST)
	public ResponseEntity<?> getFuelChargeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getFuelChargeList(@RequestBody ChargeMaster chargeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			List<ChargeMaster> chargeMasters = chargeMasterService.getFuelChargeList(chargeMaster);
			if (chargeMasters != null && chargeMasters.size()>0)
			{
				return ResponseEntity.ok(chargeMasters);
			}			
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getFuelChargeList()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(result);
	}
	@RequestMapping(value = "/getFuelChargList", method = RequestMethod.POST)
	public ResponseEntity<?> getFuelChargList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getFuelChargList(@RequestBody ChargeMaster chargeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			List<ChargeMaster> chargeMasters = chargeMasterService.getFuelChargeList(chargeMaster);
			if (chargeMasters != null && chargeMasters.size()>0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setChargeMasters(chargeMasters);
			}		
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("ChargeMasterController.getFuelChargeList()"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getFuelChargList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getFuelChargListPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno,@PathVariable long rwcount)
//	public ResponseEntity<?> getFuelChargListPaginationData(@RequestBody ChargeMaster chargeMaster ,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse =  new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ChargeMaster chargeMaster = new ObjectMapper().readValue(decryptPayloadReq, ChargeMaster.class);
			
			processWebResponse =  chargeMasterService.getFuelChargListPaginationData(chargeMaster,pageno,rwcount);
			return ResponseEntity.ok(processWebResponse);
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
