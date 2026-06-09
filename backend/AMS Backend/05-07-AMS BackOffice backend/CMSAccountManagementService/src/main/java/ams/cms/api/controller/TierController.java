package ams.cms.api.controller;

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

import ams.cms.api.model.TierUpdateDto;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.api.service.UpgradeTierReqResService;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.logger.AMSLogger;
import ams.cms.model.TierAccountMaster;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;
//created by ankit on 13-05-2023
@RestController
@RequestMapping("/tier")
public class TierController
{
	private AMSLogger amsLogger = AMSLogger.getInstance(TierController.class);
	
	@Autowired
	private UpgradeTierReqResService upgradeTierReqResService;
	
	@Autowired
	private PreAccountMasterService preAccountMasterService;
	
	@Autowired
	private EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	private ApiSecretKeyUtility apiSecretKeyUtility;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	//save bvn inside kyc Details against custId or mobileNo
	//@RequestBody TierUpdateDto tierUpdateDto
	@RequestMapping(value = "/setBvn", method = RequestMethod.POST)
	public ResponseEntity<?> setBvnNo(HttpServletRequest request,@RequestBody PayloadReqRes req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			  amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps);
			  if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			  {
				  return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			  }
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			TierUpdateDto tierUpdateDto = new ObjectMapper().readValue(decrypt, TierUpdateDto.class);
			
			processResponse = preAccountMasterService.addBvnNumber(tierUpdateDto);
		}
		catch(Exception e) 
		{
			processResponse.setCode("E000");
			processResponse.setStatus("Error");
			processResponse.setStatus("Internal Server Error.");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	//upgrade tier add in the customer master
	@RequestMapping(value = "/upgradeTier", method = RequestMethod.POST)
	public ResponseEntity<?> upgradeTier(HttpServletRequest request,@RequestBody PayloadReqRes req)
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			
			 ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
			  amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps);
			  if ("E0000".equalsIgnoreCase(processResps.getCode())) 
			  {
				  return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
			  }

			  
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			TierUpdateDto tierUpdateDto = new ObjectMapper().readValue(decrypt, TierUpdateDto.class);
			
			processResponse = upgradeTierReqResService.addEntryInUpgradeTierReqRes(tierUpdateDto);
			amsLogger.writeInfoLog("Inside upgradeTier:: processResponse="+processResponse);
		}
		catch(Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Error");
			processResponse.setStatus("Internal Server Error!!.");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	//Create Api for view Limit in  Tier Account Master  Screen For Tier Account Master  ------[START]
	@RequestMapping(value = "/viewTierlimit", method = RequestMethod.POST)
	public ResponseEntity<?> getTierAccountMasterLimit(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getTierAccountMasterLimit(@RequestBody TierAccountMaster tierAccountMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			TierAccountMaster tierAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, TierAccountMaster.class);
			
			List<TierAccountMaster> viewLimitTierAccountMaster = upgradeTierReqResService.getLimitTierAccountMaster(tierAccountMaster);
			if (viewLimitTierAccountMaster != null && viewLimitTierAccountMaster.size() > 0)
				{
					
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Successfully Fetched Information.");
					processWebResponse.setViewLimitTierAccountMaster(viewLimitTierAccountMaster);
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
				System.out.println("Exception in addAccountTypeWiseWallet::"+e);
				e.printStackTrace();
			}
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
		}	
	//Create Api view Limit in Tier Account Master Screen For Tier Account Master  ------[END]
}
