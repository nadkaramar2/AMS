package ams.cms.handler;


import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.ThirdPartyBankAppInfo;
import ams.cms.api.model.ThirdPartyBankTokenInfo;
import ams.cms.api.response.BankAccountInfoResponse;
import ams.cms.api.response.ThirdPartyBankTokenResponse;
import ams.cms.api.response.ThirdPartyHeaderRequest;
import ams.cms.api.service.ThirdPartyBankAppInfoService;
import ams.cms.api.service.ThirdPartyBankTokenInfoService;
import ams.cms.api.utitlity.Utils;

import ams.cms.logger.AMSLogger;
import ams.cms.util.DeclineErrorCodeDescr;
import ams.cms.util.ProcessResponse;
import ams.cms.utility.ThirdPartyRequestParam;

@Component
public class ThirdPartyBankHandlerImpl implements ThirdPartyBankHandler
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ThirdPartyBankHandlerImpl.class);

	@Autowired
	private ThirdPartyBankAppInfoService thirdPartyBankAppInfoService;
	
	@Autowired
	private Environment environment;

	@Autowired
	private ThirdPartyBankTokenInfoService thirdPartyBankTokenInfoService;

	@Override
	public ProcessResponse getBankAccountBalance(ThirdPartyRequestParam thirdPartyRequestParam, ProcessResponse processResponse) 
	{
		try 
		{
			ThirdPartyBankAppInfo thirdPartyBankAppInfo = new ThirdPartyBankAppInfo();
			thirdPartyBankAppInfo.setStrParticipantId(thirdPartyRequestParam.getStrParticipantId());
			
			ThirdPartyBankTokenResponse thirdPartyBankTokenResponse = getAccessTokenFromBankServer(thirdPartyBankAppInfo);	
			System.out.println("Check ThirdPartyBankTokenResposne:::"+thirdPartyBankTokenResponse);
			if (thirdPartyBankTokenResponse != null && thirdPartyBankTokenResponse.getAccessToken() != null && thirdPartyBankTokenResponse.getAccessToken().trim().length() > 0) 
			{
				
			//	String serverUrl = environment.getProperty("bank_account_balance_url");				
				String serverUrl = "https://api-sandbox.accessbankplc.com/fintech/v3/getAccountBalance";
						
				System.out.println("check serverUrl::"+serverUrl);
				ThirdPartyHeaderRequest thirdPartyHeaderRequest = new ThirdPartyHeaderRequest();
				thirdPartyHeaderRequest.setOcpApimSubscriptionKey(thirdPartyBankTokenResponse.getThirdPartyBankAppInfo().getOcpApimSubscriptionKey().trim());
				thirdPartyHeaderRequest.setAuthorization(thirdPartyBankTokenResponse.getAccessToken().trim());
				thirdPartyHeaderRequest.setMediaType(MediaType.APPLICATION_JSON);
				
				HttpHeaders headers = getRequestHeader(thirdPartyHeaderRequest);				
			    System.out.println("check headers::"+headers);

				Map<String, Object> requestBody = new HashMap<>();
			//	requestBody.put("auditId", getUpdatedAuditId(thirdPartyBankTokenResponse.getThirdPartyBankAppInfo()));	
				requestBody.put("auditId", Utils.getAlphaNumericAuditId(41));	
			    requestBody.put("appId", thirdPartyBankTokenResponse.getThirdPartyBankAppInfo().getAppId());
			    requestBody.put("accountNumber", thirdPartyRequestParam.getAccountNumber());
			    
			    amsLogger.writeInfoLog("---->>> Inside getNonAccessBankFundTransferStatus requestBody::"+requestBody);
			      
				HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestBody, headers);
				    
			    String resp = new RestTemplate().postForObject(serverUrl, request, String.class);
			    amsLogger.writeInfoLog("Inside getNonAccessBankFundTransferStatus response str::"+resp);
			    System.out.println("Check Response resp::"+resp);
			    
			    BankAccountInfoResponse bankAccountInfoResponse = new ObjectMapper().readValue(resp, BankAccountInfoResponse.class);
			    amsLogger.writeInfoLog("---->>> Inside getNonAccessBankFundTransferStatus otherBankResponse::"+bankAccountInfoResponse);
			    System.out.println("check Bank Account Response::"+bankAccountInfoResponse);
			    if (bankAccountInfoResponse != null) 
			    {
			    	if (bankAccountInfoResponse.getSuccess()) 
			    	{
			    		processResponse.setCode("S0000");
			    		processResponse.setStatus("Success");
			    		processResponse.setMessage("Successfully Retrieve transaction info.");
			    		processResponse.setBankAccountInfo(bankAccountInfoResponse);
			    	}
			    	else
			    	{
			    		processResponse.setCode("E0000");
			    		processResponse.setStatus("Failed");
			    		processResponse.setMessage(bankAccountInfoResponse.getMessage());
			    	}
			    }
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Access Token not get from Bank Server !");
			}
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage(DeclineErrorCodeDescr.SEC00040.value);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}
	
	private ThirdPartyBankTokenResponse getAccessTokenFromBankServer(ThirdPartyBankAppInfo thirdPartyBankAppInfo) 
	{
		ThirdPartyBankTokenResponse thirdPartyBankTokenResponse = null;
		try 
		{
			boolean isRequiredToUpdate = false;
			boolean isRequiredToServerCall = true;
			
			ThirdPartyBankTokenInfo thirdPartyBankTokenInfo = new ThirdPartyBankTokenInfo();
			thirdPartyBankTokenInfo.setStrParticipantId(thirdPartyBankAppInfo.getStrParticipantId());
			
			ThirdPartyBankTokenInfo thirdPartyBankTokenInfo2 = thirdPartyBankTokenInfoService.getThirdPartyBankTokenInfo(thirdPartyBankTokenInfo);
			System.out.println("check list thirdPartyBankTokenInfo2 Data::"+thirdPartyBankTokenInfo2);
			
			if (thirdPartyBankTokenInfo2 != null && thirdPartyBankTokenInfo2.getExpiresOn() != null && thirdPartyBankTokenInfo2.getExpiresOn().trim().length() > 0) 
			{
				isRequiredToUpdate = true;
				boolean isNegativeDiffer = Utils.isTimeDifferenceInNegative(thirdPartyBankTokenInfo2.getExpiresOn().trim());
				if (!isNegativeDiffer) 
				{
					isRequiredToServerCall = false;
				}
			}
			
			ThirdPartyBankAppInfo thirdPartyBankAppInfoInst = thirdPartyBankAppInfoService.getThirdPartyBankAppInfoBasedOnParticipant(thirdPartyBankAppInfo);
			if (thirdPartyBankAppInfoInst !=null && thirdPartyBankAppInfoInst.getOcpApimSubscriptionKey() != null && thirdPartyBankAppInfoInst.getOcpApimSubscriptionKey().trim().length() > 0) 
			{
				if (isRequiredToServerCall) 
				{
				 //	String serverUrl = environment.getProperty("bank_token_api_url");
					String serverUrl = "https://api-sandbox.accessbankplc.com/token/v1/";
					
					ThirdPartyHeaderRequest thirdPartyHeaderRequest = new ThirdPartyHeaderRequest();
					thirdPartyHeaderRequest.setOcpApimSubscriptionKey(thirdPartyBankAppInfoInst.getOcpApimSubscriptionKey().trim());
					thirdPartyHeaderRequest.setMediaType(MediaType.APPLICATION_FORM_URLENCODED);
					
					HttpHeaders headers = getRequestHeader(thirdPartyHeaderRequest);
					
					MultiValueMap<String, Object> requestBody = new LinkedMultiValueMap<>(); //MultiValueMap used when you're content type is application/x-www-form-urlencoded
				    
				 	requestBody.add("grant_type", thirdPartyBankAppInfoInst.getGrantType());
				    requestBody.add("resource", thirdPartyBankAppInfoInst.getResource());
				    requestBody.add("client_id", thirdPartyBankAppInfoInst.getAppId());			   
				    requestBody.add("client_secret", thirdPartyBankAppInfoInst.getClientSecret());
				    
				    amsLogger.writeInfoLog("---->>> Inside getAccessTokenFromBankServer requestBody::"+requestBody);
				      
					HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<MultiValueMap<String, Object>>(requestBody, headers);
					    
				    String resp = new RestTemplate().postForObject(serverUrl, request, String.class);
				    amsLogger.writeInfoLog("Inside getAccessTokenFromBankServer response str::"+resp);
				    
				    thirdPartyBankTokenResponse = new ObjectMapper().readValue(resp, ThirdPartyBankTokenResponse.class);
				    
				    if (thirdPartyBankTokenResponse != null) 
				    {
				    	thirdPartyBankTokenResponse.setThirdPartyBankAppInfo(thirdPartyBankAppInfoInst);
					    
					    ThirdPartyBankTokenInfo thirdPartyBankTokenInfoIns = new ThirdPartyBankTokenInfo();
					    thirdPartyBankTokenInfoIns.setTokenType(thirdPartyBankTokenResponse.getTokenType());
					    thirdPartyBankTokenInfoIns.setExpiresIn(thirdPartyBankTokenResponse.getExpiresIn());
					    thirdPartyBankTokenInfoIns.setExtExpiresIn(thirdPartyBankTokenResponse.getExtExpiresIn());
					    thirdPartyBankTokenInfoIns.setExpiresOn(thirdPartyBankTokenResponse.getExpiresOn());      
					    thirdPartyBankTokenInfoIns.setNotBefore(thirdPartyBankTokenResponse.getNotBefore()); 
					    thirdPartyBankTokenInfoIns.setResource(thirdPartyBankTokenResponse.getResource());
					    thirdPartyBankTokenInfoIns.setAccessToken(thirdPartyBankTokenResponse.getAccessToken());
				    	
				    	thirdPartyBankTokenInfoIns.setStrParticipantId(thirdPartyBankAppInfo.getStrParticipantId());
				    	
					    if (isRequiredToUpdate) 
					    {
					    	thirdPartyBankTokenInfoService.updateThirdPartyBankTokenInfo(thirdPartyBankTokenInfoIns);
					    }
					    else 
					    {
					    	thirdPartyBankTokenInfoService.saveThirdPartyBankTokenInfo(thirdPartyBankTokenInfoIns);
					    }
				    }				    
				}
				else 
				{
					thirdPartyBankTokenResponse = new ThirdPartyBankTokenResponse();
					thirdPartyBankTokenResponse.setAccessToken(thirdPartyBankTokenInfo2.getAccessToken());
					thirdPartyBankTokenResponse.setThirdPartyBankAppInfo(thirdPartyBankAppInfoInst);
				}				
			}
		}
		catch (Exception e) 
		{
			System.out.println("check Excpetion line Error Code::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		amsLogger.writeInfoLog("Inside getAccessTokenFromBankServer thirdPartyBankTokenResponse::"+thirdPartyBankTokenResponse);
		return thirdPartyBankTokenResponse;
	}
	
	private HttpHeaders getRequestHeader(ThirdPartyHeaderRequest thirdPartyHeaderRequest) 
	{
		HttpHeaders header = new HttpHeaders();			
		header.setContentType(thirdPartyHeaderRequest.getMediaType());
		
		if (thirdPartyHeaderRequest !=null && thirdPartyHeaderRequest.getOcpApimSubscriptionKey() != null && thirdPartyHeaderRequest.getOcpApimSubscriptionKey().trim().length() > 0) 
		{
			header.set("Ocp-Apim-Subscription-Key", thirdPartyHeaderRequest.getOcpApimSubscriptionKey().trim());
		}
		if (thirdPartyHeaderRequest !=null && thirdPartyHeaderRequest.getAuthorization() != null && thirdPartyHeaderRequest.getAuthorization().trim().length() > 0) 
		{
			header.set("Authorization", "Bearer "+thirdPartyHeaderRequest.getAuthorization().trim());
		}		
		return header;
	}
	
	private String getUpdatedAuditId(ThirdPartyBankAppInfo thirdPartyBankAppInfo) 
	{
		String resAuditId = "";
		try
		{
			String julianYear = Utils.getJulianYear();			
			String julianDate = Utils.getJulianDate();
			
			String incrementedValue = "000000";			
			if (thirdPartyBankAppInfo.getLastAuditSerNo()!= null && thirdPartyBankAppInfo.getLastAuditSerNo().trim().length() > 0) 
			{
				incrementedValue = Utils.getIncrementedValue(thirdPartyBankAppInfo.getLastAuditSerNo());
			}
			else 
			{
				incrementedValue = Utils.getIncrementedValue(incrementedValue);
			}			
			
			resAuditId = thirdPartyBankAppInfo.getInitialValue() + julianYear + julianDate + incrementedValue;			
			
			thirdPartyBankAppInfo.setAuditId(resAuditId);
			thirdPartyBankAppInfo.setYear(julianYear);
			thirdPartyBankAppInfo.setJulianDate(julianDate); 
			thirdPartyBankAppInfo.setLastAuditSerNo(incrementedValue);
			
			thirdPartyBankAppInfoService.updateThirdPartyBankAppInfo(thirdPartyBankAppInfo);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		amsLogger.writeInfoLog("Inside getUpdatedAuditId resAuditId=["+resAuditId+"]");
		System.out.println("check AuditId Update::"+resAuditId);
		return resAuditId;
	}
	
}
