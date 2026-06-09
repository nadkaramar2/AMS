package ams.cms.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreation;
import ams.cms.model.UserMaster;
import ams.cms.notification.EmailTemplate;
import ams.cms.notification.email.EmailService;
import ams.cms.services.UserMasterService;
import ams.cms.util.EncryptDecryptUtil;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("usermaster")
public class UserMasterController {
	
	@Autowired
	UserMasterService userMasterService;
	
	@Autowired
	EncryptDecryptUtil encryptDecryptUtil;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(path = "/saveusermaster", method = RequestMethod.POST)
	//public ResponseEntity<?> saveUserMaster(@RequestBody UserMaster userMaster) 
	public ResponseEntity<?> saveUserMaster(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			int isAlreadyExistCount = userMasterService.isAlreasyExistsUserId(userMaster);
			
			
			
			if(isAlreadyExistCount == 0)		
			{
				String passwd = encryptDecryptUtil.encrypt(userMaster.getStrPassword());
				userMaster.setStrPassword(passwd);
				UserMaster userMasterObj =  userMasterService.saveUserMaster(userMaster);
				userMasterService.addUserInPreAccountMaster(userMasterObj, passwd);
				if (userMasterObj != null && userMasterObj.getStrID() != null) 
				{
					processResponse.setCode("S0000");
					processResponse.setStatus("Success");
					processResponse.setMessage("User Created");
					processResponse.setUserMaster(userMasterObj.getStrID());
					
				} 
				else 
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failure");
					processResponse.setMessage("Exception while Saving User");
				}
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("User Already Exists.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		// return ResponseEntity.ok("{}");
		 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	
	
	@RequestMapping(path = "/getuserinformationbyid", method = RequestMethod.GET)
	//public ResponseEntity<?> getUserInformationByUserId(@RequestBody UserMaster userMaster) 
	public ResponseEntity<?> getUserInformationByUserId(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{

			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			UserMaster useMasterObj =  userMasterService.getUserInformationByUserId(userMaster);
			if (useMasterObj != null ) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("User Fetch Scussefully");
				processResponse.setUserMasterObj(useMasterObj);
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while Fetching User");
			}

		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		// return ResponseEntity.ok("{}");
		 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(path = "/changePassword", method = RequestMethod.GET)
	//public ResponseEntity<?> changePassword(@RequestBody UserMaster userMaster) 
	public ResponseEntity<?> changePassword(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			UserMaster useMasterObj =  userMasterService.getUserInformationByUserId(userMaster);
			if ( useMasterObj != null ) 
			{
				String passwd = encryptDecryptUtil.encrypt(userMaster.getStrPassword());
				userMaster.setStrPassword(passwd);
				userMaster.setStrMobileNo(useMasterObj.getStrMobileNo());
				int i = userMasterService.updateUserPassword(userMaster);
				if(i > 0)
				{
					processResponse.setCode("S0000");
					processResponse.setStatus("Success");
					processResponse.setMessage("Password Changed Successfully");
				}
				else
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
				}
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while Fetching User");
			}

		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		 EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  		return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(value = "/forgotPassword", method = RequestMethod.POST)
	//public ResponseEntity<?> processToForgotPassword(@RequestBody UserMaster userMaster) 
	public ResponseEntity<?> processToForgotPassword(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		EmailTemplate emailTemplate = new EmailTemplate(); 
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
		//	PreAccountMaster preAccountMaster1 = preAccountMasterService.getPreAccountMasterData(null, preAccountMaster.getStrEmailID());
			UserMaster useMasterObj =  userMasterService.getUserInformationByUserId(userMaster);
			if (useMasterObj == null) 
			{
				processResponse.setStatus("Failed");
				processResponse.setCode("E0000");
				processResponse.setMessage("Email ID Not Found.");
			}
			else
			{
				String passwd = encryptDecryptUtil.encrypt(Utils.getRandomString(8));
				useMasterObj.setStrPassword(passwd);
				int i = userMasterService.updateUserPassword(useMasterObj);
				emailTemplate.setStrFrom("contactus@amstechnologies.com");
				emailTemplate.setStrTo(useMasterObj.getStrEmailID());
				emailTemplate.setStrSubject("Regarding to Forgot Password");
				emailTemplate.setStrText("Dear User, "
						+ "<br/><br/> Your Password is : "+encryptDecryptUtil.decrypt(passwd)+"<br/><br/><br/>"
						+ "Powered by AMS Technologies Pvt Ltd");
				
				emailService.sendSimpleHtmlContentMessage(emailTemplate);
				processResponse.setStatus("Success");
				processResponse.setCode("S0000");
				processResponse.setMessage("Please check. Password sent on your registered email.");
			}
		}
		catch (Exception e)
		{
			processResponse.setStatus("Failed");
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
		//return ResponseEntity.ok( processResponse );
	}
	
	//created new 
	@RequestMapping(value = "/getAllUsers", method = RequestMethod.POST) 
	public ResponseEntity<?> getAllUsers(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			List<UserMaster> allUsers = userMasterService.getAllUsers(userMaster);
			
			 if(allUsers != null && allUsers.size() > 0)
			  { 
				  processWebResponse.setUserList(allUsers);
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Retrieved.");
			  }
			  else 
			  {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Data not Found "); 
			  }
//			return allUsers;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	
	
	
	@RequestMapping(value = "/viewUsers/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	//public ResponseEntity<?> processToForgotPassword(@RequestBody UserMaster userMaster) 
	public ResponseEntity<?> processToViewUserReport(HttpServletRequest request, 
			@RequestBody PayloadRequest req,
			@PathVariable String pageno, @PathVariable String rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserMaster userMaster = new ObjectMapper().readValue(decryptPayloadReq, UserMaster.class);
			
			processResponse = userMasterService.getUserInformationPaginationResponse(userMaster,pageno,rwcount);

			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
			return ResponseEntity.ok(encryptProcessResponse);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	}
	//created new 
}
