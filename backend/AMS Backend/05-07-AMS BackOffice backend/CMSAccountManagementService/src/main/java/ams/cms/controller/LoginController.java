package ams.cms.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import ams.cms.jwt.JwtAuthenticationFilter;
import ams.cms.model.AccountCreation;
import ams.cms.model.UserLogin;
import ams.cms.model.UserMaster;
import ams.cms.services.UserLoginService;
import ams.cms.services.UserMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.SignInResponseParam;
import ams.cms.utility.UserSessioncontrolMgt;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/LoginController")
public class LoginController
{
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	UserSessioncontrolMgt userSessionControlmgt;
	
	@Autowired
	private UserLoginService serviceProvider;
	
	@Autowired
	private UserMasterService userMasterService;

	@RequestMapping(value = "/signIn", method = RequestMethod.POST)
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
			passWord = passWord.trim();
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

//					logger.debug("validateSession - propMin[" + propMin + "] diff[" + diff + "] currentDate[" + currentDate
//							+ "] activeDate[" + activeDate + "] diffMinutes[" + diffMinutes + "] confActiveMin[15]");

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
				
				String sessionId = userSessionControlmgt.CreateSessionRecord(userMaster);
				UpdateLastLoginDateWithSessionId(userId, sessionId,  JwtAuthenticationFilter.jwtTokenData);
				
				processWebResponse.setStrSessionId(sessionId);
				processWebResponse.setUserId(userId);
				processWebResponse.setStrParticipantId(userMaster.getStrParticipantId());
				UserMaster userMasterList = userMasterService.getUserInformationByUserId(userMaster);
				
				if (userMasterList.getStrUserId() != null)
				{
					if(userMasterList.getStrPassword().equalsIgnoreCase(passWord))
					{
						UserMaster userMasterInfo = userMasterService.getUserInformationByUserId(userMasterList);
						processWebResponse.setUserMasterObj(userMasterInfo);
						processWebResponse.setStrUserName(userMasterList.getStrUsername());
						processWebResponse.setMessage("Accounts Information fetched Successfully.");
						processWebResponse.setCode("S0000");
						processWebResponse.setMessage("USER_SESSION_IS_ACTIVE");
						processWebResponse.setStatus("Success");
					}
					else
					{
						processWebResponse.setMessage("Invalid Credentials.");
						processWebResponse.setCode("E0000");
						processWebResponse.setStatus("Failed");
					}
				}
				else
				{
					processWebResponse.setMessage("Please Register for Account.");
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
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

//	@RequestMapping(value = "/getAcountInfo", method = RequestMethod.POST)
//	public ResponseEntity<?> getAcountInfo(@RequestBody PayloadReqRes req) throws Exception 
//	{
//		ProcessWebResponse processResponse = new ProcessWebResponse();
//		try 
//		{
//			PreAccountMaster preAccountMaster = new ObjectMapper().readValue("", PreAccountMaster.class);
//			System.out.println(preAccountMaster);
//
//			CustomerIdCreation customerIdCreation = new CustomerIdCreation();
//			customerIdCreation.setStrCustId(preAccountMaster.getCust_id());
//			String getAccNoCreated = customerIdService.getIsAccNoCreated(customerIdCreation, preAccountMaster.getAccount_Type());
//
//			if (getAccNoCreated.equalsIgnoreCase("N")) 
//			{
//				processResponse.setCode("S0000");
//				processResponse.setStatus("Success");
//				processResponse.setMessage("Please Wait, Your Account Creation is in Under Process!");
//			} 
//			else
//			{
//				processResponse.setCode("S0000");
//				processResponse.setStatus("Success");
//				
//				AccountMaster accountMaster = new AccountMaster();
//				accountMaster.setStrCustId(preAccountMaster.getCust_id());
//				accountMaster.setStrAccountType(preAccountMaster.getAccount_Type());
//				AccountMaster acmaster = accountMasterApiService.getCreditFlagOnCustId(accountMaster);
//
//				processResponse.setCust_id(acmaster.getStrCustId());
//				processResponse.setAccount_Type(acmaster.getStrAccountType());
//				processResponse.setAccountNumber(acmaster.getStrAccountNumber());
//				processResponse.setUserId(acmaster.getStrMobileNo());
//				processResponse.setIsCreditTypeAccount(acmaster.getStrIsCreditType());
//				processResponse.setMessage("Account Information fetched Successfully.");
//			}
//
//		} 
//		catch (Exception e) 
//		{
//			processResponse.setCode("E0000");
//			processResponse.setStatus("Failed");
//			processResponse.setMessage("Internal Server Error - " + e.getMessage());
//		}
//		return ResponseEntity.ok(processResponse);
//	}
//
//	@RequestMapping(value = "/getUpdatedAcountsList", method = RequestMethod.POST)
//	public ResponseEntity<?> getUpdatedAcountsList(@RequestBody PayloadReqRes req) throws Exception 
//	{
//		ProcessWebResponse processResponse = new ProcessWebResponse();
//		try 
//		{
//			List<AccountCreation> accountCreations = accountMasterService.getUpdatedAccountsListForApp(accountCreation);
//			if (accountCreations != null && accountCreations.size() > 0)
//			{
//				processResponse.setCode("S0000");
//				processResponse.setStatus("Success");
//				processResponse.setMessage("Accounts Information fetched Successfully.");
//				processResponse.setAccountHolderName(accountCreations.get(0).getStrAccountHolderName());
//			}
//			else
//			{
//				processResponse.setCode("E0000");
//				processResponse.setStatus("Failed");
//				processResponse.setMessage("Cust id not Correct for fetching updated account lists.");
//			}
//		} 
//		catch (Exception e) 
//		{
//			processResponse.setCode("E0000");
//			processResponse.setStatus("Failed");
//			processResponse.setMessage("Internal Server Error - " + e.getMessage());
//		}
//		return ResponseEntity.ok(processResponse);
//	}
	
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
	
	private void UpdateLastLoginDateWithSessionId(String userId, String sessionId,  String jwtToken)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			UserMaster userMaster = new UserMaster();
			userMaster.setStrUserId(userId);
			userMaster.setStrSessionId(sessionId);
			userMaster.setStrLastLoginDate(Utils.getCurrentDate());
			userMaster.setStrJwtToken(jwtToken);
			processWebResponse.setStrLastLoginDate(userMaster.getStrLastLoginDate());
			int i = userMasterService.UpdateLastLoginDateWithSessionId(userMaster);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			System.out.println(e);
		}
	}


}
