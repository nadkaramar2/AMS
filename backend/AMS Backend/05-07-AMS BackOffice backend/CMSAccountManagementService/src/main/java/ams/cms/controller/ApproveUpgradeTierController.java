package ams.cms.controller;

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

import ams.cms.api.model.UpgradeTierReqRes;
import ams.cms.api.service.UpgradeTierReqResService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.ApproveUpgradeTier;
import ams.cms.model.CustomerIdCreation;
import ams.cms.services.ApproveUpgradeTierService;
import ams.cms.services.CustomerIDCreationService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/approve_upgrade_tier")
public class ApproveUpgradeTierController
{
	@Autowired
	ApproveUpgradeTierService approveUpgradeTierService;
	
	@Autowired
	UpgradeTierReqResService upgradeTierReqResService;
	
	@Autowired
	CustomerIDCreationService customerIDCreationService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getUpgradeTierType", method = RequestMethod.POST)
//	public ResponseEntity<?> getIssuedAccountBasedOnCardLinked(@RequestBody ApproveUpgradeTier approveUpgradeTier)
	public ResponseEntity<?> getIssuedAccountBasedOnCardLinked(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApproveUpgradeTier approveUpgradeTier = new ObjectMapper().readValue(decryptPayloadReq, ApproveUpgradeTier.class);
			
			List<ApproveUpgradeTier> approveUpgradeList = approveUpgradeTierService.getUpgradeTierType(approveUpgradeTier);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(approveUpgradeList);
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
  		return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public ResponseEntity<?> approveTier(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> approveTier(@RequestBody UpgradeTierReqRes upgradeTierReqRes)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UpgradeTierReqRes upgradeTierReqRes = new ObjectMapper().readValue(decryptPayloadReq, UpgradeTierReqRes.class);
			
			upgradeTierReqRes.setStrRejectedReason("");
			upgradeTierReqRes.setStrReqStatus("approved");
			upgradeTierReqRes.setStrResDateTime(Utils.getCurrentDate());
			upgradeTierReqRes.setStrRejectedReason("");
			
			upgradeTierReqResService.updateUpgradeRequest(upgradeTierReqRes);
			
			CustomerIdCreation customerIdCreation = new CustomerIdCreation();
			customerIdCreation.setStrCustId(upgradeTierReqRes.getStrCustId());
			customerIdCreation.setStrActiveTier(upgradeTierReqRes.getStrTierType());
			customerIdCreation.setStrActiveTierDate(Utils.getCurrentDate());
			customerIdCreation.setStrActiveTierTime(Utils.getFormattedCurrentTime());			
			
			if ("tier2".equalsIgnoreCase(upgradeTierReqRes.getStrTierType())) 
			{
				customerIdCreation.setStrTier2Date(Utils.getCurrentDate());
				customerIdCreation.setStrTier2Time(Utils.getFormattedCurrentTime());
				
				customerIdCreation.setStrTier2Status("A");
			}
			else if ("tier3".equalsIgnoreCase(upgradeTierReqRes.getStrTierType())) 
			{
				customerIdCreation.setStrTier3Date(Utils.getCurrentDate());
				customerIdCreation.setStrTier3Time(Utils.getFormattedCurrentTime());
				
				customerIdCreation.setStrTier3Status("A");
			}
			
			customerIDCreationService.updateCustomerAccountDetailsBasedOnParameter(customerIdCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("approved");
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("failed");
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/reject", method = RequestMethod.POST)
//	public ResponseEntity<?> rejectTier(@RequestBody UpgradeTierReqRes upgradeTierReqRes)
	public ResponseEntity<?> rejectTier(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UpgradeTierReqRes upgradeTierReqRes = new ObjectMapper().readValue(decryptPayloadReq, UpgradeTierReqRes.class);
			
			upgradeTierReqRes.setStrReqStatus("rejected");
			upgradeTierReqRes.setStrResDateTime(Utils.getCurrentDate());
			
			upgradeTierReqResService.updateUpgradeRequest(upgradeTierReqRes);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("rejected");
	  		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("failed");
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getUpgradeTirType", method = RequestMethod.POST)
	public ResponseEntity<?> getIssuedAccountBasedOnCrdLinked(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getIssuedAccountBasedOnCrdLinked(@RequestBody ApproveUpgradeTier approveUpgradeTier)
	{
			
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApproveUpgradeTier approveUpgradeTier = new ObjectMapper().readValue(decryptPayloadReq, ApproveUpgradeTier.class);
			
			List<ApproveUpgradeTier> approveUpgradeList = approveUpgradeTierService.getUpgradeTierType(approveUpgradeTier);
			if(approveUpgradeList != null && approveUpgradeList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
			processWebResponse.setApproveUpgradeList(approveUpgradeList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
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
	}
	
	

	//for Pagination
	@RequestMapping(value = "/getUpgradeTirType/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getIssuedAccountBasedOnCrdLinkedPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
	//public ResponseEntity<?> getIssuedAccountBasedOnCrdLinkedPaginationData(@RequestBody ApproveUpgradeTier approveUpgradeTier,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse approveUpgradeListPaginationData = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ApproveUpgradeTier approveUpgradeTier = new ObjectMapper().readValue(decryptPayloadReq, ApproveUpgradeTier.class);
			
			approveUpgradeListPaginationData = approveUpgradeTierService.getUpgradeTierTypePaginationData(approveUpgradeTier,pageno,rwcount);
				
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(approveUpgradeListPaginationData);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			approveUpgradeListPaginationData.setCode("E0000");
			approveUpgradeListPaginationData.setStatus("Failed");
			approveUpgradeListPaginationData.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(approveUpgradeListPaginationData);
		return ResponseEntity.ok(encryptProcessResponse);
			 
	}


	@RequestMapping(value = "/approveTir", method = RequestMethod.POST)
	public ResponseEntity<?> approveTir(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> approveTir(@RequestBody UpgradeTierReqRes upgradeTierReqRes)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UpgradeTierReqRes upgradeTierReqRes = new ObjectMapper().readValue(decryptPayloadReq, UpgradeTierReqRes.class);
			
			upgradeTierReqRes.setStrRejectedReason("");
			upgradeTierReqRes.setStrReqStatus("approved");
			upgradeTierReqRes.setStrResDateTime(Utils.getCurrentDate());
			upgradeTierReqRes.setStrRejectedReason("");
			
			upgradeTierReqResService.updateUpgradeRequest(upgradeTierReqRes);
			
			CustomerIdCreation customerIdCreation = new CustomerIdCreation();
			customerIdCreation.setStrCustId(upgradeTierReqRes.getStrCustId());
			customerIdCreation.setStrActiveTier(upgradeTierReqRes.getStrTierType());
			customerIdCreation.setStrActiveTierDate(Utils.getCurrentDate());
			customerIdCreation.setStrActiveTierTime(Utils.getFormattedCurrentTime());			
			
			if ("tier2".equalsIgnoreCase(upgradeTierReqRes.getStrTierType())) 
			{
				customerIdCreation.setStrTier2Date(Utils.getCurrentDate());
				customerIdCreation.setStrTier2Time(Utils.getFormattedCurrentTime());
				
				customerIdCreation.setStrTier2Status("A");
			}
			else if ("tier3".equalsIgnoreCase(upgradeTierReqRes.getStrTierType())) 
			{
				customerIdCreation.setStrTier3Date(Utils.getCurrentDate());
				customerIdCreation.setStrTier3Time(Utils.getFormattedCurrentTime());
				
				customerIdCreation.setStrTier3Status("A");
			}
			
			customerIDCreationService.updateCustomerAccountDetailsBasedOnParameter(customerIdCreation);
			
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("approved");
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/rejectTir", method = RequestMethod.POST)
	public ResponseEntity<?> rejectTir(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> rejectTir(@RequestBody UpgradeTierReqRes upgradeTierReqRes)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UpgradeTierReqRes upgradeTierReqRes = new ObjectMapper().readValue(decryptPayloadReq, UpgradeTierReqRes.class);
			
			upgradeTierReqRes.setStrReqStatus("rejected");
			upgradeTierReqRes.setStrResDateTime(Utils.getCurrentDate());
			
			upgradeTierReqResService.updateUpgradeRequest(upgradeTierReqRes);
			
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("rejected");
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}

	
}
