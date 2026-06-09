package ams.cms.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ams.cms.api.service.ApiKeyService;
import ams.cms.model.ParticipantAppInfoMaster;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/test")
public class APIKeyController {

	
	@Autowired
	private ApiKeyService apiKeyService;
	
	/*@PostMapping("/ping")
	public ResponseEntity<?> getAPIKeysData(@RequestBody ParticipantAppInfoMaster participantAppInfoMaster)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		
		try 
		{
			ParticipantAppInfoMaster apiKeyData = apiKeyService.getApiKeyData(participantAppInfoMaster);
			
			if(apiKeyData != null )
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Success");
				processResponse.setParticipantAppInfoMaster(apiKeyData);
			}
			else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Data not found.");
			}
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		
		return ResponseEntity.ok(processResponse);
		
	}
	*/
	
	@PostMapping("/ping")
	public ResponseEntity<?> getAPIKeysDataV2(@RequestBody ParticipantAppInfoMaster participantAppInfoMaster)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			ParticipantAppInfoMaster apiKeyData = apiKeyService.getApiKeyDataV2(participantAppInfoMaster);
			
			if(apiKeyData != null )
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Success");
				processResponse.setParticipantAppInfoMaster(apiKeyData);
			}
			else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Data not found.");
			}
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		
		return ResponseEntity.ok(processResponse);
		
	}
	
}
