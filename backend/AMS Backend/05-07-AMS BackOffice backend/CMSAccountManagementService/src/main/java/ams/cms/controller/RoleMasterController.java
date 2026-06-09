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
import ams.cms.model.RoleMaster;
import ams.cms.services.RoleMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/roleMaster")
public class RoleMasterController {
	
	@Autowired
	RoleMasterService roleMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/addRole", method = RequestMethod.POST)
	//public ResponseEntity<?> addRole(@RequestBody RoleMaster roleMaster)
	public ResponseEntity<?> addRole(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RoleMaster roleMaster = new ObjectMapper().readValue(decryptPayloadReq, RoleMaster.class);
			
			RoleMaster roleMasterObj = roleMasterService.saveRole(roleMaster);
			if(!roleMasterObj.getStrRoleId().equals("E0000"))
			{
			  if(roleMasterObj != null && roleMasterObj.getStrId() != null)
			  { 
				  processWebResponse.setCode("S0000");
				  processWebResponse.setStatus("Sucess");
				  processWebResponse.setMessage("Data Successfully Save.");
				  processWebResponse.setRoleMaster(roleMasterObj);
			  }
			  else 
			  {
				  processWebResponse.setCode("E0000"); 
				  processWebResponse.setStatus("Failed");
				  processWebResponse.setMessage("Data Not Saved "); 
			  }
			}
			else 
			{
			  processWebResponse.setCode("E0000"); 
			  processWebResponse.setStatus("Failed");
			  processWebResponse.setMessage("Role Already Exists."); 
			}	
		}
		catch (Exception e)
		{
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
			//return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getRoles", method = RequestMethod.POST)
	//public ResponseEntity<?> getRoles(@RequestBody RoleMaster roleMaster)
	public ResponseEntity<?> getRoles(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RoleMaster roleMaster = new ObjectMapper().readValue(decryptPayloadReq, RoleMaster.class);
			
			 List<RoleMaster> roleList =  roleMasterService.getAllRoles(roleMaster);
			
			  if(roleList != null && roleList.size() > 0)
			  { 
				  processWebResponse.setRoleList(roleList);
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
		}
		catch (Exception e)
		{
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
		//	return ResponseEntity.ok(processWebResponse);
	}
	
	//created new 
	@RequestMapping(value = "/getAllRoles", method = RequestMethod.POST)
	//public ResponseEntity<?> getRoles(@RequestBody RoleMaster roleMaster)
	public ResponseEntity<?> getAllRolesPagination(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			RoleMaster roleMaster = new ObjectMapper().readValue(decryptPayloadReq, RoleMaster.class);
			
			 List<RoleMaster> roleList =  roleMasterService.getAllRolesPagination(roleMaster);
			
			  if(roleList != null && roleList.size() > 0)
			  { 
				  processWebResponse.setRoleList(roleList);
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
		}
		catch (Exception e)
		{
			System.out.println("Exception in ::"+e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	//created new 
}
