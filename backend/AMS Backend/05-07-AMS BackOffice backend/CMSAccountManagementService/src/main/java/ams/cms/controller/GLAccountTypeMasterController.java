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

import ams.cms.config.TransactionConfig;
import ams.cms.constants.TransactionType;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.services.GLAccountTypeMasterService;
import ams.cms.txn.handler.GLTransactionHandler;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/gl-account-type")
public class GLAccountTypeMasterController 
{
	@Autowired
	GLAccountTypeMasterService glAccountTypeMasterService;
	
	@Autowired
	GLTransactionHandler glTransactionHandler;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getGLAccountTypeList", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcccountTypeListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAcccountTypeListData(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);

			List<GLAccountTypeMaster> glAccountTypeMastersList = glAccountTypeMasterService.getGLAccountTypesList(glAccountTypeMaster);
			if (glAccountTypeMastersList!=null && glAccountTypeMastersList.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountTypeMastersList);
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
	@RequestMapping(value = "/get-glaccount-closing-bal", method = RequestMethod.POST)
	public ResponseEntity<?> getClosingBalanceOfGlAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getClosingBalanceOfGlAccount(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);

			
			result = glAccountTypeMasterService.getClosingBalanceOfGlAccount(glAccountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/update-glaccount-type-details", method = RequestMethod.POST)
	public ResponseEntity<?> updateGLAccountTypeDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateGLAccountTypeDetails(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		Integer result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);

			result = glAccountTypeMasterService.updateGLAccountTypeDetails(glAccountTypeMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}

	
	@RequestMapping(value = "/getGlAccountTypedata", method = RequestMethod.POST)
	public ResponseEntity<?> GetGlAccountTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> GetGlAccountTypeData(@RequestBody GLAccountTypeMaster glAccountviewModel)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountviewModel = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);

			List<GLAccountTypeMaster>glAccountviewModels = glAccountTypeMasterService.GLAccountcreationView(glAccountviewModel);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountviewModels);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	@RequestMapping(value = "/getGlAccountTypeData", method = RequestMethod.POST)
	public ResponseEntity<?> GetGlAccountTypedata(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> GetGlAccountTypedata(@RequestBody GLAccountTypeMaster glAccountviewModel)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountviewModel = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);

			List<GLAccountTypeMaster>glAccountviewModels = glAccountTypeMasterService.GLAccountcreationView(glAccountviewModel);
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setGlAccountviewModels(glAccountviewModels);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	//for pagination
	
	@RequestMapping(value = "/getGlAccountTypeData/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	//public ResponseEntity<?> GetGlAccountTypedataPagination(@RequestBody GLAccountTypeMaster glAccountviewModel,@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processWebResponse =  new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountviewModel = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
			
			processWebResponse =  glAccountTypeMasterService.GLAccountcreationViewDataPagination(glAccountviewModel,pageno,rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/addGLAccountEntry", method = RequestMethod.POST)
	public ResponseEntity<?> addGLAccountEntry(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addGLAccountEntry(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
			
			glAccountTypeMaster.setUserAccountType(glAccountTypeMaster.getUserAccountType());
			glAccountTypeMaster.setStrGLAccountType("CLB");
			
			glAccountTypeMaster.setTranType("DPT");
			glAccountTypeMaster.setStrGLAccountDescription(TransactionType.LOAD_BAL);
			
			TransactionConfig transactionConfig = new TransactionConfig();
			transactionConfig.setTxnAmount(glAccountTypeMaster.getTxnAmount());
			transactionConfig.setGlAccountTypeMaster(glAccountTypeMaster);
			
			glTransactionHandler.addAndUpdateGLAccount(transactionConfig);
			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject("success");
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	// Added by pankaj pawar for charts of accounts menu [Start]
	@RequestMapping(value = "/getGLAccountList", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcccountListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAcccountListData(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster> glAccountMastersList = glAccountTypeMasterService.getGLAccountList(glAccountTypeMaster);
			if (glAccountMastersList!=null && glAccountMastersList.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountMastersList);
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
	// Added by pankaj pawar for charts of accounts menu [End]
	
	//created by ankit -start-
	//GL ACCOUNT TYPE LIST ALLOWED BY THIRD PARTY created by ankit
	@RequestMapping(value = "/getThirdPartyAllowGLAccountTypeList", method = RequestMethod.GET)
	public ResponseEntity<?> getGLAcccountTypeListThirdPartyAllow()
	{
		try 
		{
			List<GLAccountTypeMaster> glAccountTypesListThirdPartyAllow = glAccountTypeMasterService.getGLAccountTypesListThirdPartyAllow();
			if (glAccountTypesListThirdPartyAllow!=null && glAccountTypesListThirdPartyAllow.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountTypesListThirdPartyAllow);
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
	//GL ACCOUNT TYPE LIST ALLOWED BY THIRD PARTY
	
	@RequestMapping(value = "/getGLAccountData", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcccountTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAcccountTypeData(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster> glAccountTypesListThirdPartyAllow = glAccountTypeMasterService.getDataOfGLAccount(glAccountTypeMaster);
			if (glAccountTypesListThirdPartyAllow!=null && glAccountTypesListThirdPartyAllow.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountTypesListThirdPartyAllow);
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
	
	@RequestMapping(value = "/getGLDescription", method = RequestMethod.POST)
	public ResponseEntity<?> getGLDescription(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLDescription(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster> glDescription = glAccountTypeMasterService.getGLDescription(glAccountTypeMaster);
			if (glDescription!=null && glDescription.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glDescription);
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
	//created by ankit -end-
	
	//----------------------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/getGLAccountTypList", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcccountTypListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAcccountTypListData(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster> glAccountTypeMastersList = glAccountTypeMasterService.getGLAccountTypesList(glAccountTypeMaster);
			if (glAccountTypeMastersList!=null && glAccountTypeMastersList.size() > 0)
			{		
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountviewModels(glAccountTypeMastersList);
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
	@RequestMapping(value = "/get-glaccount-closng-bal", method = RequestMethod.POST)
	public ResponseEntity<?> getClosngBalanceOfGlAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getClosngBalanceOfGlAccount(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			result = glAccountTypeMasterService.getClosingBalanceOfGlAccount(glAccountTypeMaster);
			if(result !=  null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setResult(result);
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
	
	@RequestMapping(value = "/update-glacount-type-details", method = RequestMethod.POST)
	public ResponseEntity<?> updateGLAcountTypeDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateGLAcountTypeDetails(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			result = glAccountTypeMasterService.updateGLAccountTypeDetails(glAccountTypeMaster);
			if(result > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Updated.");
			processWebResponse.setResult(result+"");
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

	
	
	@RequestMapping(value = "/addGLAcountEntry", method = RequestMethod.POST)
	public ResponseEntity<?> addGLAcountEntry(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addGLAcountEntry(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			glAccountTypeMaster.setUserAccountType(glAccountTypeMaster.getUserAccountType());
			glAccountTypeMaster.setStrGLAccountType("CLB");
			
			glAccountTypeMaster.setTranType("DPT");
			glAccountTypeMaster.setStrGLAccountDescription(TransactionType.LOAD_BAL);
			
			TransactionConfig transactionConfig = new TransactionConfig();
			transactionConfig.setTxnAmount(glAccountTypeMaster.getTxnAmount());
			transactionConfig.setGlAccountTypeMaster(glAccountTypeMaster);
			
			glTransactionHandler.addAndUpdateGLAccount(transactionConfig);
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Added.");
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
	// Added by pankaj pawar for charts of accounts menu [Start]
	@RequestMapping(value = "/getGLAcountList", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcountListData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAcountListData(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster> glAccountMastersList = glAccountTypeMasterService.getGLAccountList(glAccountTypeMaster);
			if (glAccountMastersList!=null && glAccountMastersList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountviewModels(glAccountMastersList);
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
	// Added by pankaj pawar for charts of accounts menu [End]
	
	

	//Pagination
	@RequestMapping(value = "/getGLAcountList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcountListData(@RequestBody GLAccountTypeMaster glAccountTypeMaster,@PathVariable String pageno, @PathVariable String rwcount)
	{
		
		ProcessWebResponse processWebResponse =  glAccountTypeMasterService.getGLAccountPaginationList(glAccountTypeMaster,pageno,rwcount);
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
		
	
	
	//created by ankit -start-
	//GL ACCOUNT TYPE LIST ALLOWED BY THIRD PARTY created by ankit
	@RequestMapping(value = "/getThirdPartyAllowGLAcountTypeList", method = RequestMethod.GET)
	public ResponseEntity<?> getGLAccountTypeListThirdPartyAllow()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			List<GLAccountTypeMaster> glAccountTypesListThirdPartyAllow = glAccountTypeMasterService.getGLAccountTypesListThirdPartyAllow();
			if (glAccountTypesListThirdPartyAllow!=null && glAccountTypesListThirdPartyAllow.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountviewModels(glAccountTypesListThirdPartyAllow);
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
	//GL ACCOUNT TYPE LIST ALLOWED BY THIRD PARTY
	
	@RequestMapping(value = "/getGLAcountData", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAcountTypeData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLAcountTypeData(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
				
			List<GLAccountTypeMaster> glAccountTypesListThirdPartyAllow = glAccountTypeMasterService.getDataOfGLAccount(glAccountTypeMaster);
			if (glAccountTypesListThirdPartyAllow!=null && glAccountTypesListThirdPartyAllow.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountviewModels(glAccountTypesListThirdPartyAllow);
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
	
	@RequestMapping(value = "/getGLDescrption", method = RequestMethod.POST)
	public ResponseEntity<?> getGLDescrption(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGLDescrption(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster> glDescription = glAccountTypeMasterService.getGLDescription(glAccountTypeMaster);
			if (glDescription!=null && glDescription.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountviewModels(glDescription);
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
	
	@RequestMapping(value = "/getAccType", method = RequestMethod.POST)
	public ResponseEntity<?> getAccType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccType(@RequestBody GLAccountTypeMaster glAccountTypeMaster)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountTypeMaster glAccountTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountTypeMaster.class);
		
			List<GLAccountTypeMaster>glAccountTypeMasters =glAccountTypeMasterService.getAcctypeglAccType(glAccountTypeMaster);
			if (glAccountTypeMasters!=null && glAccountTypeMasters.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountTypeMasters(glAccountTypeMasters);
			}	
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);

    }
	
  //create API for Chart Account Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/chartAcctSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getChartAccountTxnList(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getChartAccountTxnList(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
	       String keyword = requestBody.get("keyword");
	       if (keyword == null || keyword.isEmpty())
	       {
	           return ResponseEntity.badRequest().body(null); // Return bad request if keyword is missing
	       }
	       processWebResponse = glAccountTypeMasterService.getChartAccountSearchList(keyword,pageno, rwcount);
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
   //Search api for view GL Account
	@RequestMapping(value = "/getGlAccountTypeSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getGLAccountTypeSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getGLAccountTypeSearch(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
	      String keyword = requestBody.get("keyword");
	      if (keyword == null || keyword.isEmpty())
	      {
	          return ResponseEntity.badRequest().body("Please Insert Request Parameter! "); 
	      }
	      ProcessWebResponse viewGLAcctType = glAccountTypeMasterService.getGlAccountTypeSearch(keyword,pageno, rwcount);
	      EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(viewGLAcctType);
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
