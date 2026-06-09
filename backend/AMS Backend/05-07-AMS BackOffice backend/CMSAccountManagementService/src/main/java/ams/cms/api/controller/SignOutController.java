package ams.cms.api.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.dao.UserMasterDao;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.jwt.JwtUtil;
import ams.cms.logger.AMSLogger;
import ams.cms.model.UserMaster;
import ams.cms.security.CustomUserDetailsService;
import ams.cms.services.JwtTokenService;
import ams.cms.services.UserLoginService;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;
import ams.cms.utility.UserSessionControl;

@RestController
public class SignOutController 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(SignOutController.class);

	@Autowired
	PreAccountMasterService preAccountMasterService;

	@Autowired
	UserSessionControl userController;

	@Autowired 
	JwtUtil jwtUtil;
	
	@Autowired
	EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	ApiSecretKeyUtility apiSecretKeyUtility;
	
	@Autowired
	JwtTokenService jwtTokenService;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService; 
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@Autowired
	private UserMasterDao userMasterDao;
	
	@Autowired
	private UserLoginService userLoginService;
	
	@RequestMapping(value = "/signOut", method = RequestMethod.POST)
	public ResponseEntity<?> signOut(HttpServletRequest request,@RequestBody PayloadReqRes req) throws Exception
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
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decrypt, PreAccountMaster.class);
			PreAccountMaster preAccountMasterData = preAccountMasterService.getPreAccountInfo(preAccountMaster.getStrMobileNo());
			String sessionLogout = userController.logOutSessionUpdate(preAccountMasterData);

			if (sessionLogout.equalsIgnoreCase("Success"))
			{
				processResponse.setStatus("S0000");
				processResponse.setResult("Success");
				processResponse.setMessage("Logout Successfull");
			} 
			else
			{
				processResponse.setStatus("E0000");
				processResponse.setResult("Failure");
				processResponse.setMessage("Logout Failed");
			}
		}
		catch (Exception e) {
			processResponse.setStatus("E0000");
			processResponse.setResult("Failure");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	//------------------------------------------------------------------------------------------------------------------------------------------------------//
	/*
	@RequestMapping(value = "/signnOut", method = RequestMethod.POST)
	public ResponseEntity<?> signnOut(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> signnOut(@RequestBody PreAccountMaster preAccountMaster) throws Exception
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decryptPayloadReq, PreAccountMaster.class);
			
			preAccountMaster.setStrUserId(preAccountMaster.getStrUserId());
			preAccountMaster = preAccountMasterService.getPreAccountMasterBasedOnUserName(preAccountMaster);
		//	PreAccountMaster preAccountMaster = new ObjectMapper().readValue("", PreAccountMaster.class);
			PreAccountMaster preAccountMasterData = preAccountMasterService.getPreAccountInfo(preAccountMaster.getStrMobileNo());
			
			preAccountMasterData.setUserName(preAccountMaster.getUserName());
			
			//String sessionLogout = userController.logOutSessionUpdate(preAccountMasterData);
			
			processResponse = jwtTokenService.deleteTokenById(preAccountMasterData.getUserName());

			if (processResponse.getStatus().equals("S0000"))
			{
				boolean flag = customUserDetailsService.removeUserDetailsByUserName(preAccountMasterData.getUserName());
				System.out.println("remove from map flag =>"+flag);
				
				processResponse.setStatus("S0000");
				processResponse.setResult("Success");
				processResponse.setMessage("Logout Successfully.");
			
			} 
			else
			{
				processResponse.setStatus("E0000");
				processResponse.setResult("Failure");
				processResponse.setMessage("Logout Failed");
			}
		}
		catch (Exception e) {
			processResponse.setStatus("E0000");
			processResponse.setResult("Failure");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.ok(processResponse);
	}
	*/
	
	// changes added to Terminate the Session
	//new created for usermaster changes 
	@RequestMapping(value = "/signnOut", method = RequestMethod.POST)
	public ResponseEntity<?> signnOut(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> signnOut(@RequestBody PreAccountMaster preAccountMaster) throws Exception
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			userMaster.setStrUserId(userMaster.getStrUserId());
			userMaster = userMasterDao.getUserMasterBasedOnUserName(userMaster);
			
			if(userMaster != null )
			{
				processResponse = jwtTokenService.deleteTokenById(userMaster.getStrUsername());
				userLoginService.updateInactiveStatus(userMaster.getStrUsername()); //added later to Inactive session.
				if (processResponse.getStatus().equals("S0000"))
				{
					boolean flag = customUserDetailsService.removeUserDetailsByUserName(userMaster.getStrUsername());
					System.out.println("remove from map flag =>"+flag);
					
					processResponse.setStatus("S0000");
					processResponse.setResult("Success");
					processResponse.setMessage("Logout Successfully.");
				
				} 
				else
				{
					processResponse.setStatus("E0000");
					processResponse.setResult("Failure");
					processResponse.setMessage("Logout Failed");
				}
	
			}		
		}
		catch (Exception e) 
		{
			processResponse.setStatus("E0000");
			processResponse.setResult("Failure");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return ResponseEntity.ok(processResponse);
	}
	//new created for usermaster changes
}
