package ams.cms.api.service.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.google.gson.JsonObject;

import io.jsonwebtoken.Claims;
import ams.cms.api.service.CommonApiService;
import ams.cms.jwt.JwtUtil;
import ams.cms.model.DeviceIdMaster;
import ams.cms.model.UserMaster;
import ams.cms.security.CustomUserDetailsService;
import ams.cms.services.ConfigurationMasterService;
import ams.cms.services.DeviceIdMasterService;
import ams.cms.services.UserMasterService;

@Service
public class CommonApiServiceImpl implements CommonApiService
{
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	
	@Autowired
	private UserMasterService userMasterService;
	
	@Autowired
	private DeviceIdMasterService deviceIdMasterService;
	
	@Autowired
	private ConfigurationMasterService configurationMasterService;
	
	@Override
	public String getGeneratedJWTToken(Map<String, String> userHashMap)
	{
		UserDetails userDetails = null;
		String userName = "";
		if ("BY-PASS-REQ-API".equalsIgnoreCase(userHashMap.get("USER_NAME")))
		{
			userName = userHashMap.get("USER_NAME");
			userDetails = this.customUserDetailsService.getByPassUserDetails(userHashMap);
		}
		else 
		{
			userName = userHashMap.get("USER_NAME");
			userDetails = this.customUserDetailsService.loadUserByUsername(userHashMap.get("USER_NAME"));
		}
		String jwtToken = jwtUtil.generateToken(userDetails);
		
		//this.customUserDetailsService.updatejwtToken(jwtToken);
		this.customUserDetailsService.updatejwtToken(jwtToken, userName);
		
		return jwtToken;
	}
	
	//Added by Sunny soni for new token generation Start

	@Override
	public JsonObject getGeneratedJWTTokenWithIVandPhrase(Map<String, String> userHashMap)
	{
		JsonObject res = new JsonObject();
		String userName = "";
		
		long idletimeout = 0;
		try 
		{
			UserDetails userDetails = null;
			//if ("by-pass-req-api".equalsIgnoreCase(userHashMap.get("user_name")))
			if (userHashMap.containsKey("user_name") &&  userHashMap.get("user_name")!=null)
			{
				userName = userHashMap.get("user_name");
				userDetails = this.customUserDetailsService.getByPassUserDetails(userHashMap);
				idletimeout = getIdleTimeOut(userName);
			}
			else 
			{
				userName = userHashMap.get("USER_NAME");
				userDetails = this.userMasterService.loadUserByUsername(userHashMap.get("USER_NAME"));
				idletimeout = getIdleTimeOut(userName);
			}
			
			Claims claims = jwtUtil.generateClaims(userDetails);
			
			res.addProperty("iv", jwtUtil.getIVPhraseFromClaim(claims));
			res.addProperty("pharse", jwtUtil.getPhraseFromClaim(claims));			
			
			String jwtToken = jwtUtil.generateToken(claims,idletimeout);
			res.addProperty("token", jwtToken);
			
			//this.customUserDetailsService.updatejwtToken(jwtToken);
			
			this.customUserDetailsService.updatejwtToken(jwtToken, userName);
			
			return res;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	//Added by Sunny soni for new token generation End
	
	@Override
	public String getGenertedJWTToken(Map<String, String> userHashMap)
	{
		UserDetails userDetails = null;
		String userName = "";
		if ("BY-PASS-REQ-API".equalsIgnoreCase(userHashMap.get("USER_NAME")))
		{
			userName = userHashMap.get("USER_NAME");
			userDetails = this.userMasterService.getByPasUserDetails(userHashMap);
		}
		else 
		{
			userName = userHashMap.get("USER_NAME");
			userDetails = this.userMasterService.loadUserByUsername(userHashMap.get("USER_NAME"));
		}
		String jwtToken = jwtUtil.generateToken(userDetails);
		
		//this.customUserDetailsService.updatejwtToken(jwtToken);
		this.customUserDetailsService.updatejwtToken(jwtToken, userName);
		
		try
		{
			saveDeviceIdInfo(userName, jwtToken);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return jwtToken;
	}
	
	//Added by Sunny soni for new token generation Start

	@Override
	public JsonObject getGenertedJWTTokenWithIVandPhrase(Map<String, String> userHashMap)
	{
		JsonObject res = new JsonObject();
		String userName = "";
		long idletimeout = 0;
		try 
		{
			UserDetails userDetails = null;
			//if ("by-pass-req-api".equalsIgnoreCase(userHashMap.get("user_name")))
			if (userHashMap.containsKey("user_name") &&  userHashMap.get("user_name")!=null)
			{
				userName = userHashMap.get("user_name");
				userDetails = this.userMasterService.getByPasUserDetails(userHashMap);
				idletimeout = getIdleTimeOut(userName);
			}
			else 
			{
				userName = userHashMap.get("USER_NAME");
				userDetails = this.userMasterService.loadUserByUsername(userHashMap.get("USER_NAME"));
				idletimeout = getIdleTimeOut(userName);
			}
			
			Claims claims = jwtUtil.generateClaims(userDetails);
			
			res.addProperty("iv", jwtUtil.getIVPhraseFromClaim(claims));
			res.addProperty("pharse", jwtUtil.getPhraseFromClaim(claims));			
			
			String jwtToken = jwtUtil.generateToken(claims ,idletimeout);
			res.addProperty("token", jwtToken);
			
			//this.customUserDetailsService.updatejwtToken(jwtToken);
			
			this.userMasterService.updatejwtToken(jwtToken, userName);
			
			saveDeviceIdInfo(userName, jwtToken);
			
			return res;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void saveDeviceIdInfo(String deviceId, String jwtToken) throws Exception
	{
		DeviceIdMaster deviceIdMaster = new DeviceIdMaster();
		deviceIdMaster.setDeviceId(deviceId);
		deviceIdMaster.setTokenId(jwtToken);
		deviceIdMasterService.saveDeviceTokenInfo(deviceIdMaster);
	}
	
	public long getIdleTimeOut(String userName)
	{
		String participantId ="";
		long idletimeout = 0;
		try 
		{
			UserMaster um = new UserMaster();
			um.setStrUserId(userName);
			um = userMasterService.getUserInformationByUserId(um);
				
			participantId = um.getStrParticipantId();
			idletimeout = configurationMasterService.getIdleTime(participantId);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return idletimeout;
	}

	@Override
	public JsonObject getGeneratedJWTTokenWithIVandPhrase(Map<String, String> userHashMap, long idleTime) 
	{
		JsonObject res = new JsonObject();
		String userName = "";
		
		long idletimeout = 0;
		try 
		{
			UserDetails userDetails = null;
			//if ("by-pass-req-api".equalsIgnoreCase(userHashMap.get("user_name")))
			if (userHashMap.containsKey("user_name") &&  userHashMap.get("user_name")!=null)
			{
				userName = userHashMap.get("user_name");
				userDetails = this.customUserDetailsService.getByPassUserDetails(userHashMap);
				//idletimeout = getIdleTimeOut(userName);
				idletimeout = idleTime;
			}
			else 
			{
				userName = userHashMap.get("USER_NAME");
				userDetails = this.userMasterService.loadUserByUsername(userHashMap.get("USER_NAME"));
				//idletimeout = getIdleTimeOut(userName);
				idletimeout = idleTime;
			}
			
			Claims claims = jwtUtil.generateClaims(userDetails);
			
			res.addProperty("iv", jwtUtil.getIVPhraseFromClaim(claims));
			res.addProperty("pharse", jwtUtil.getPhraseFromClaim(claims));			
			
			String jwtToken = jwtUtil.generateToken(claims,idletimeout);
			res.addProperty("token", jwtToken);
			
			//this.customUserDetailsService.updatejwtToken(jwtToken);
			
			this.customUserDetailsService.updatejwtToken(jwtToken, userName);
			
			return res;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
