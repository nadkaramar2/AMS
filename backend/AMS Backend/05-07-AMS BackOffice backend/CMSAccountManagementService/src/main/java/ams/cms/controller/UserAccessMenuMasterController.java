package ams.cms.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountCreation;
import ams.cms.model.MenuResponse;
import ams.cms.model.UserAccessMenuMaster;
import ams.cms.model.UserAccessMenuRequest;
import ams.cms.services.UserAccessMenuMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("useraccessmenu")
public class UserAccessMenuMasterController {
	
	@Autowired
	UserAccessMenuMasterService userAccessMenuMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(path = "/saveuseraccessmenu", method = RequestMethod.POST)
	public ResponseEntity<?> saveUserAccessMenu(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> saveUserAccessMenu(@RequestBody UserAccessMenuRequest userAccessMenuRequest) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserAccessMenuRequest userAccessMenuRequest = new ObjectMapper().readValue(decryptPayloadReq, UserAccessMenuRequest.class);
			
			List<UserAccessMenuMaster> userAccessMenuRequestObj =  userAccessMenuMasterService.saveListOfUserAccessMaster(userAccessMenuRequest);
			if (userAccessMenuRequestObj != null && userAccessMenuRequestObj.size()>0 ) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("User Acess Menu  Created");
				processResponse.setUserAccessMenuMasters(userAccessMenuRequestObj);
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while Saving User");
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
	//	return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(path = "/saveuseraccesmenu", method = RequestMethod.POST)
	public ResponseEntity<?> saveUserAccesMenu(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> saveUserAccesMenu(@RequestBody UserAccessMenuMaster userAccessMenuMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserAccessMenuMaster userAccessMenuMaster = new ObjectMapper().readValue(decryptPayloadReq, UserAccessMenuMaster.class);
			
		//	UserAccessMenuMaster userAccessMenuRequestObj =  userAccessMenuMasterService.saveUserAccessMaster(userAccessMenuMaster);
			processResponse =  userAccessMenuMasterService.saveUserAccessMaster(userAccessMenuMaster);
			if (processResponse.getUserAccessMenuMaster() != null && processResponse.getUserAccessMenuMaster().getStrID() != null ) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("User Acess Menu  Created");
				processResponse.setUserAccessMenuMaster(processResponse.getUserAccessMenuMaster());
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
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
	
	@RequestMapping(path = "/menusByRole", method = RequestMethod.POST)
	//public ResponseEntity<?> menusByRole(@RequestBody UserAccessMenuMaster userAccessMenuMaster) 
	public ResponseEntity<?> menusByRole(HttpServletRequest request, @RequestBody PayloadRequest req)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		List<MenuResponse> menuNamesFinal = new ArrayList<MenuResponse>();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserAccessMenuMaster userAccessMenuMaster = new ObjectMapper().readValue(decryptPayloadReq, UserAccessMenuMaster.class);
			
			List<UserAccessMenuMaster> userAccessMenuMasterList =  userAccessMenuMasterService.menuByRole(userAccessMenuMaster);
			
			List<UserAccessMenuMaster> userAccessParentMenuMasterList =  userAccessMenuMasterService.parentmenuByRole(userAccessMenuMaster);
			
			
			
			userAccessParentMenuMasterList.forEach(i -> {
				MenuResponse menuResponseObj = new MenuResponse();
				List<UserAccessMenuMaster> listMenuMaster = new ArrayList<>();
				
				menuResponseObj.setParentMenuId(i.getStrparentMenuId());
				menuResponseObj.setParentMenuName(i.getStrParentMenu());
				menuResponseObj.setUserMenuList(listMenuMaster);
				
				for(int j =0; j<userAccessMenuMasterList.size(); j++)
				{
					
					if(i.getStrparentMenuId().equalsIgnoreCase(userAccessMenuMasterList.get(j).getStrparentMenuId()))
					{
						listMenuMaster.add(userAccessMenuMasterList.get(j));
					}
				}
				
				menuNamesFinal.add(menuResponseObj);	
			});
			
			if (userAccessMenuMasterList != null && userAccessMenuMasterList.size() > 0 ) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("User Acess Menu Created");
				processResponse.setMenuResponseList(menuNamesFinal);
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
			e.printStackTrace();
		}
		
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
	//	return ResponseEntity.ok(processResponse);
	}
	
	@RequestMapping(path = "/parentmenusByRole", method = RequestMethod.POST)
	public ResponseEntity<?> parentmenusByRole(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> parentmenusByRole(@RequestBody UserAccessMenuMaster userAccessMenuMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			UserAccessMenuMaster userAccessMenuMaster = new ObjectMapper().readValue(decryptPayloadReq, UserAccessMenuMaster.class);
			
			List<UserAccessMenuMaster> userAccessMenuMasterList =  userAccessMenuMasterService.parentmenuByRole(userAccessMenuMaster);
			if (userAccessMenuMasterList != null && userAccessMenuMasterList.size() > 0 ) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("User Acess Menu Created");
				processResponse.setUserAccessMenuMasters(userAccessMenuMasterList);
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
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
	
	@RequestMapping(path = "/saveuseraccesmenubyList", method = RequestMethod.POST)
	public ResponseEntity<?> saveUserAccesMenubyList(HttpServletRequest request, @RequestBody PayloadRequest req)
	//public ResponseEntity<?> saveUserAccesMenubyList(@RequestBody List<UserAccessMenuMaster> userAccessMenuMasterList) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			List<UserAccessMenuMaster> userAccessMenuMasterList = new ObjectMapper().readValue(decryptPayloadReq, new TypeReference<List<UserAccessMenuMaster>>(){});

			processResponse =  userAccessMenuMasterService.saveUserAccessMastersList(userAccessMenuMasterList);
			if (processResponse.getUserAccessMenuMaster() != null && processResponse.getUserAccessMenuMaster().getStrID() != null ) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("User Acess Menu  Created");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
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

}
