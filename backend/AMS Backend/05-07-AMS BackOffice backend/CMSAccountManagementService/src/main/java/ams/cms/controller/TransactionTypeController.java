package ams.cms.controller;


import java.util.List;
import java.util.Map;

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
import ams.cms.model.TransactionTypeModel;
import ams.cms.services.TransactionTypeService;
import ams.cms.util.ProcessWebResponse;


@RestController
@RequestMapping("/transaction_type_master")
public class TransactionTypeController
{
	@Autowired
	TransactionTypeService  transactionTypeService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/saveTxnTypeCreationData", method = RequestMethod.POST)
	public ResponseEntity<?> saveTxnTypeCreationData(@RequestBody TransactionTypeModel transactionTypeModel) 
	{
	   	String result = null;
	   	try 
			{
		//		TransactionTypeModel txnTypeMaster =  transactionTypeService.addTransactionTypelist(transactionTypeModel);
		//		return ResponseEntity.ok(txnTypeMaster);
			} 
		
			catch (Exception e) {
				System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
				e.printStackTrace();
			}
	   	EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(result);
	     
	}
	
	//This Changes for Stagging Transaction Type Entry---SagarKhawse [start]
	@RequestMapping(value = "/saveTxnTypeCreationdata", method = RequestMethod.POST)
	//public ResponseEntity<?> saveTxnTypeCreationdata(@RequestBody TransactionTypeModel transactionTypeModel) 
	public ResponseEntity<?> saveTxnTypeCreationdata(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try {
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
		    boolean isProcessTypeExist = transactionTypeService.isProcessCodeAlreadyExist(transactionTypeModel);
		    boolean isTransactionTypeAlreadyExist = transactionTypeService.isTransactionTypeAlreadyExist(transactionTypeModel);
		    		    
		    if (isProcessTypeExist) 
		    {
		        processWebResponse.setCode("E0001");
		        processWebResponse.setStatus("Failed");
		        processWebResponse.setMessage("Duplicate Entry: Process Type Already Exists");
		    }
		    else if(isTransactionTypeAlreadyExist)
	    	{
		    	processWebResponse.setCode("E0001");
		        processWebResponse.setStatus("Failed");
		        processWebResponse.setMessage("Duplicate Entry: Transaction Type Already Exists");
	    	}
		    else 
		    {
		        String glAccountyp = transactionTypeModel.getStrGLAccountType();
		        if (glAccountyp != null && glAccountyp.length() > 0) 
		        {
		            String[] glAccountypArray = glAccountyp.split("-");
		            if (glAccountypArray.length > 1) 
		            {
		                transactionTypeModel.setStrGLAccountType(glAccountypArray[0]);
		                transactionTypeModel.setStrGLAccountNo(glAccountypArray[1]);
		            }
		        }
		        
		        int addTransactionTypelist = transactionTypeService.addTransactionTypelist(transactionTypeModel);
		        if (addTransactionTypelist > 0) 
		        {
		            processWebResponse.setCode("S0000");
		            processWebResponse.setStatus("Success");
		            processWebResponse.setMessage("Successfully Added.");
		        } else 
		        {
		            processWebResponse.setCode("E0000");
		            processWebResponse.setStatus("Failed");
		            processWebResponse.setMessage("Data Could Not be Saved");
		        }
		    }
		    
		}catch (Exception e) {
		    processWebResponse.setCode("E0000");
		    processWebResponse.setStatus("Failed");
		    processWebResponse.setMessage("Internal Server Error");
		    e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}
	//This Changes for Stagging Transaction Type Entry---SagarKhawse [End]
	
	//This Changes for Stagging Transaction Type Entry [END]
	
	@RequestMapping(value = "/getTransactionTypeModelData", method = RequestMethod.POST)
	//public ResponseEntity<?> getTxnTypeCreationData(@RequestBody TransactionTypeModel transactionTypeModel) 
	public ResponseEntity<?> getTxnTypeCreationData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
			List<TransactionTypeModel> txnTypeMaster =  transactionTypeService.getTransactionTypeData(transactionTypeModel);
			if(txnTypeMaster != null && txnTypeMaster.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setTxnReportlist(txnTypeMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Fetched ");
			}
		} 
		catch (Exception e) 
		{
			System.out.println("TransactionTypeController.getTxnTypeCreationData()"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processWebResponse);
	}
	
	
	//Added by prashant Tayde -31 Aug 2023
	
	@RequestMapping(value = "/isTransactionTypeAlreadyExist", method = RequestMethod.POST)
//	public ResponseEntity<?> isTransactionTypeAlreadyExist(@RequestBody TransactionTypeModel transactionTypeModel)
	
	public ResponseEntity<?> isTransactionTypeAlreadyExist(HttpServletRequest request, @RequestBody PayloadRequest req)

	{

        ProcessWebResponse processWebResponse = new ProcessWebResponse();
		boolean isTransactionTypeAlreadyExist = false;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
			isTransactionTypeAlreadyExist = transactionTypeService.isTransactionTypeAlreadyExist(transactionTypeModel);			
			return ResponseEntity.ok(isTransactionTypeAlreadyExist);  
		}
		catch (Exception e)
		{
	//		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isTransactionTypeAlreadyExist);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(isTransactionTypeAlreadyExist);
	}
	
	//Added by prashant Tayde -31 Aug 2023
	@RequestMapping(value = "/isGLAccountTypeExist", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountTypeExist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountTypeExist(@RequestBody TransactionTypeModel transactionTypeModel)
	{
		boolean isGLAccountTypeExist = false;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
			isGLAccountTypeExist = transactionTypeService.isGLAccountTypeExist(transactionTypeModel);			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountTypeExist);
	  		return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(isGLAccountTypeExist);  
		}
		catch (Exception e)
		{
		//	amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountTypeExist);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(isGLAccountTypeExist);
	}
	
	@RequestMapping(value = "/getTransactionTypeModelData/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnTypeCreationDataPagination(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
//	public ResponseEntity<?> getTxnTypeCreationDataPagination(@RequestBody TransactionTypeModel transactionTypeModel ,@PathVariable String pageno, @PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse =  new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
			processWebResponse =  transactionTypeService.getTxnTypeCreationDataPagination(transactionTypeModel,pageno,rwcount);
				
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - Start.
	
	@RequestMapping(value = "/updateTxnTypeCreationdata", method = RequestMethod.POST)
	//public ResponseEntity<?> updateTxnTypeCreationdata(@RequestBody TransactionTypeModel transactionTypeModel) 
	public ResponseEntity<?> updateTxnTypeCreationdata(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{

			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
	
				int updateCount = transactionTypeService.updateTranMasterFields(transactionTypeModel);
				
				if(updateCount > 0)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Tran Type Successfully updated.");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Tran Type updation failed");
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
		//return ResponseEntity.ok(processWebResponse);
	}
	
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - End.
	
	// Added by Pramod Shirke to Get tran type master data on 02-01-2024 - Start.
	
	@RequestMapping(value = "/getTxnTypeData", method = RequestMethod.POST)
	//public ResponseEntity<?> getTxnTypeData(@RequestBody TransactionTypeModel transactionTypeModel)
	
	public ResponseEntity<?> getTxnTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TransactionTypeModel transactionTypeModel = new ObjectMapper().readValue(decryptPayloadReq, TransactionTypeModel.class);
			
				TransactionTypeModel tranModelData = transactionTypeService.getTransactionTypeMasterDetailData(transactionTypeModel);
				System.out.println(tranModelData);
				
				if(tranModelData != null)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Tran type Fetch Successfully!");
					processWebResponse.setTransactionTypeModelData(tranModelData);
					
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Tran type not found");
				}	
		}
		catch (Exception e) 
		{
			System.out.println("Exception in getAccountTxnLimitBasedOnParam::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}	
	// Added by Pramod Shirke to Get tran type master data on 02-01-2024 - End.
	
	@RequestMapping(value = "/hello-world" , method = RequestMethod.POST )
	public ResponseEntity<?> sayHellotoWorld(@RequestBody TransactionTypeModel transactionTypeModel)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("hello AMS !");
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processWebResponse);
	}

	@RequestMapping(value = "/getTransactionTypeSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTransactionTypeSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public  ResponseEntity<?> getTransactionTypeSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Check Insert Parameter"); 
			}
			ProcessWebResponse transactionBatchStatementList = transactionTypeService.getTransactionTypeSearch(keyword,pageno,rwcount);
			//return ResponseEntity.ok(transactionBatchStatementList);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(transactionBatchStatementList);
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
