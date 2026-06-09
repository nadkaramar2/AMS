package ams.cms.controller;


import javax.servlet.http.HttpServletRequest;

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
import ams.cms.model.AccountKycDetails;
import ams.cms.services.AccountKycDetailsService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.ImageUtils;

@RestController
@RequestMapping("/account-wise-kyc-details")
public class AccountKycDetailsController 
{
	@Autowired
	AccountKycDetailsService accountKycDetailsService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getSingleAccountKycDetail", method = RequestMethod.POST)
	public ResponseEntity<?> getSingleAccountKycDetail(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getSingleAccountKycDetail(@RequestBody AccountKycDetails accountKycDetails)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountKycDetails accountKycDetails = new ObjectMapper().readValue(decryptPayloadReq, AccountKycDetails.class);
			
			accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(accountKycDetails);
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/getSingleAccountKycDetails", method = RequestMethod.POST)
	public ResponseEntity<?> getSingleAccountKycDetails(HttpServletRequest request, @RequestBody PayloadRequest req) 
//  public ResponseEntity<?> getSingleAccountKycDetails(@RequestBody AccountKycDetails accountKycDetails)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AccountKycDetails accountKycDetails = new ObjectMapper().readValue(decryptPayloadReq, AccountKycDetails.class);
			
			accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
			if(accountKycDetails != null && accountKycDetails.getStrID() != null)
			{
				//setting the image url 
				if (accountKycDetails.getStrTier1PassportPhotograph() != null)
				{
					String strTier1PassportPhotograph = accountKycDetails.getStrTier1PassportPhotograph();
					String tier1photoUrl = ImageUtils.generateImageUrl(strTier1PassportPhotograph);
					accountKycDetails.setStrTier1PassportPhotograph(tier1photoUrl);
				}
				if (accountKycDetails.getStrTier2PassportPhotograph() != null)
				{
					String strTier2PassportPhotograph = accountKycDetails.getStrTier2PassportPhotograph();
					String tier2photoUrl = ImageUtils.generateImageUrl(strTier2PassportPhotograph);
					accountKycDetails.setStrTier2PassportPhotograph(tier2photoUrl);
				}
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retreived.");
				processWebResponse.setAccountKycDetails(accountKycDetails);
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
}
