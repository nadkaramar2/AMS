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
import ams.cms.model.MccWiseInterestModel;
import ams.cms.services.MccWiseInterestService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/mcc-wise-interest")
public class MccWiseInterestController 
{
	@Autowired
	MccWiseInterestService mccWiseInterestService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccounts(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createInstanceAccounts(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);

			mccWiseInterestModel = mccWiseInterestService.saveMccWiseInterest(mccWiseInterestModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccWiseInterestModel);
		    return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getMccWiseInterest", method = RequestMethod.POST)
	public ResponseEntity<?> getMccWiseInterest(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMccWiseInterest(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);

			List<MccWiseInterestModel> mccWiseInterestModels = mccWiseInterestService.getMccWiseInterest(mccWiseInterestModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccWiseInterestModels);
		    return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	//Added by Pankaj P for validate values in Table - Start
	@RequestMapping(value = "/validateMccWiseInterst", method = RequestMethod.POST)
	public ResponseEntity<?> validateMccWiseInterst(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> validateMccWiseInterst(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);

			Boolean mccWiseInterestModels = mccWiseInterestService.validateMccWiseInterst(mccWiseInterestModel);
			System.out.println("mccWiseInterestModels:::"+mccWiseInterestModels);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccWiseInterestModels);
		    return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);

	}
	//Added by Pankaj P for validate values in Table - End
	  
	
	//Added by Abhishek T for view Mcc_wise_interest table-start
	@RequestMapping(value = "/getMccWiseInterestView", method = RequestMethod.POST)
	public ResponseEntity<?> getMccWiseInterestView(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMccWiseInterestView(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);
		
			List<MccWiseInterestModel> mccWiseInterestModels = mccWiseInterestService.getMccWiseInterestView(mccWiseInterestModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccWiseInterestModels);
		    return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	//Added by Abhishek T for view Mcc_wise_interest table-End
	
	//---------------------------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/addInstanceAccounts", method = RequestMethod.POST)
	public ResponseEntity<?> createInstanceAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> createInstanceAccount(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);
		
			Boolean mccWiseInterestModels = mccWiseInterestService.validateMccWiseInterst(mccWiseInterestModel);
			
			if(mccWiseInterestModels)
			{
				mccWiseInterestModel = mccWiseInterestService.saveMccWiseInterest(mccWiseInterestModel);
				if(mccWiseInterestModel != null && mccWiseInterestModel.getStrID() != null)
				{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setMccWiseInterestModel(mccWiseInterestModel);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data Duplicates. ");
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
	}
	
	@RequestMapping(value = "/getMcWiseInterest", method = RequestMethod.POST)
	public ResponseEntity<?> getMcWiseInterest(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMcWiseInterest(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);
		
			List<MccWiseInterestModel> mccWiseInterestModels = mccWiseInterestService.getMccWiseInterest(mccWiseInterestModel);
			if(mccWiseInterestModels != null && mccWiseInterestModels.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setMccWiseInterestModels(mccWiseInterestModels);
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
	}
	//Added by Pankaj P for validate values in Table - Start
	@RequestMapping(value = "/validteMccWiseInterst", method = RequestMethod.POST)
	public ResponseEntity<?> validteMccWiseInterst(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> validteMccWiseInterst(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);
		
			Boolean mccWiseInterestModels = mccWiseInterestService.validateMccWiseInterst(mccWiseInterestModel);
			System.out.println("mccWiseInterestModels:::"+mccWiseInterestModels);
			if(mccWiseInterestModels)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Validated.");
			processWebResponse.setMccWiseInterestValidate(mccWiseInterestModels+"");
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
	}
	//Added by Pankaj P for validate values in Table - End
	  
	
	//Added by Abhishek T for view Mcc_wise_interest table-start
	@RequestMapping(value = "/getMcWiseInterestView", method = RequestMethod.POST)
	public ResponseEntity<?> getMcWiseInterestView(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getMcWiseInterestView(@RequestBody MccWiseInterestModel mccWiseInterestModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);
		
			List<MccWiseInterestModel> mccWiseInterestModels = mccWiseInterestService.getMccWiseInterestView(mccWiseInterestModel);
			if(mccWiseInterestModels != null && mccWiseInterestModels.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setMccWiseInterestModels(mccWiseInterestModels);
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
	}
	
	

//	for pagination
	@RequestMapping(value = "/getMcWiseInterestView/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//	public ResponseEntity<?> getMcWiseInterestViewForPagination(@RequestBody MccWiseInterestModel mccWiseInterestModel,@PathVariable long pageno, @PathVariable long rwcount)
	public ResponseEntity<?> getMcWiseInterestView(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MccWiseInterestModel mccWiseInterestModel = new ObjectMapper().readValue(decryptPayloadReq, MccWiseInterestModel.class);
				//List<MccWiseInterestModel> mccWiseInterestModels = mccWiseInterestService.getMccWiseInterestView(mccWiseInterestModel);
			processWebResponse = mccWiseInterestService.getMccWiseInterestViewPaginationData(mccWiseInterestModel,pageno,rwcount);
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
	
	@RequestMapping(value = "/getMcWiseInterestViewSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTxnReportStatement(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public  ResponseEntity<?> getMcWiseInterestViewSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Insert Request Parameter!"); 
			}
			ProcessWebResponse transactionBatchStatementList = mccWiseInterestService.getMcWiseInterestViewSearch(keyword ,  pageno , rwcount);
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
