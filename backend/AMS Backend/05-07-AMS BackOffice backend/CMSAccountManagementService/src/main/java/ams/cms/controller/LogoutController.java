package ams.cms.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.jwt.JwtUtil;
import ams.cms.model.MenuMaster;
import ams.cms.model.UserMaster;
import ams.cms.services.UserLoginService;
import ams.cms.services.UserMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.PayloadReqRes;
import ams.cms.utility.UserSessionControl;
import ams.cms.utility.UserSessioncontrolMgt;

@RestController
@RequestMapping("/LogoutController")
public class LogoutController
{
	@Autowired
	PreAccountMasterService preAccountMasterService;

	@Autowired
	UserSessionControl userController;
	
	@Autowired
	UserSessioncontrolMgt userSessioncontrolMgt;

	@Autowired 
	JwtUtil jwtUtil;
	
	@Autowired
	UserMasterService userMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@Autowired
	private UserLoginService userLoginService;
	
	@RequestMapping(value = "/signOut", method = RequestMethod.POST)
	public ResponseEntity<?> signnOut(HttpServletRequest request, @RequestBody PayloadRequest req) 
//	public ResponseEntity<?> signnOut(@RequestBody UserMaster userMaster) throws Exception
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			userMaster = userMasterService.getUserInformationByUserId(userMaster);
			String sessionLogout = userSessioncontrolMgt.logOutSessionUpdate(userMaster);

			userSessioncontrolMgt.updateLogoutTime(userMaster);
			
			if (sessionLogout.equalsIgnoreCase("Success"))
			{
				processResponse.setStatus("S0000");
				processResponse.setResult("Success");
				processResponse.setMessage("Logout Successfull.");
			} 
			else
			{
				processResponse.setStatus("E0000");
				processResponse.setResult("Failure");
				processResponse.setMessage("Logout Failed");
			}
		}
		catch (Exception e)
		{
			processResponse.setStatus("E0000");
			processResponse.setResult("Failure");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processResponse);
	}

}
