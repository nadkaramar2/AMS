package ams.cms.api.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardResponse;
import ams.cms.api.service.DashboardService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountStatement;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountStatementService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.services.TransactionTypeService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/dashboard")
public class DashBoardController 
{
	@Autowired
	AccountStatementService accountStatementService;
	
	@Autowired
	TransactionTypeService transactionTypeService;
	
	@Autowired
	AccountTranMasterService accountTranMasterService;
	
	@Autowired 
	AccountMasterService accountMasterService;
	
	@Autowired
	DashboardService dashboardService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	
		//added by ankit - for dashboard -
		@RequestMapping(value = "/getTotalAccounts", method = RequestMethod.POST)
		//public ResponseEntity<?> getTotalAccoutData(@RequestBody AccountCreation accountCreation)
		public ResponseEntity<?> getTotalAccoutData(@RequestBody PayloadRequest req)
		{
			
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				AccountCreation accountCreation = new ObjectMapper().readValue(decryptPayloadReq, AccountCreation.class);
				
				processWebResponse = accountMasterService.getTotalAccountCountNew(accountCreation);
				
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
				return ResponseEntity.ok(encryptProcessResponse);
			}
			catch (Exception e) {
				e.printStackTrace();
				processWebResponse.setMessage("Internal Server Error!");
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Error");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		//added by ankit - for dashboard -
	
	
	@PostMapping(value = "/getTransactionData")
	//private ResponseEntity<?> getTransactionCount(@RequestBody AccountStatement accountStatement)
	public ResponseEntity<?> getTransactionCount(@RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountStatement accountStatement = new ObjectMapper().readValue(decryptPayloadReq, AccountStatement.class);
			
			ProcessWebResponse totalTxnCountAndAmount = accountStatementService.getTotalTxnCountAndAmount(accountStatement);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(totalTxnCountAndAmount);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@PostMapping(value = "/getDeclinedTransactionCode") 
	public ResponseEntity<?> getDeclinedTransactionsByResponseCode(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getDeclinedTransactionsByResponseCode(@RequestBody DashboardRequest dashboardRequest)
	{
		
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
			
			DashboardResponse declinedTransactionsByResponseCode = accountTranMasterService.getDeclinedTransactionsByResponseCode(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(declinedTransactionsByResponseCode);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	

	@PostMapping(value = "/getTransactingTransactionTypes")
	public ResponseEntity<?> getTransactingTransactionTypes(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getTransactingTransactionTypes(@RequestBody DashboardRequest dashboardRequest)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
			
			ProcessWebResponse transactingTransactionTypes = transactionTypeService.getTransactingTransactionTypes(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactingTransactionTypes);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

	@PostMapping(value = "/getNonTransactingTransactionTypes")
	public ResponseEntity<?> getNonTransactingTransactionTypes(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getNonTransactingTransactionTypes(@RequestBody DashboardRequest dashboardRequest)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
			
			ProcessWebResponse totalTxnCountAndAmount = transactionTypeService.getNonTransactingTransactionTypes(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(totalTxnCountAndAmount);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@PostMapping(value = "/getTransactionType")
	public ResponseEntity<?> getTransactionType(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getTransactionType(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
		DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
		
		DashboardResponse transactionType = transactionTypeService.getTransactionType(dashboardRequest);
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactionType);
		return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

	//created new 
	@PostMapping(value = "/getPoolAndControlAccountBalance")
	public ResponseEntity<?> getPoolAccountBalance(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getPoolAccountBalance(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
			
			DashboardResponse controlAndPoolAccountBalance = transactionTypeService.getControlAndPoolAccountBalance(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(controlAndPoolAccountBalance);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	//created new 
	
	@PostMapping(value = "/getTransactionData/v2")
	public ResponseEntity<?> getTransactionDashboardData(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getTransactionDashboardData(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse totalTxnCountAndAmount = dashboardService.getTransactionDashboardData(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(totalTxnCountAndAmount);
			
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	//created new
	
	
	@PostMapping(value = "/getTransactingTransactionTypes/v2old")
	public ResponseEntity<?> getTransactingTransactionTypesNew(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getTransactingTransactionTypesNew(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse transactingTransactionTypesV2 = dashboardService.getTransactingTransactionTypesV2(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactingTransactionTypesV2);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@PostMapping(value = "/getNonTransactingTransactionTypes/v2")
	public ResponseEntity<?> getNonTransactingTransactionTypesV2(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getNonTransactingTransactionTypesV2(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse nonTransactingTransactiontypesV2 = dashboardService.getNonTransactingTransactiontypesV2(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(nonTransactingTransactiontypesV2);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@PostMapping(value = "/getDeclinedTransactionCode/v2")
	public ResponseEntity<?> getDeclinedTransactionsByResponseCodeV2(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getDeclinedTransactionsByResponseCodeV2(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse declinedTransactionsByResponseCode = dashboardService.getDeclinedTransactionsByResponseCodeV2(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(declinedTransactionsByResponseCode);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@PostMapping(value = "/getTransactingTransactionTypes/v2old1") //previously V3
	public ResponseEntity<?> getTransactingTransactionTypesV3(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getTransactingTransactionTypesV3(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse transactingTransactionTypesV2 = dashboardService.getTransactingTransactionTypesV3(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactingTransactionTypesV2);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//new Api for trnsaction types [changed the componenet]
	
	@PostMapping(value = "/getTransactingTransactionTypes/v2") //previously V4
	public ResponseEntity<?> getTransactingTransactionTypesV4(@RequestBody PayloadRequest req)
	//private ResponseEntity<?> getTransactingTransactionTypesV4(@RequestBody DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse transactingTransactionTypesV2 = dashboardService.getTransactingTransactionTypesV4(dashboardRequest);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactingTransactionTypesV2);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			dashboardResponse.setMessage("Internal Server Error!");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");	
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
		@PostMapping(value = "/getTransferInAndOut") //previously V4
		//private ResponseEntity<?> getTransferInAndOut(@RequestBody DashboardRequest dashboardRequest)
		public ResponseEntity<?> getTransferInAndOut(@RequestBody PayloadRequest req)
		{
			
			DashboardResponse dashboardResponse = new DashboardResponse();
			try 
			{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
				
			DashboardResponse transactingTransactionTypesV2 = dashboardService.getTranferInAndOutData(dashboardRequest);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactingTransactionTypesV2);
			return ResponseEntity.ok(encryptProcessResponse);
			
			}catch(Exception e)
			{
				dashboardResponse.setMessage("Internal Server Error!");
				dashboardResponse.setCode("E0000");
				dashboardResponse.setStatus("Error");	
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		
		@RequestMapping(value = "/graph/getTotalAccounts", method = RequestMethod.GET)
		public ResponseEntity<?> getTotalAccoutDataForGraph(
				@RequestParam(required = false) String fromDate,
				@RequestParam(required = false) String toDate
				)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try 
			{
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setFromDate(fromDate);
				accountCreation.setToDate(toDate);
				List<DashboardResponse> totalAccountCountNewForGraph = accountMasterService.getTotalAccountCountNewForGraph(accountCreation);
				
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(totalAccountCountNewForGraph);
				return ResponseEntity.ok(encryptProcessResponse);
			}
			catch (Exception e) {
				processWebResponse.setMessage("Internal Server Error!");
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Error");
			}
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		//added by ankit - for dashboard -
		
		//created new
		@PostMapping(value = "/getTransactionData/v3")
		public ResponseEntity<?> getTransactionDashboardDataV3(@RequestBody PayloadRequest req)
		//private ResponseEntity<?> getTransactionDashboardDataV3(@RequestBody DashboardRequest dashboardRequest)
		{
			DashboardResponse dashboardResponse = new DashboardResponse();
			try 
			{
				String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
				DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
				DashboardResponse totalTxnCountAndAmount = dashboardService.getTransactionDashboardDataV3(dashboardRequest);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(totalTxnCountAndAmount);
				return ResponseEntity.ok(encryptProcessResponse);
			}
			catch(Exception e)
			{
				dashboardResponse.setMessage("Internal Server Error!");
				dashboardResponse.setCode("E0000");
				dashboardResponse.setStatus("Error");	
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
			return ResponseEntity.ok(encryptProcessResponse);
			
		}
		//created new
		
		//created new
		@PostMapping(value = "/getTransactionTallyStaus")
		//private ResponseEntity<?> getTallyStatusByData(@RequestBody DashboardRequest dashboardRequest)
		public ResponseEntity<?> getTallyStatusByData(@RequestBody PayloadRequest req)
		{
			DashboardResponse dashboardResponse = new DashboardResponse();
			try 
			{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			DashboardRequest dashboardRequest = new ObjectMapper().readValue(decryptPayloadReq, DashboardRequest.class);
				
			DashboardResponse tallyStatusByData = dashboardService.getTallyStatusByData(dashboardRequest);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(tallyStatusByData);
			return ResponseEntity.ok(encryptProcessResponse);
			}
			catch(Exception e)
			{
				dashboardResponse.setMessage("Internal Server Error!");
				dashboardResponse.setCode("E0000");
				dashboardResponse.setStatus("Error");	
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(dashboardResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		//created new
		
		@RequestMapping(value = "/graph/getTransactionTallyStaus", method = RequestMethod.GET)
		public ResponseEntity<?> getTransactionTallyStausForGraph(
				@RequestParam(required = false) String fromDate,
				@RequestParam(required = false) String toDate
				)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse();
			try 
			{
				DashboardRequest dashboardRequest = new DashboardRequest();
				dashboardRequest.setFromDate(fromDate);
				dashboardRequest.setToDate(toDate);
				
				List<DashboardResponse> tallyStatusByDateForGraph = dashboardService.getTallyStatusByDateForGraph(dashboardRequest);
				//return ResponseEntity.ok(tallyStatusByDateForGraph);
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(tallyStatusByDateForGraph);
				return ResponseEntity.ok(encryptProcessResponse);
			}
			catch (Exception e) {
				processWebResponse.setMessage("Internal Server Error!");
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Error");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		
		
}
