package ams.cms.controller;

import java.util.ArrayList;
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
import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.services.MerchantCategoryCodeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/mcc_code")
public class MerchantCategoryCodeMasterController 
{
	@Autowired
	MerchantCategoryCodeMasterService merchantCategoryCodeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addMerchantcode", method = RequestMethod.POST)
	public ResponseEntity<?> addMccode(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addMccode(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			boolean isAlreadyexist = merchantCategoryCodeMasterService.alreadyExists(merchantCategoryCodeMaster);
			if(!isAlreadyexist)
			{
				merchantCategoryCodeMaster =  merchantCategoryCodeMasterService.addMccode(merchantCategoryCodeMaster);
				if (merchantCategoryCodeMaster!=null) 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Added.");
					processWebResponse.setMerchantCategoryCodeMaster(merchantCategoryCodeMaster);
				}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data Already exits.");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}	
	
	
	@RequestMapping(value = "/getAllMccCode", method = RequestMethod.POST)
	public ResponseEntity<?> getAllMccCode(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllMccCode(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		List<MerchantCategoryCodeMaster> mccListData = new ArrayList<>();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			mccListData = merchantCategoryCodeMasterService.getAllListOfMerchantCategoryCode(merchantCategoryCodeMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccListData);
			    return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccListData);
	    return ResponseEntity.ok(encryptProcessResponse);
	}	
	
	@RequestMapping(value = "/getAlMccCode", method = RequestMethod.POST)
	public ResponseEntity<?> getAlMccCode(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAlMccCode(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getAllListOfMerchantCategoryCode(merchantCategoryCodeMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMccListData(mccListData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getAccountInfoListByParticipantId::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}	
	
	@RequestMapping(value = "/getUnSelectedAllMCC", method = RequestMethod.POST)
	public ResponseEntity<?> getUnSelectedAllMCC(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getUnSelectedAllMCC(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getUnSelectedMccAndDescrList(merchantCategoryCodeMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccListData);
			    return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getUnSelectedAllMCC::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//this is in use in frontend -discarded for pagination
	@RequestMapping(value = "/getUnSelectedallMCC", method = RequestMethod.POST)
	public ResponseEntity<?> getUnSelectedallMCC(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getUnSelectedallMCC(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getUnSelectedMccAndDescrList(merchantCategoryCodeMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMccListData(mccListData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getUnSelectedAllMCC::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//aded by ankit
	@RequestMapping(value = "/getUnSelectedallMCC/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getUnSelectedallMCC(HttpServletRequest request, @RequestBody PayloadRequest req,
			@PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getUnSelectedallMCCPaginationData(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster,
//			@PathVariable long pageno, @PathVariable long rwcount)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);
			
			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getUnSelectedMccAndDescrListPaginationData(merchantCategoryCodeMaster,pageno,rwcount);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMccListData(mccListData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getUnSelectedAllMCC::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getSelectedMCCList", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectedMCCList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectedMCCList(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getSelectedMccAndDescrList(merchantCategoryCodeMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(mccListData);
			    return ResponseEntity.ok(encryptProcessResponse);
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getSelectedMCCList::"+e);
			
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getSelectMCCList", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectMCCList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getSelectMCCList(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MerchantCategoryCodeMaster merchantCategoryCodeMaster = new ObjectMapper().readValue(decryptPayloadReq, MerchantCategoryCodeMaster.class);

			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getSelectedMccAndDescrList(merchantCategoryCodeMaster);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMccListData(mccListData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getSelectedMCCList::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//created for pagination
	@RequestMapping(value = "/getSelectMCCList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getSelectMCCListPaginationData(@RequestBody MerchantCategoryCodeMaster merchantCategoryCodeMaster
			,@PathVariable long pageno, @PathVariable long rwcount)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<MerchantCategoryCodeMaster> mccListData = merchantCategoryCodeMasterService.getSelectedMccAndDescrListPaginationData(merchantCategoryCodeMaster,pageno,rwcount);
			if (mccListData!=null && mccListData.size() > 0) 
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setMccListData(mccListData);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			System.out.println("Exception in getSelectedMCCList::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getUnSelectedallMccSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public  ResponseEntity<?> getUnSelectedallMccSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Check Insert Parameter!"); 
			}
			ProcessWebResponse transactionBatchStatementList = merchantCategoryCodeMasterService.getUnSelectedallMccSearch(keyword ,  pageno , rwcount);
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
