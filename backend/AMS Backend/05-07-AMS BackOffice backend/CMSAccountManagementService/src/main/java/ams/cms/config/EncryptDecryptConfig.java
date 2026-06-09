package ams.cms.config;

import java.security.SecureRandom;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mobile.device.Device;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;

import ams.cms.util.ProcessResponse;
import ams.cms.utility.PayloadReqRes;
import ams.cms.utility.TokenUtils;
import ams.cms.jwt.JwtUtil;
import ams.cms.util.AesUtil;
import ams.cms.util.Constants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class EncryptDecryptConfig 
{

	private static ObjectMapper mapper = new ObjectMapper();

	@Autowired
	private TokenUtils tokenUtils;
	
	@Autowired
	private JwtUtil jwtUtil;

	Constants constant;

	//public PayloadReqRes encryptPayloadReqRes(PayloadReqRes req, ProcessResponse result, Claims claim) {
	public PayloadReqRes encryptPayloadReqRes(PayloadReqRes req, ProcessResponse result) 
	{
		try
		{
			AesUtil aesUtil = new AesUtil(256, 1000);
			//Added By Sunny Soni for getting validate request claim Start
			Claims claim = jwtUtil.getRequestClaim();
			//Added By Sunny Soni for getting validate request claim End
			
			String data = aesUtil.encrypt(req.getSalt(), jwtUtil.getIVPhraseFromClaim(claim), jwtUtil.getPhraseFromClaim(claim), this.convertJsonToString(result));
			
			req.setPayload(data);
			req.setCode("S0000");
		} 
		catch (Exception e)
		{
			req.setCode("E0000");
			e.printStackTrace();
		}
		return req;
	}
	
	public String decryptPayloadReqRes(PayloadReqRes req) throws Exception
	{
		AesUtil aesUtil = new AesUtil(256, 1000);
			
		Claims claim = jwtUtil.getRequestClaim();

		String decryptedData = aesUtil.decrypt(req.getSalt(), jwtUtil.getIVPhraseFromClaim(claim), jwtUtil.getPhraseFromClaim(claim), req.getPayload());
		
		return decryptedData;
	}
	

	public String convertJsonToString(Object obj) 
	{
		String reqres = "";
		try
		{
			reqres = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
		} 
		catch (JsonProcessingException e) 
		{
			e.printStackTrace();
		}

		return reqres;
	}
}
