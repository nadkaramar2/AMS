package ams.cms.api.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.api.model.RewardPointAccountStatementResponse;
import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.api.service.RewardPointStatementService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;

@RestController
@RequestMapping("/rewardPoints")
public class RewardPointStatementController 
{
	
	@Autowired
	private RewardPointStatementService rewardPointStatementService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/statement", method = RequestMethod.POST)
	public ResponseEntity<?> updateTypeCreation(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getRewardPointStatement(@RequestBody RewardPointAccountStatement rewardPointAccountStatement )
	{
		RewardPointAccountStatementResponse processResponse = new RewardPointAccountStatementResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RewardPointAccountStatement rewardPointAccountStatement = new ObjectMapper().readValue(decryptPayloadReq, RewardPointAccountStatement.class);
			
			processResponse = rewardPointStatementService.getRewardPointStatement(rewardPointAccountStatement);
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setSuccess(false);
			processResponse.setMessage("Internal Server Error - "+e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}
	
	
}
