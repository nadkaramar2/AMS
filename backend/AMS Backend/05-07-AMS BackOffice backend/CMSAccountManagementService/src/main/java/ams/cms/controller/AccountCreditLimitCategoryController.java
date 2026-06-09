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

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreditLimitCategory;
import ams.cms.services.AccountCreditLimitCategoryService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/credit_limit")
public class AccountCreditLimitCategoryController 
{
	@Autowired
	AccountCreditLimitCategoryService accountCreditLimitCategoryService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> saveAccountCreditLimitCategory(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> saveAccountCreditLimitCategory(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			accountCreditLimitCategory = accountCreditLimitCategoryService.saveAccountCreditLimitCategory(accountCreditLimitCategory);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountCreditLimitCategory);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addcreditAccount", method = RequestMethod.POST)
	public ResponseEntity<?> saveAccountCreditLimitCategry(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> saveAccountCreditLimitCategry(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			accountCreditLimitCategory = accountCreditLimitCategoryService.saveAccountCreditLimitCategory(accountCreditLimitCategory);
			if(accountCreditLimitCategory != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
			processWebResponse.setAccountCreditLimitCategory(accountCreditLimitCategory);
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
	
	
	
	@RequestMapping(value = "/getCreditLimitListByParticipantWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAcccountTypeListByParticipantWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getAcccountTypeListByParticipantWise(@RequestBody String participantId)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			String participantId = new ObjectMapper().readValue(decryptPayloadReq, String.class);
			List<AccountCreditLimitCategory> accountCreditLimitCategoriesList = accountCreditLimitCategoryService.getAccountCreditLimitCategoriesListByParticipantWise(participantId);
			if (accountCreditLimitCategoriesList!=null && accountCreditLimitCategoriesList.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountCreditLimitCategoriesList);
				return ResponseEntity.ok(encryptProcessResponse);
			}		
		} 
		catch (Exception e) 
		{
			
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//discarded for pagination 
	@RequestMapping(value = "/getCreditLimitListByParticpantWise", method = RequestMethod.POST)
	public ResponseEntity<?> getAcccountTypeListByParticpantWise(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getAcccountTypeListByParticpantWise(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			List<AccountCreditLimitCategory> accountCreditLimitCategoriesList = accountCreditLimitCategoryService.getAccountCreditLimitCategoriesListByParticipantWise(accountCreditLimitCategory.getStrParticipantId());
			if (accountCreditLimitCategoriesList!=null && accountCreditLimitCategoriesList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountCreditLimitCategoriesList(accountCreditLimitCategoriesList);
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
	
	//new one for Pagination
	@RequestMapping(value = "/getCreditLimitListByParticpantWise/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAcccountTypeListByParticpantWisePaginationData(HttpServletRequest request, @RequestBody PayloadRequest req 
			,@PathVariable long pageno, @PathVariable long rwcount)
	//public ResponseEntity<?> getAcccountTypeListByParticpantWisePaginationData(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory
			//,@PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			List<AccountCreditLimitCategory> accountCreditLimitCategoriesList = accountCreditLimitCategoryService.getAccountCreditLimitCategoriesListByParticipantWisePaginationData(
					accountCreditLimitCategory.getStrParticipantId(), pageno , rwcount);
			if (accountCreditLimitCategoriesList!=null && accountCreditLimitCategoriesList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountCreditLimitCategoriesList(accountCreditLimitCategoriesList);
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
	
	
	@RequestMapping(value = "/getAccountCreditLimitCategoryObj", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountCreditLimitCategoryObj(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getAccountCreditLimitCategoryObj(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			AccountCreditLimitCategory accCreditLimitCategory = accountCreditLimitCategoryService.getAccountCreditLimitCategoryObj(accountCreditLimitCategory);
			if (accCreditLimitCategory!=null )
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accCreditLimitCategory);
				return ResponseEntity.ok(encryptProcessResponse);			
			}		
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);			
	}
	
	@RequestMapping(value = "/getAccountCreditLimitCategryObj", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountCreditLimitCategryObj(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> getAccountCreditLimitCategryObj(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			AccountCreditLimitCategory accCreditLimitCategory = accountCreditLimitCategoryService.getAccountCreditLimitCategoryObj(accountCreditLimitCategory);
			if (accCreditLimitCategory!=null )
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAccountCreditLimitCategory(accountCreditLimitCategory);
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
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);			
	}
	
	@RequestMapping(value = "/isCreditTypExist", method = RequestMethod.POST)
	public ResponseEntity<?> isCreditTypeAlredyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> isCreditTypeAlredyExist(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		Boolean isCreditTypeExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			isCreditTypeExist = accountCreditLimitCategoryService.isCreditTypeAlreadyExist(accountCreditLimitCategory);
			if(isCreditTypeExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsCreditTypeExist(String.valueOf(isCreditTypeExist));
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
	
	@RequestMapping(value = "/isCreditTypeExist", method = RequestMethod.POST)
	public ResponseEntity<?> isCreditTypeAlreadyExist(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> isCreditTypeAlreadyExist(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		Boolean isCreditTypeExist = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			isCreditTypeExist = accountCreditLimitCategoryService.isCreditTypeAlreadyExist(accountCreditLimitCategory);
			return ResponseEntity.ok(isCreditTypeExist);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isCreditTypeExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isCreditTypeExst", method = RequestMethod.POST)
	public ResponseEntity<?> isCreditTypeAlreadyExst(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> isCreditTypeAlreadyExst(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		Boolean isCreditTypeExist = false;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			isCreditTypeExist = accountCreditLimitCategoryService.isCreditTypeAlreadyExist(accountCreditLimitCategory);
			if(isCreditTypeExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsCreditTypeExist(String.valueOf(isCreditTypeExist));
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
	
	@RequestMapping(value = "/updateCreditTypeCategoryLimit", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> updateAccountTypeCategoryInfo(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			int count = this.accountCreditLimitCategoryService.updateAccountTypeCategoryInfo(accountCreditLimitCategory);
			result = new Integer(count);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			System.out.println("Exception in updateCrdeitLimitCategoryBasedON Type ::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/updateCrditTypeCategoryLimit", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccountTypeCategoryInfrm(HttpServletRequest request, @RequestBody PayloadRequest req) 
	//public ResponseEntity<?> updateAccountTypeCategoryInfrm(@RequestBody AccountCreditLimitCategory accountCreditLimitCategory)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountCreditLimitCategory accountCreditLimitCategory = new ObjectMapper().readValue(decryptPayloadReq, AccountCreditLimitCategory.class);
			
			int count = this.accountCreditLimitCategoryService.updateAccountTypeCategoryInfo(accountCreditLimitCategory);
			result = new Integer(count);
			if(result > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Updated.");
			processWebResponse.setResult(Integer.toString(result));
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
			System.out.println("Exception in updateCrdeitLimitCategoryBasedON Type ::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
}
