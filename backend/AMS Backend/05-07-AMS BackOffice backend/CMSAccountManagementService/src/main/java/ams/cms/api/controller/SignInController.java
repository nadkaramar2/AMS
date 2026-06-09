package ams.cms.api.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;

import ams.cms.api.model.AccountMaster;
import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.AccountMasterApiService;
import ams.cms.api.service.CommonApiService;
import ams.cms.api.service.CustomerIdService;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.config.EncryptDecryptConfig;
import ams.cms.dao.UserMasterDao;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.jwt.JwtAuthenticationFilter;
import ams.cms.jwt.JwtUtil;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.RoleMaster;
import ams.cms.model.UserLogin;
import ams.cms.model.UserMaster;
import ams.cms.security.CustomUserDetailsService;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.services.ConfigurationMasterService;
import ams.cms.services.JwtTokenService;
import ams.cms.services.RoleMasterService;
import ams.cms.services.UserLoginService;
import ams.cms.services.UserMasterService;
import ams.cms.util.ApiSecretKeyUtility;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;
import ams.cms.utility.SignInRequestParam;
import ams.cms.utility.SignInResponseParam;
import ams.cms.utility.UserSessionControl;
import ams.cms.utility.Utils;

@RestController
public class SignInController 
{
	
	private static final Logger logger = LoggerFactory.getLogger(SignInController.class);

	private AMSLogger amsLogger = AMSLogger.getInstance(SignInController.class);
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	AccountTypeMasterService accountTypeMasterService;
	
	@Autowired
	EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	CustomerIdService customerIdService;

	@Autowired
	AccountMasterApiService accountMasterApiService;
	
	@Autowired
	PreAccountMasterService preAccountMasterService;
	
	@Autowired
	UserSessionControl userSessionControl;
	
	@Autowired
	private UserLoginService serviceProvider;
	
	@Autowired
	private UserMasterService userMasterService;
	
	@Autowired
	private RoleMasterService roleMasterService;
	
	@Autowired
	private  ApiSecretKeyUtility apiSecretKeyUtility;	
	
	@Autowired
	private CommonApiService commonApiService;
	

	@Autowired 
	private JwtTokenService jwtTokenService;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private ConfigurationMasterService configurationMasterService;
	
	@Autowired
	CustomUserDetailsService customUserDetailsService;
	
	@Autowired
	DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	EncryptProcessResponse EncryptProcessResponse;

	@Autowired
	UserMasterDao userMasterDao;
	
	@RequestMapping(value = "/signIn", method = RequestMethod.POST)
	public ResponseEntity<?> signIn(HttpServletRequest request, @RequestBody PayloadReqRes req) throws Exception
	{
		String userId = "";
		boolean isErrorInResponse = false;		
		String participantId = "";
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{ 
			// To Determine SignIn Call ( WEB OR MOBILE )
			String isWebCall = request.getHeader("IS_WEB_CALL");
			if(!(isWebCall != null && "Y".equals(isWebCall)))
			{
				ProcessResponse processResps = apiSecretKeyUtility.validateApiKey(request,processResponse); 
				amsLogger.writeInfoLog("Inside processToGetBasicInformation processResp2::"+processResps);
				
				if ("E0000".equalsIgnoreCase(processResps.getCode())) 
				{
					return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req,processResps)); 
				}
			}
			
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);			
			SignInRequestParam signInRequestParam =  new ObjectMapper().readValue(decrypt, SignInRequestParam.class);
			
			userId = signInRequestParam.getUserId();
			userId = (userId != null) ? userId.trim(): "" ;
			
			String response = userSessionControl.doAuthenticate(userId);
			
			this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userId, signInRequestParam.getPassword()));
			participantId = signInRequestParam.getParticipantId();
		}
		catch (UsernameNotFoundException unfe) 
		{
			processResponse.setMessage("Invalid Credentials - Please Check UserId/Mobile No");
			isErrorInResponse = true;
		} //http://103.11.153.212:8185/AccountManagementAPI/signIn
		catch (BadCredentialsException e) 
		{
			processResponse.setMessage("Invalid Credentials - Please Check Password");
			isErrorInResponse = true;
		}
		catch (AuthenticationException e) {
			processResponse.setMessage("Please Registered First. You are not a registered user.");
			isErrorInResponse = true;
		}
		catch (Exception e) 
		{
			processResponse.setMessage("Internal Server Error");			
			isErrorInResponse = true;
		}		
		try
		{
			if (!isErrorInResponse)
			{
				//Creating Session of login in user Start
				PreAccountMaster preAccountMaster = new PreAccountMaster();
				preAccountMaster.setStrUserId(userId);
				
				preAccountMaster = preAccountMasterService.getPreAccountMasterBasedOnUserName(preAccountMaster);
				String isWeb = preAccountMaster.getStrIsWeb();
				String mobileNumber = preAccountMaster.getStrMobileNo();
				String userName = preAccountMaster.getUserName();
				String roleId = preAccountMaster.getStrRoleId();
				
				RoleMaster roleMaster = new RoleMaster();
				roleMaster.setStrRoleName(roleId);
				if(participantId == null)
				{
					participantId = "0";
				}
				roleMaster.setStrParticipantId(participantId);
				String userRoleId = roleMasterService.userRoleId(roleMaster);
				//Active session checking logic by Jyoti S
//				UserLogin getLastLogin = serviceProvider.getLastUserLogin(userName);
//				if (getLastLogin!=null && getLastLogin.getStatus().equalsIgnoreCase("A"))
//				{
//					Date currentDate = new Date();
//					Date activeDate = getLastLogin.getActiveTime();
//					long diff = currentDate.getTime() - activeDate.getTime();
//					long diffMinutes = diff / (60 * 1000);
//					long propMin = 2 * (60 * 1000);
//
//					logger.debug("validateSession - propMin[" + propMin + "] diff[" + diff + "] currentDate[" + currentDate
//							+ "] activeDate[" + activeDate + "] diffMinutes[" + diffMinutes + "] confActiveMin[15]");
//
//					if (diff < propMin)
//					{
//						processResponse.setCode("E0000");
//						processResponse.setMessage("USER_SESSION_IS_ACTIVE");
//						processResponse.setStatus("Failure");
//						return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
//					} 
//					else
//					{
//						// update session with status Inactive
//						PreAccountMaster preAccountMasterTerminate = preAccountMasterService.getPreAccountMasterDataByMobileNumber(mobileNumber);
//						userSessionControl.terminateActiveSession(preAccountMasterTerminate);
//					}
//				}
				
				String sessionId = userSessionControl.CreateSessionRecord(preAccountMaster);				
				UpdateLastLoginDateWithSessionIdAndJwtToken(mobileNumber, sessionId, JwtAuthenticationFilter.jwtTokenData);
				//Creating Session of login in user End
				
				//changes done by prashant Tayde Start
				CustomerIdCreation customerIdCreation = new CustomerIdCreation();
				customerIdCreation.setStrMobileNo(userId);				

				UserLogin userlastLogin = new UserLogin();
				userlastLogin.setUserId(userName);
		//		userlastLogin = serviceProvider.getUserLastLoginDate(getLastLogin);
				if("Y".equals(preAccountMaster.getStrIsWeb()) && preAccountMaster.getStrIsWeb() != null)
				{
					processResponse.setRoleId(roleId);
					processResponse.setUserId(userName);
					processResponse.setUserRoleId(userRoleId);
					processResponse.setLastLoginDate(Utils.getCurrentDate()+"");
					processResponse.setCode("S0000");
					processResponse.setStatus("Sucesss");
					processResponse.setMessage("Account Successfully Login.");
					
				}
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}
		} 
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}

	//created by prashant Tayde for fetching account info api Start
	@RequestMapping(value = "/getAccountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getAccountInfo(@RequestBody PayloadReqRes req) throws Exception 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decrypt, PreAccountMaster.class);
			System.out.println(preAccountMaster);

			CustomerIdCreation customerIdCreation = new CustomerIdCreation();
			customerIdCreation.setStrCustId(preAccountMaster.getCust_id());
			String getAccNoCreated = customerIdService.getIsAccNoCreated(customerIdCreation, preAccountMaster.getAccount_Type());

			if (getAccNoCreated.equalsIgnoreCase("N")) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Please Wait, Your Account Creation is in Under Process!");
			} 
			else
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				
				AccountMaster accountMaster = new AccountMaster();
				accountMaster.setStrCustId(preAccountMaster.getCust_id());
				accountMaster.setStrAccountType(preAccountMaster.getAccount_Type());
				AccountMaster acmaster = accountMasterApiService.getCreditFlagOnCustId(accountMaster);

				processResponse.setCust_id(acmaster.getStrCustId());
				processResponse.setAccount_Type(acmaster.getStrAccountType());
				processResponse.setAccountNumber(acmaster.getStrAccountNumber());
				processResponse.setUserId(acmaster.getStrMobileNo());
				processResponse.setIsCreditTypeAccount(acmaster.getStrIsCreditType());
				processResponse.setMessage("Account Information fetched Successfully.");
			}

		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	//created by prashant Tayde for fetching account info api 

	@RequestMapping(value = "/getUpdatedAccountsList", method = RequestMethod.POST)
	public ResponseEntity<?> getUpdatedAccountsList(HttpServletRequest request,@RequestBody PayloadReqRes req) throws Exception 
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
			
			AccountCreation accountCreation = new AccountCreation();
			accountCreation.setStrCustId(preAccountMaster.getCust_id());
			
			List<AccountCreation> accountCreations = accountMasterService.getUpdatedAccountsListForApp(accountCreation);
			if (accountCreations != null && accountCreations.size() > 0)
			{
				List<SignInResponseParam> signInDatalist = getMappedDataOfSignInApi(accountCreations);
				
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setAccountNoList(signInDatalist);
				processResponse.setMessage("Accounts Information fetched Successfully.");
				processResponse.setAccountHolderName(accountCreations.get(0).getStrAccountHolderName());
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Cust id not Correct for fetching updated account lists.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
	}
	
	private List<SignInResponseParam> getMappedDataOfSignInApi(List<AccountCreation> accountCreations) 
	{
		List<SignInResponseParam> signInResponseParams = new ArrayList<SignInResponseParam>();
		try 
		{
			for (AccountCreation accountCreation : accountCreations)
			{
				SignInResponseParam signInResponseParam = new SignInResponseParam();
				signInResponseParam.setStrAccountNumber(accountCreation.getStrAccountNumber());
				signInResponseParam.setStrAccountType(accountCreation.getStrAccountType());
				signInResponseParam.setAccountCategoryType(accountCreation.getAccountCategoryType());
				signInResponseParam.setQrCodeImageUrl(accountCreation.getQrCodeImageUrl());
				signInResponseParam.setAvailableBalance(accountCreation.getAvailableBalance());
				signInResponseParams.add(signInResponseParam);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return signInResponseParams;
	}
	
	//private void UpdateLastLoginDate(String loginId)
	private void UpdateLastLoginDateWithSessionIdAndJwtToken(String loginId, String sessionId, String jwtToken)
	{
		try 
		{
			PreAccountMaster preAccountMaster = new PreAccountMaster();
			preAccountMaster.setStrMobileNo(loginId);
			preAccountMaster.setStrLastloginDate(Utils.getCurrentDate());
			preAccountMaster.setStrSessionId(sessionId);
			preAccountMaster.setStrJwtToken(jwtToken);
			preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);
		}
		catch (Exception e) {
		}
	}
	
	//--------------------------------------------------------------------------------------------------------------------------------------------------------------//
	
	@RequestMapping(value = "/signIN", method = RequestMethod.POST)
	public ResponseEntity<?> signIN(@RequestBody UserMaster userMaster) throws Exception
	{
		String userId = "";
		String passWord = "";
		boolean isErrorInResponse = false;		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			userId = userMaster.getStrUserId();
			passWord = userMaster.getStrPassword();
			userId = (userId != null) ? userId.trim(): "" ;
			this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userId, passWord));
		}
		catch (UsernameNotFoundException unfe) 
		{
			processWebResponse.setMessage("Invalid Credentials - Please Check UserId/Mobile No");
			isErrorInResponse = true;
		}
		catch (BadCredentialsException e) 
		{
			processWebResponse.setMessage("Invalid Credentials - Please Check Password");
			isErrorInResponse = true;
		}
		catch (AuthenticationException e) {
			processWebResponse.setMessage("Please Registered First. You are not a registered user.");
			isErrorInResponse = true;
		}
		catch (Exception e) 
		{
			processWebResponse.setMessage("Internal Server Error");			
			isErrorInResponse = true;
		}		
		try
		{
			if (!isErrorInResponse)
			{
				UserLogin getLastLogin = serviceProvider.getLastUserLogin(userId);
				if (getLastLogin!=null && getLastLogin.getStatus().equalsIgnoreCase("A"))
				{
					Date currentDate = new Date();
					Date activeDate = getLastLogin.getActiveTime();
					long diff = currentDate.getTime() - activeDate.getTime();
					long diffMinutes = diff / (60 * 1000);
					long propMin = 2 * (60 * 1000);

					logger.debug("validateSession - propMin[" + propMin + "] diff[" + diff + "] currentDate[" + currentDate
							+ "] activeDate[" + activeDate + "] diffMinutes[" + diffMinutes + "] confActiveMin[15]");

					if (diff < propMin)
					{
						processWebResponse.setCode("E0000");
						processWebResponse.setMessage("USER_SESSION_IS_ACTIVE");
						processWebResponse.setStatus("Failure");
						return ResponseEntity.ok(processWebResponse);
					} 
					else
					{
						UserMaster userMasterList = new UserMaster();
						userMasterList.setStrUserId(userId);
						userMasterList = userMasterService.getUserInformationByUserId(userMasterList);
					}
				}
				
				processWebResponse.setUserId(userId);
				
				UserMaster userMasterList = userMasterService.getUserInformationByUserId(userMaster);
				
				if (userMasterList.getStrUserId() != null)
				{
					UserMaster userMasterInfo = userMasterService.getUserInformationByUserId(userMasterList);
					processWebResponse.setUserMasterObj(userMasterInfo);
					//processWebResponse.setAccountHolderName(userMasterList.getStrAccountHolderName());
					processWebResponse.setMessage("Accounts Information fetched Successfully.");
				}
				else
				{
					processWebResponse.setIsAccountLinkedWithCustId("N");
					processWebResponse.setMessage("Please Register for Account.");
				}
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
			}
		} 
		catch (Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
		}
		return ResponseEntity.ok(processWebResponse);
	}

	@RequestMapping(value = "/getAcountInfo", method = RequestMethod.POST)
	public ResponseEntity<?> getAcountInfo(@RequestBody PayloadReqRes req) throws Exception 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue("", PreAccountMaster.class);
			System.out.println(preAccountMaster);

			CustomerIdCreation customerIdCreation = new CustomerIdCreation();
			customerIdCreation.setStrCustId(preAccountMaster.getCust_id());
			String getAccNoCreated = customerIdService.getIsAccNoCreated(customerIdCreation, preAccountMaster.getAccount_Type());

			if (getAccNoCreated.equalsIgnoreCase("N")) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Please Wait, Your Account Creation is in Under Process!");
			} 
			else
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				
				AccountMaster accountMaster = new AccountMaster();
				accountMaster.setStrCustId(preAccountMaster.getCust_id());
				accountMaster.setStrAccountType(preAccountMaster.getAccount_Type());
				AccountMaster acmaster = accountMasterApiService.getCreditFlagOnCustId(accountMaster);

				processResponse.setCust_id(acmaster.getStrCustId());
				processResponse.setAccount_Type(acmaster.getStrAccountType());
				processResponse.setAccountNumber(acmaster.getStrAccountNumber());
				processResponse.setUserId(acmaster.getStrMobileNo());
				processResponse.setIsCreditTypeAccount(acmaster.getStrIsCreditType());
				processResponse.setMessage("Account Information fetched Successfully.");
			}

		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return ResponseEntity.ok(processResponse);
	}

	@RequestMapping(value = "/getUpdatedAcountsList", method = RequestMethod.POST)
	public ResponseEntity<?> getUpdatedAcountsList(@RequestBody PayloadReqRes req) throws Exception 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decrypt = encryptDecryptData.decryptPayloadReqRes(req);
			PreAccountMaster preAccountMaster = new ObjectMapper().readValue(decrypt, PreAccountMaster.class);
			
			AccountCreation accountCreation = new AccountCreation();
			accountCreation.setStrCustId(preAccountMaster.getCust_id());
			
			List<AccountCreation> accountCreations = accountMasterService.getUpdatedAccountsListForApp(accountCreation);
			if (accountCreations != null && accountCreations.size() > 0)
			{
				List<SignInResponseParam> signInDatalist = getMappedDataOfSignInApi(accountCreations);
				
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setSignInDatalist(signInDatalist);
				processResponse.setMessage("Accounts Information fetched Successfully.");
				processResponse.setAccountHolderName(accountCreations.get(0).getStrAccountHolderName());
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Cust id not Correct for fetching updated account lists.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return ResponseEntity.ok(processResponse);
	}
	
	private List<SignInResponseParam> getMappedDataOfSignINApi(List<AccountCreation> accountCreations) 
	{
		List<SignInResponseParam> signInResponseParams = new ArrayList<SignInResponseParam>();
		try 
		{
			for (AccountCreation accountCreation : accountCreations)
			{
				SignInResponseParam signInResponseParam = new SignInResponseParam();
				signInResponseParam.setStrAccountNumber(accountCreation.getStrAccountNumber());
				signInResponseParam.setStrAccountType(accountCreation.getStrAccountType());
				signInResponseParam.setAccountCategoryType(accountCreation.getAccountCategoryType());
				signInResponseParam.setQrCodeImageUrl(accountCreation.getQrCodeImageUrl());
				signInResponseParam.setAvailableBalance(accountCreation.getAvailableBalance());
				signInResponseParams.add(signInResponseParam);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return signInResponseParams;
	}
	
	@RequestMapping(value = "/LogIn", method = RequestMethod.POST)
	//public ResponseEntity<?> LogIn(@RequestBody SignInRequestParam signInRequestParam) throws Exception
	public ResponseEntity<?> LogIn(HttpServletRequest request, @RequestBody PayloadRequest req) throws Exception
	{
		String userId = "";
		boolean isErrorInResponse = false;		
		String participantId = "";
		ProcessResponse processResponse = new ProcessResponse();
		JsonObject res = new JsonObject();
		String authenticationResponse = "";
		String password = "";
		long idleTime = 0;
		
		try 
		{ 
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			SignInRequestParam signInRequestParam = new ObjectMapper().readValue(decryptPayloadReq, SignInRequestParam.class);
			
			userId = signInRequestParam.getUserId();
			password = signInRequestParam.getPassword();
			participantId = signInRequestParam.getParticipantId();
			
			UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userId, password);
			this.authenticationManager.authenticate(usernamePasswordAuthenticationToken);
			
		}
		catch (UsernameNotFoundException unfe) 
		{
			processResponse.setMessage("Invalid Credentials - Please Check UserId/Mobile No");
			isErrorInResponse = true;
		} 
		catch (BadCredentialsException e) 
		{
			processResponse.setMessage("Invalid Credentials - Please Check Password");
			isErrorInResponse = true;
		}
		catch (AuthenticationException e) {
			processResponse.setMessage("Please Registered First. You are not a registered user.");
			isErrorInResponse = true;
		}
		catch (Exception e) 
		{
			processResponse.setMessage("Internal Server Error");			
			isErrorInResponse = true;
		}		
		try
		{
			if (!isErrorInResponse)
			{
				
				authenticationResponse = userSessionControl.doAuthenticate(userId);
				idleTime = configurationMasterService.getIdleTime(participantId);
				// Added by Pramod S for creare jwtToken On login
				
				if(authenticationResponse != null && authenticationResponse.equals("402")) 
				{
					processResponse.setCode("402");
					processResponse.setStatus("User not Registered");
				}
				else if(authenticationResponse != null && authenticationResponse.equals("400")) 
				{
					processResponse.setCode("400");
					processResponse.setStatus("User already logged in. Please logout the active session to continue Login here. ");
				}	
				else if(authenticationResponse != null && authenticationResponse.equals("200")) 
				{
					/*
					//---------------------------------------------------------------------------
					UserLogin getLastLogin = serviceProvider.getLastUserLogin(userId);
					//if (getLastLogin!=null && getLastLogin.getStatus().equalsIgnoreCase("A"))
					if (getLastLogin!=null)
					{
						Date currentDate = new Date();
						Date activeDate = getLastLogin.getActiveTime();
						long diff = currentDate.getTime() - activeDate.getTime();
						long diffMinutes = diff / (60 * 1000);
						long propMin = 2 * (60 * 1000);

						logger.debug("validateSession - propMin[" + propMin + "] diff[" + diff + "] currentDate[" + currentDate
								+ "] activeDate[" + activeDate + "] diffMinutes[" + diffMinutes + "] confActiveMin[15]");

						if (diff < propMin)
						{
							processResponse.setCode("E0000");
							processResponse.setMessage("USER_SESSION_IS_ACTIVE");
							processResponse.setStatus("Failure");
							EncryptedResponse encryptObject = EncryptProcessResponse.encryptObject(processResponse);
							return ResponseEntity.ok(encryptObject);
							//return ResponseEntity.ok(encryptDecryptData.encryptPayloadReqRes(req, processResponse));
						}
					}
					
					//creating new session record if not avialable 
					userSessionControl.CreateUserLoginRecord(userId);				
					//UpdateLastLoginDateWithSessionIdAndJwtToken(mobileNumber, sessionId, JwtAuthenticationFilter.jwtTokenData);
					//Creating Session of login in user End
					//---------------------------------------------------------------------------
					*/
					
					Map<String, String> userhashmap = new HashMap<String, String>();
					userhashmap.put("user_name" , userId);
					res = commonApiService.getGeneratedJWTTokenWithIVandPhrase(userhashmap,idleTime);
					String tokenValue = res.get("token").toString();
					
					tokenValue = tokenValue.replaceAll("\"", "");
					
					if(tokenValue != null && tokenValue.trim().length() > 0)
					{
						//Creating Session of login in user Start
						UserMaster userMaster = new UserMaster();
						userMaster.setStrUserId(userId);
						
						userMaster = userMasterDao.getUserInformationByUserId(userMaster);
						String isWeb = "Y";
						String mobileNumber = userMaster.getStrMobileNo();
						String userName = userMaster.getStrUserId();
						String roleId = userMaster.getStrRoleId();
						
						RoleMaster roleMaster = new RoleMaster();
						roleMaster.setStrRoleName(roleId);
						if(participantId == null)
						{
							participantId = "0";
						}
						roleMaster.setStrParticipantId(participantId);
						String userRoleId = roleMasterService.userRoleId(roleMaster);
						/*
						 * String sessionId = userSessionControl.CreateSessionRecord(preAccountMaster);
						 * 
						 * UpdateLastLoginDateWithSessionIdAndJwtToken(mobileNumber, sessionId,
						 * JwtAuthenticationFilter.jwtTokenData);
						 */
						UserLogin userlastLogin = new UserLogin();
						userlastLogin.setUserId(userName);
						if("Y".equals(isWeb) && isWeb != null)
						{
							jwtTokenService.storeToken(userId, "Bearer "+tokenValue);
							userSessionControl.CreateUserLoginRecord(userId ,tokenValue);		
							
							processResponse.setRoleId(roleId);
							processResponse.setUserId(userName);
							processResponse.setUserRoleId(userRoleId);
							processResponse.setLastLoginDate(Utils.getCurrentDate()+"");
							processResponse.setCode("S0000");
							processResponse.setStatus("Sucesss");
							processResponse.setMessage("Account Successfully Login.");
							processResponse.setToken(tokenValue);
							processResponse.setIdleTimeOut(idleTime);		
						}
					
					}
					else
					{
						processResponse.setCode("E0000");
						processResponse.setStatus("Jwt Token Genration failed !");
					}
				}		
				// Added by Pramod S for creare jwtToken On login	
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}		
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
		}
		EncryptedResponse encryptResponseData = null;
		
		try {
			encryptResponseData = EncryptProcessResponse.encryptObject(processResponse);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return ResponseEntity.ok(encryptResponseData);
		
	}
	
 	@RequestMapping(value = "/token/refresh", method = RequestMethod.POST)
	public ResponseEntity<?> refreshToken(HttpServletRequest request, HttpServletResponse response) throws JsonGenerationException, JsonMappingException, IOException
 	{	
		String authorizationheader = request.getHeader(HttpHeaders.AUTHORIZATION);
		String username = null;
		long idleTime = 0;
		boolean isError = false;
		JsonObject res = new JsonObject();
		ProcessResponse processResponse = new ProcessResponse();
		String participantId = "";
		
		if (authorizationheader != null && authorizationheader.startsWith("Bearer ")) 
		{
			try 
			{
				String refreshToken = authorizationheader.substring("Bearer ".length());
				
				if(refreshToken != null )
				{ 
					try 
					{
						username = this.jwtUtil.getUsernameFromToken(refreshToken);
					}
					catch (Exception ex) 
					{
						ex.printStackTrace();
						isError = true;
						processResponse.setCode("E0000");
						processResponse.setMessage("Can not refresh invalid token..Please logout");
					}
					
					if(!isError)
					{
						UserMaster um = new UserMaster();
						um.setStrUserId(username);
						um = userMasterService.getUserInformationByUserId(um);
						
						participantId = um.getStrParticipantId();
						idleTime = configurationMasterService.getIdleTime(participantId);
						
						Map<String, String> userhashmap = new HashMap<String, String>();
						userhashmap.put("user_name" , username);
						res = commonApiService.getGeneratedJWTTokenWithIVandPhrase(userhashmap);
						
						String tokenValue = res.get("token").toString();
						tokenValue = tokenValue.replaceAll("\"", "");
						
						if(tokenValue != null && tokenValue.trim().length() > 0)
						{
							jwtTokenService.refreshToken(authorizationheader, "Bearer "+tokenValue );
							
							processResponse.setCode("S0000");
							processResponse.setMessage("Token refresh successfully");
							processResponse.setToken(tokenValue);
							processResponse.setIdleTimeOut(idleTime);
						}
							
					}
		        }
			}
			catch (Exception exception) 
			{

				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}
		}
		
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	 } 

}
