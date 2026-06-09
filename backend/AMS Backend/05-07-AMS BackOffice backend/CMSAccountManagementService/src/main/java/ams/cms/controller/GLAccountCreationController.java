package ams.cms.controller;

import java.math.BigDecimal;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.GLAccountCreation;
import ams.cms.services.GLAccountCreationService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/gl-account-type-creation")
public class GLAccountCreationController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(GLAccountCreationController.class);
	
	@Autowired
	GLAccountCreationService glAccountCreationService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
//	public ResponseEntity<?> addGLAccountType(@RequestBody GLAccountCreation glAccountCreation)
	public ResponseEntity<?> addGLAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)

	{
		String result = null;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
			
			GLAccountCreation glAccountCreationObj = glAccountCreationService.addGLAccountType(glAccountCreation);			
			if(glAccountCreationObj != null &&	glAccountCreation.getStrId() != null)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountCreationObj);
				return ResponseEntity.ok(encryptProcessResponse);
			}			
		}
		catch (Exception e)
		{
			System.out.println("addGLAccountType::"+e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addGLAccntType", method = RequestMethod.POST)
//	public ResponseEntity<?> addGLAccntType(@RequestBody GLAccountCreation glAccountCreation)
	public ResponseEntity<?> addGLAccntType(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		String result = null;
		boolean isGLAccountNumberExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			boolean isGLAccountTypeExist = glAccountCreationService.isGLAccountTypeAlreadyExist(glAccountCreation);	
			if(!isGLAccountTypeExist)
			{
			isGLAccountNumberExist = glAccountCreationService.isGLAccountAccountNumberAlreadyExist(glAccountCreation);
			if(!isGLAccountNumberExist)
			{
				glAccountCreation.setStrStatus("A");
			//	glAccountCreation.setStrOpeningBalance("0");
			//	glAccountCreation.setStrClosingBalance("0");
				glAccountCreation.setStrOpeningBalance(new BigDecimal("0"));
				glAccountCreation.setStrClosingBalance(new BigDecimal("0"));
			//glAccountCreation = glAccountCreationService.addGLAccountType(glAccountCreation);
			if(glAccountCreation.getStrParticipantId()!=null && glAccountCreation.getStrParticipantId().trim().length()>0)
			{ 
				if(glAccountCreation.getStrGLAccountType()!=null && glAccountCreation.getStrGLAccountType().trim().length()>0)
				{
					if(glAccountCreation.getStrGLAccountNumber()!=null && glAccountCreation.getStrGLAccountNumber().trim().length()>0) 
					{
						if(glAccountCreation.getStrGLDescription()!=null && glAccountCreation.getStrGLDescription().trim().length()>0)
						{
							GLAccountCreation glAccountCreationObj = glAccountCreationService.addGLAccountType(glAccountCreation);			
							if(glAccountCreationObj != null &&	glAccountCreation.getStrId() != null)
							{
								processWebResponse.setCode("S0000");
								processWebResponse.setStatus("Success");
								processWebResponse.setMessage("Account Created Successfully.");
								processWebResponse.setIsGLAccountNumberExist(glAccountCreationObj);
							}
							else
							{
								processWebResponse.setCode("E0000");
								processWebResponse.setStatus("Failed");
								processWebResponse.setMessage("Data not Added ");
							}
						}
						else
						{
							processWebResponse.setCode("E0000");
							processWebResponse.setStatus("Failed");
							processWebResponse.setMessage("AccountNamecannot be blank ");
						}
					}
					else 
					{
						processWebResponse.setCode("E0000");
						processWebResponse.setStatus("Failed");
						processWebResponse.setMessage("AccountNumber cannot be blank ");
						
					}
					   
				}
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage(" AccountType cannot be blank ");
			    }
		    }
		    else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage(" ParticipantId cannot be blank  ");
			}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage(" AccountNumber Already Exists  ");
			}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage(" AccountType Already Exists  ");
			}
			
		}
		catch (Exception e)
		{
			System.out.println("addGLAccountType::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isGLAccountTypeExist", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountType(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountType(@RequestBody GLAccountCreation glAccountCreation)
	{
		boolean isGLAccountTypeExist = false;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			isGLAccountTypeExist = glAccountCreationService.isGLAccountTypeAlreadyExist(glAccountCreation);			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountTypeExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountTypeExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isGLAccountTypeExists", method = RequestMethod.POST)
//	public ResponseEntity<?> isGLAccountTyp(@RequestBody GLAccountCreation glAccountCreation)
	public ResponseEntity<?> isGLAccountTyp(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		// boolean isGLAccountTypeExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			boolean isGLAccountTypeExist = glAccountCreationService.isGLAccountTypeAlreadyExist(glAccountCreation);	
			if(isGLAccountTypeExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsGLAccountTypeExist(String.valueOf(isGLAccountTypeExist));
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
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isGLAccountNumberExist", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountNumber(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountNumber(@RequestBody GLAccountCreation glAccountCreation)
	{
		boolean isGLAccountNumberExist = false;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			
			isGLAccountNumberExist = glAccountCreationService.isGLAccountAccountNumberAlreadyExist(glAccountCreation);			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountNumberExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountNumberExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/isGLAccountNumberExists", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountNumberExists(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountNumberExists(@RequestBody GLAccountCreation glAccountCreation)
	{
		boolean isGLAccountNumberExist = false;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
			
			isGLAccountNumberExist = glAccountCreationService.isGLAccountAccountNumberAlreadyExist(glAccountCreation);
			if(isGLAccountNumberExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsGLAccountNumberExistcheck(String.valueOf(isGLAccountNumberExist));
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
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/getGlAccTypeAccNumber", method = RequestMethod.POST)
	public ResponseEntity<?> getGlAccTypeAccNumber(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGlAccTypeAccNumber(@RequestBody GLAccountCreation glAccountCreation)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			List<GLAccountCreation> list = glAccountCreationService.getGlAccTypeAccNumber(glAccountCreation);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(list);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getGlAccTypeAccNumbr", method = RequestMethod.POST)
	public ResponseEntity<?> getGlAccTypeAccNumbr(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGlAccTypeAccNumbr(@RequestBody GLAccountCreation glAccountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			List<GLAccountCreation> list = glAccountCreationService.getGlAccTypeAccNumber(glAccountCreation);
			if(list != null && list.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setgLAccountCreationlist(list);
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
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/updateGLClosingBalance", method = RequestMethod.POST)
	public ResponseEntity<?> updateClosingBalance(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateClosingBalance(@RequestBody GLAccountCreation glAccountCreation)
	
	{
		int glAccountTypeCount = 0;
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			glAccountTypeCount = glAccountCreationService.updateClosingBalance(glAccountCreation);			
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountTypeCount);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountTypeCount);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/updateGLClosingBalanc", method = RequestMethod.POST)
	public ResponseEntity<?> updateClosingBalanc(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> updateClosingBalanc(@RequestBody GLAccountCreation glAccountCreation)
	{
		int glAccountTypeCount = 0;
		String userEnteredAmount;
		String message;
		double newClosingBalance;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			glAccountCreation.setStrGLAccountType("CTR");
			glAccountCreation.setStrStatus("A");
		//	glAccountCreation.setStrOpeningBalance("0");
			glAccountCreation.setStrOpeningBalance(new BigDecimal("0"));
			GLAccountCreation isGLAccountNumberExist = glAccountCreationService.isGLAccountTypeExist(glAccountCreation);	
			userEnteredAmount = glAccountCreation.getStrClosingBalance().toPlainString();
			if(isGLAccountNumberExist != null)
			{
				GLAccountCreation gLAccountCreationupdated = new GLAccountCreation();
				String existingClosingBalance = isGLAccountNumberExist.getStrClosingBalance().toPlainString();
				if("In".equalsIgnoreCase(glAccountCreation.getStrIsThirdPartyTransfer()))
				{
					gLAccountCreationupdated.setStrTransferTranType("TIN");
					newClosingBalance = Utils.stringToDouble(existingClosingBalance) + Utils.stringToDouble(userEnteredAmount);
					message = "Amount Credited Successfully.";
				}
				else
				{
					gLAccountCreationupdated.setStrTransferTranType("TOT");
					newClosingBalance = Utils.stringToDouble(existingClosingBalance) - Utils.stringToDouble(userEnteredAmount);
					message = "Amount Debited Successfully.";
				}
				gLAccountCreationupdated.setStrClosingBalance(BigDecimal.valueOf(newClosingBalance));
				gLAccountCreationupdated.setStrGLAccountType(glAccountCreation.getStrGLAccountType());
				gLAccountCreationupdated.setStrGLAccountNumber(isGLAccountNumberExist.getStrGLAccountNumber());
				gLAccountCreationupdated.setStrIsThirdPartyTransfer("Y");
				gLAccountCreationupdated.setStrTransferAmount(newClosingBalance+"");
				// gLAccountCreationupdated.setStrParticipantId(sessionDTO.getParticipantid());
				
				glAccountTypeCount = glAccountCreationService.updateClosingBalance(gLAccountCreationupdated);
				if(glAccountTypeCount > 0)
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage(message);
					processWebResponse.setStrID(glAccountTypeCount+"");
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
			}
		}
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			System.out.println(e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/glCtrAccountTypeObj", method = RequestMethod.POST)
	public ResponseEntity<?> getCTRGlAccountTypeObj(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCTRGlAccountTypeObj(@RequestBody GLAccountCreation glAccountCreation)
	{
		GLAccountCreation isGLAccountNumberExist = new GLAccountCreation();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			isGLAccountNumberExist = glAccountCreationService.isGLAccountTypeExist(glAccountCreation);	
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountNumberExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountNumberExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/glCtrAccountTypObj", method = RequestMethod.POST)
	public ResponseEntity<?> getCTRGlAccountTypObj(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCTRGlAccountTypObj(@RequestBody GLAccountCreation glAccountCreation)
	{
		GLAccountCreation isGLAccountNumberExist = new GLAccountCreation();
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			isGLAccountNumberExist = glAccountCreationService.isGLAccountTypeExist(glAccountCreation);	
			if(isGLAccountNumberExist != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved");
			processWebResponse.setGlAccountCreation(isGLAccountNumberExist);
			}else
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
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}

	@RequestMapping(value = "/isGLAccountTypeExistdetails", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountTypeExist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountTypeExist(@RequestBody GLAccountCreation glAccountCreation)
	{
		GLAccountCreation isGLAccountNumberExist = new GLAccountCreation();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			isGLAccountNumberExist = glAccountCreationService.isGLAccountTypeExist(glAccountCreation);	
			if (isGLAccountNumberExist!=null && isGLAccountNumberExist.getStrGLAccountNumber()!=null) 
			{
				String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
				if (strControlAccountBalance!=null) 
				{
				//	isGLAccountNumberExist.setStrClosingBalance(Utils.decimalFormat.format(Double.valueOf(strControlAccountBalance)));
					isGLAccountNumberExist.setStrClosingBalance(new BigDecimal(strControlAccountBalance));

				}
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountNumberExist);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isGLAccountNumberExist);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/isGLAccountTypeExistDetails", method = RequestMethod.POST)
	public ResponseEntity<?> isGLAccountTypeExistDetails(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isGLAccountTypeExistDetails(@RequestBody GLAccountCreation glAccountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			GLAccountCreation isGLAccountNumberExist = glAccountCreationService.isGLAccountTypeExist(glAccountCreation);	
			if (isGLAccountNumberExist!=null && isGLAccountNumberExist.getStrGLAccountNumber()!=null) 
			{
				String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
				if (strControlAccountBalance!=null) 
				{
				//	isGLAccountNumberExist.setStrClosingBalance(Utils.decimalFormat.format(Double.valueOf(strControlAccountBalance)));
					isGLAccountNumberExist.setStrClosingBalance(new BigDecimal(strControlAccountBalance));

					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Retrieved");
					processWebResponse.setIsGLAccountNumberExist(isGLAccountNumberExist);
				}
				else
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Data not Found ");
				}
			}
		}
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/allGLAccountBalance", method = RequestMethod.POST)
	public ResponseEntity<?> getAllGLAccountBalance(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllGLAccountBalance(@RequestBody GLAccountCreation glAccountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
	
			String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
			if (strControlAccountBalance!=null) 
			{
				glAccountCreation.setStrAllGLBalance(Utils.decimalFormat.format(Double.valueOf(strControlAccountBalance)));
			}
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Data not Retrieved.");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/allGLAccountBalanc", method = RequestMethod.POST)
	public ResponseEntity<?> getAllGLAccountBalanc(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAllGLAccountBalanc(@RequestBody GLAccountCreation glAccountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
			
			String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
			if (strControlAccountBalance!=null) 
			{
				glAccountCreation.setStrAllGLBalance(Utils.decimalFormat.format(Double.valueOf(strControlAccountBalance)));
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setGlAccountCreation(glAccountCreation);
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
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/accountNumberWithPrefix", method = RequestMethod.POST)
	public ResponseEntity<?> accountNumberWithPrefix()
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String julianYear = Utils.getJulianYear();
			julianYear = "000"+julianYear.substring(2);
			String julianDay = Utils.getJulianDay();
			String strAcountNumber1 = julianYear + julianDay;
			
			processWebResponse.setAccountNoPrefix(strAcountNumber1);
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			
			
		}
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getGlAccTypeAccNumberList", method = RequestMethod.POST)
	public ResponseEntity<?> getGlAccTypeAccNumberList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getGlAccTypeAccNumberList(@RequestBody GLAccountCreation glAccountCreation)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountCreation glAccountCreation = new ObjectMapper().readValue(decryptPayloadReq, GLAccountCreation.class);
		
			List<GLAccountCreation> list = glAccountCreationService.getGlAccTypeAccNumberList(glAccountCreation);
			if(list != null && list.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setgLAccountCreationlist(list);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Data not Retrieved.");
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
}
