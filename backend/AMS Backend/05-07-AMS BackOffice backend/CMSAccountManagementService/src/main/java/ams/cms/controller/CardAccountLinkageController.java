package ams.cms.controller;

import java.text.SimpleDateFormat;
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

import ams.cms.api.model.CardDetails;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreation;
import ams.cms.model.CardAccountLinkage;
import ams.cms.model.CardTypeModel;
import ams.cms.services.AccountMasterService;
import ams.cms.services.CardAccountLinkageService;
import ams.cms.services.CardManagementService;
import ams.cms.services.CardTypeService;
import ams.cms.util.AESEncDec;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/card-account-linkage")
public class CardAccountLinkageController
{
	
	@Autowired
    AESEncDec aesEncDec;
	
	
	@Autowired
	CardAccountLinkageService cardAccountLinkageService;
	
	@Autowired
	CardTypeService cardTypeService;
	
	@Autowired
	CardManagementService cardManagementService;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

	SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> addCardAccountLinkageData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addCardAccountLinkageData(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			CardAccountLinkage cardAccountLinkageDta = cardAccountLinkageService.addCardAccountLinkageData(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardAccountLinkageDta);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/checkDataExist", method = RequestMethod.POST)
	public ResponseEntity<?> isExistCardAccountLinkageData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isExistCardAccountLinkageData(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			Boolean isDataExist = cardAccountLinkageService.isCardAccountLinkageDataExist(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(isDataExist);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getLinkagedata-based-on-account", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountLinkageWithCardBasedOnAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountLinkageWithCardBasedOnAccount(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> cardAccountLinkages = cardAccountLinkageService.getCardAccountLinkageBasedOnAccount(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardAccountLinkages);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getLinkagedata-based-on-card", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountLinkageWithCardBasedOnCard(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountLinkageWithCardBasedOnCard(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> cardAccountLinkages = cardAccountLinkageService.getCardAccountLinkageDataBasedOnCard(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardAccountLinkages);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getLinkagedata", method = RequestMethod.POST)
	public ResponseEntity<?> getLinkagedataObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLinkagedataObject(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			cardAccountLinkage = cardAccountLinkageService.getCardAccountLinkages(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardAccountLinkage);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	@RequestMapping(value = "/getCardLinkAccountList", method = RequestMethod.POST)
	public ResponseEntity<?> getCardLinkAccountList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCardLinkAccountList(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> lisAccountLinkages = cardAccountLinkageService.getCardLinkAccountList(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(lisAccountLinkages);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getLinkageCardDetailsBasedOnCustId", method = RequestMethod.POST)
	public ResponseEntity<?> getLinkageCardDetailsBasedOnCustId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLinkageCardDetailsBasedOnCustId(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> lisAccountLinkages = cardAccountLinkageService.getLinkageCardDetailsBasedOnCustId(cardAccountLinkage);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(lisAccountLinkages);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	@RequestMapping(value = "/updateExpiryDate", method = RequestMethod.POST)
	public ResponseEntity<?> updateExpiryDate(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateExpiryDate(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		Integer result = null;
		try 
		{
			 /*Date date = Calendar.getInstance().getTime();  
             DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");  
             String strDate = dateFormat.format(date);*/  
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
            cardAccountLinkage.setCreationDate(new Date());
			result = cardAccountLinkageService.updateExpiryDate(cardAccountLinkage);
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
	//---------------------------------------------------------------------------//
	
	@RequestMapping(value = "/addCrdAccountLinkageData", method = RequestMethod.POST)
	public ResponseEntity<?> addCrdAccountLinkageData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addCrdAccountLinkageData(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			CardAccountLinkage cardAccountLinkageDta = cardAccountLinkageService.addCardAccountLinkageData(cardAccountLinkage);
			if(cardAccountLinkageDta != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setCardAccountLinkageDta(cardAccountLinkageDta);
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
	
	@RequestMapping(value = "/checkDtaExist", method = RequestMethod.POST)
	public ResponseEntity<?> isExistCrdAccountLinkageData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> isExistCrdAccountLinkageData(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			Boolean isDataExist = cardAccountLinkageService.isCardAccountLinkageDataExist(cardAccountLinkage);
			if(isDataExist)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setIsDataExist(isDataExist+"");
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
	
	@RequestMapping(value = "/getLinkagedata-base-on-account", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountLinkageWitCardBasedOnAccount(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAccountLinkageWitCardBasedOnAccount(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> cardAccountLinkages = cardAccountLinkageService.getCardAccountLinkageBasedOnAccount(cardAccountLinkage);
			if(cardAccountLinkages != null && cardAccountLinkages.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCardAccountLinkagelist(cardAccountLinkages);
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
	
	//for pagination
	@RequestMapping(value = "/getLinkagedata-base-on-account/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountLinkageWitCardBasedOnAccountPaginationData(HttpServletRequest request, @RequestBody PayloadRequest req, @PathVariable long pageno, @PathVariable long rwcount)
//	public ResponseEntity<?> getAccountLinkageWitCardBasedOnAccountPaginationData(@RequestBody CardAccountLinkage cardAccountLinkage, @PathVariable long pageno, @PathVariable long rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
		List<CardAccountLinkage> cardAccountLinkageResponse = cardAccountLinkageService.getAccountLinkageWitCardBasedOnAccountPaginationData(cardAccountLinkage, pageno, rwcount);
		
		if(cardAccountLinkageResponse != null && cardAccountLinkageResponse.size() > 0)
		{
		processWebResponse.setCode("S0000");
		processWebResponse.setStatus("Success");
		processWebResponse.setMessage("Successfully Retrieved.");
		processWebResponse.setCardAccountLinkagePaginationData(cardAccountLinkageResponse);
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
	
	@RequestMapping(value = "/getLinkagedata-base-on-card", method = RequestMethod.POST)
	public ResponseEntity<?> getAcountLinkageWithCardBasedOnCard(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAcountLinkageWithCardBasedOnCard(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			if (cardAccountLinkage !=null && cardAccountLinkage.getStrCardType().contains("-"))
			{
				String[] cardTypeData = cardAccountLinkage.getStrCardType().split("-");
				cardAccountLinkage.setStrCardType(cardTypeData[0]);
		    }else
		    {
		    	cardAccountLinkage.setStrCardType(cardAccountLinkage.getStrCardType());
		    }
			String cardNumber = cardAccountLinkage.getStrCardNumber();
			String encryptedCardNumber = aesEncDec.encrypt(cardNumber, aesEncDec.getSecretKeys());
			cardAccountLinkage.setStrCardNumber(encryptedCardNumber);
			List<CardAccountLinkage> cardAccountLinkages = cardAccountLinkageService.getCardAccountLinkageDataBasedOnCard(cardAccountLinkage);
			if(cardAccountLinkages != null && cardAccountLinkages.size() > 0) {
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCardAccountLinkagelist(cardAccountLinkages);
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
	
	@RequestMapping(value = "/getLinkagdata", method = RequestMethod.POST)
	public ResponseEntity<?> getLinkagdataObject(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLinkagdataObject(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			cardAccountLinkage = cardAccountLinkageService.getCardAccountLinkages(cardAccountLinkage);
			if(cardAccountLinkage != null && cardAccountLinkage.getStrCardId() != null)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCardAccountLinkageDta(cardAccountLinkage);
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
	@RequestMapping(value = "/getCardLnkAccountList", method = RequestMethod.POST)
	public ResponseEntity<?> getCardLnkAccountList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCardLnkAccountList(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> lisAccountLinkages = cardAccountLinkageService.getCardLinkAccountList(cardAccountLinkage);
			if(lisAccountLinkages != null && lisAccountLinkages.size() > 0) {
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retreived.");
			processWebResponse.setCardAccountLinkagelist(lisAccountLinkages);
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
	
	@RequestMapping(value = "/getLinkagCrdDetailsBsdOnCustId", method = RequestMethod.POST)
	public ResponseEntity<?> getLinkagCrdDetailsBasedOnCustId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getLinkagCrdDetailsBasedOnCustId(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			List<CardAccountLinkage> lisAccountLinkages = cardAccountLinkageService.getLinkageCardDetailsBasedOnCustId(cardAccountLinkage);
			if(lisAccountLinkages != null && lisAccountLinkages.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setCardAccountLinkagelist(lisAccountLinkages);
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
	
	
	
	
	//for Pegination
		@RequestMapping(value = "/getLinkagCrdDetailsBsdOnCustId/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//		public ResponseEntity<?> addBulkTransferAccountsToGL(HttpServletRequest request, @RequestBody PayloadRequest req)
		public ResponseEntity<?> getLinkagCrdDetailsBasedOnCustIdPaginationData(@RequestBody CardAccountLinkage cardAccountLinkage,@PathVariable long pageno, @PathVariable long rwcount)
		{
			ProcessWebResponse cardAccountLinkagePeginationData  =cardAccountLinkageService.getLinkagCrdDetailsBasedOnCustIdPaginationData(cardAccountLinkage,pageno,rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(cardAccountLinkagePeginationData);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
	
	
	@RequestMapping(value = "/updateExpryDate", method = RequestMethod.POST)
	public ResponseEntity<?> updateExpryDate(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> updateExpryDate(@RequestBody CardAccountLinkage cardAccountLinkage)
	{
		Integer result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			 /*Date date = Calendar.getInstance().getTime();  
             DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");  
             String strDate = dateFormat.format(date);*/  
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
            cardAccountLinkage.setCreationDate(new Date());
			result = cardAccountLinkageService.updateExpiryDate(cardAccountLinkage);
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
	
	@RequestMapping(value = "/cardAccountLinkage", method = RequestMethod.POST)
	public ResponseEntity<?> cardAccountLinkageForm(HttpServletRequest request, @RequestBody PayloadRequest req)	
//	public ResponseEntity<?> cardAccountLinkageForm(@RequestBody CardAccountLinkage cardAccountLinkage) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			CardAccountLinkage cardAccountLinkage = new ObjectMapper().readValue(decryptPayloadReq, CardAccountLinkage.class);
			
			AccountCreation accountCreation = new AccountCreation();
			accountCreation.setStrAccountNumber(cardAccountLinkage.getStrAccountNumber());
			accountCreation.setStrAccountType(cardAccountLinkage.getStrAccountType());

			AccountCreation accCreationObj = accountMasterService.getAccountInformationForLinkage(accountCreation);
			if (accCreationObj != null) 
			{
				CardTypeModel cardTypeModel = new CardTypeModel();
				cardTypeModel.setStrCardNumber(cardAccountLinkage.getStrCardNumber());
				cardTypeModel.setStrCardType(cardAccountLinkage.getStrCardType());

				List<CardTypeModel> cardTypeModels = cardManagementService.getCardTypeInfo(cardTypeModel);
				
				if (cardTypeModels != null && cardTypeModels.size() > 0) 
				{
					CardAccountLinkage cardAccountLinkageObject = new CardAccountLinkage();
					cardAccountLinkageObject.setStrAccountNumber(cardAccountLinkage.getStrAccountNumber());
					cardAccountLinkageObject.setStrAccountType(cardAccountLinkage.getStrAccountType());
					cardAccountLinkageObject.setStrTokenCard(cardTypeModels.get(0).getStrTokenCard());
					cardAccountLinkageObject.setStrCardNumber(cardTypeModels.get(0).getStrCardNumber());
					
					if (cardTypeModels.get(0).getStrTokenCard() != null && cardTypeModels.get(0).getStrTokenCard().trim().length() > 0) {
						boolean isCardAlreadyLinked = cardManagementService.isCardAlreadyLinked(cardAccountLinkageObject.getStrTokenCard());
						if (!isCardAlreadyLinked) 
						{
							//cardAccountLinkageObject.setStrCreatedBy(sessionDTO.getLoginID());
							//cardAccountLinkageObject.setStrParticipantID(sessionDTO.getParticipantid());
							cardAccountLinkageObject.setStrCardStatus("Active");
							cardAccountLinkageObject.setStrAccountStatus("Active");

							cardAccountLinkageObject.setStrCardId(cardTypeModels.get(0).getStrCardId());
							cardAccountLinkageObject.setStrCardType(cardTypeModels.get(0).getStrCardTypeData());
							cardAccountLinkageObject.setStrCardEncCard(cardTypeModels.get(0).getStrCardEncCard());
							cardAccountLinkageObject.setStrCardDescription(cardTypeModels.get(0).getStrCardDescr());

							cardAccountLinkageObject.setStrCardExpDate(cardTypeModels.get(0).getStrCardExpDate());
							cardAccountLinkageObject.setStrBin(cardTypeModels.get(0).getStrBin());

							String networkType = cardManagementService.getNetworkType(cardAccountLinkageObject);
							cardAccountLinkageObject.setStrNetworkType(networkType);

							String cardHolderName = cardManagementService.getCardHolderName(cardAccountLinkageObject);
							cardAccountLinkageObject.setStrCardHolderName(cardHolderName);

							String inputDateString = cardAccountLinkageObject.getStrCardExpDate();
							Date date = inputFormat.parse(inputDateString);

							String expriryDate = outputFormat.format(date);
							System.out.println(expriryDate);

							cardAccountLinkageObject.setStrCardExpDate(expriryDate);

							// Making Entry in CMS cardaccount linkage Table Start
							int count = this.cardManagementService.addCardAccountLinkageCMS(cardAccountLinkageObject);
							// Making Entry in CMS cardaccount linkage Table End
							if (count > 0) 
							{
								// Added by prashant Tayde for updated Issued date
								CardDetails cardDetails = new CardDetails();
								cardDetails.setStrTokenCard(cardAccountLinkageObject.getStrTokenCard());
								cardDetails.setStrIssuedToCustomer(new Date());
								int updateIssueCardToCustomer = cardManagementService.updateIssueCardToCustomer(cardDetails);
								// ended by prashant Tayde 20 Aug 2023
								// Added by prashant Tayde 23 Aug - For entry in AMS for MaskCardNumbercard
								String maskCardNumber = cardAccountLinkage.getStrCardNumber();
								String s1 = maskCardNumber.substring(maskCardNumber.length() - 4);
								String s2 = maskCardNumber.substring(0, maskCardNumber.length() - 4);
								String replaceMaskNumber = s2.replace(s2, "************");
								String cardNumber = replaceMaskNumber.concat(s1).trim();

								cardAccountLinkageObject.setStrCardNumber(cardNumber);

								//CardAccountLinkage cardAccountLinkageDta = this.accountManagementService.addCardAccountLinkageData(cardAccountLinkageObject);
								CardAccountLinkage cardAccountLinkageDta = cardAccountLinkageService.addCardAccountLinkageData(cardAccountLinkageObject);
								int result = cardAccountLinkageDta.getStrID();
								if (result > 0) 
								{
									accCreationObj.setStrIsLinkedwithCard("Y");
									int updateAccountAfterLinkedCard = accountMasterService.updateAccountAfterLinkedCard(accCreationObj);
									if (updateAccountAfterLinkedCard > 0)
									{
										//this.accountManagementService.updateAccountAfterLinkedCard(accCreationObj);
										processWebResponse.setCode("S0000");
										processWebResponse.setStatus("success");
										processWebResponse.setMessage("Card Account Link Data added SuccessFully. ");
									}
								} 
								else 
								{
									processWebResponse.setCode("E0000");
									processWebResponse.setStatus("Failed");
									processWebResponse.setMessage("Card Account Link Data Failed! ");
									
								}
							} 
							else 
							{
								processWebResponse.setCode("E0000");
								processWebResponse.setStatus("Failed");
								processWebResponse.setMessage("Card Account Link Data Failed! ");
								
							}
						} 
						else 
						{
							processWebResponse.setCode("E0000");
							processWebResponse.setStatus("Failed");
							processWebResponse.setMessage("card already linked with account. ");
							
						}
					} else 
					{
						processWebResponse.setCode("E0000");
						processWebResponse.setStatus("Failed");
						processWebResponse.setMessage("Invalid Card Number. Please Enter Different Card Number. ");
					}
				} 
				else 
				{
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Incorrect Account Number.Please Enter Correct Account Number. ");
				}
			} 
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Incorrect Account Number.Please Enter Correct Account Number. ");
				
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

}
