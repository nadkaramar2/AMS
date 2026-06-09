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

import ams.cms.config.EncryptDecryptConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.MenuListResponse;
import ams.cms.model.MenuMaster;
import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.model.ParticipantMaster;
import ams.cms.services.MenuMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/menuMaster")
public class MenuMasterController 
{
	
	@Autowired
	EncryptDecryptConfig encryptDecryptData;
	
	@Autowired
	MenuMasterService menuMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	//for login and getting how many menu this user can access
	@RequestMapping(path = "/byparticipantid", method = RequestMethod.POST)
	public ResponseEntity<?> getCountrylist(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getCountrylist(@RequestBody ParticipantMaster participantMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantMaster participantMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantMaster.class);
			
			List<MenuListResponse> menuMastersList =  menuMasterService.getMenuMasterListByParticipantId(participantMaster);

			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				
				processResponse.setMenuMastersList(menuMastersList);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Menu List fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while fetching Menu List");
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
	}
	
	
	@RequestMapping(path = "/getallmenulist", method = RequestMethod.POST)
	public ResponseEntity<?> getallMenuList() 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			List<MenuMaster> menuMastersList =  menuMasterService.getallMeneuList();

			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				processResponse.setMenuMasters(menuMastersList);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Menu List fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while fetching Menu List");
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
	}
	
	
	@RequestMapping(path = "/getallunaccessedmeunlist", method = RequestMethod.POST)
	public ResponseEntity<?> getallUnAccessedMenuList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getallUnAccessedMenuList(@RequestBody ParticipantMaster participantMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			ParticipantMaster participantMaster = new ObjectMapper().readValue(decryptPayloadReq, ParticipantMaster.class);
			
			List<MenuMaster> menuMastersList =  menuMasterService.getallUnAccessedMenuList(participantMaster);

			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				processResponse.setMenuMasters(menuMastersList);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Menu List fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while fetching Menu List");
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
	}
	
	@RequestMapping(path = "/getallunAssiginedlist", method = RequestMethod.POST)
	public ResponseEntity<?> getallUnAssignedMenuList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getallUnAssignedMenuList(@RequestBody MenuMaster menuMaster) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MenuMaster menuMaster = new ObjectMapper().readValue(decryptPayloadReq, MenuMaster.class);
			
			List<MenuMaster> menuMastersList =  menuMasterService.getallUnAssignedMenuList(menuMaster);

			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				processResponse.setMenuMasters(menuMastersList);
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Menu List fetched successfully");
			} 
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failure");
				processResponse.setMessage("Exception while fetching Menu List");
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
	}
	
	
}
