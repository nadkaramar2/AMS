package ams.cms.encryptdecrypt;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.service.ApiKeyService;
import ams.cms.model.ParticipantAppInfoMaster;

@Component
public class KeysSetter {

	private String secretKey;
	
	@Autowired
	private ApiKeyService apiKeyService;
	
	@PostConstruct
    public void loadData() {
		
		ParticipantAppInfoMaster participantAppInfoMaster = new ParticipantAppInfoMaster();
		participantAppInfoMaster.setStrParticipantSubSystem("montra_backoffice");
		ParticipantAppInfoMaster apiKeyData = apiKeyService.getApiKeyDataV2(participantAppInfoMaster);
		
        if (apiKeyData != null) {
        	
        	secretKey = apiKeyData.getStrSecretKey();
        	
        } else {
            
            throw new RuntimeException("Failed to Participant Key in the Database");
        }
    }

    public String getSecretKey() {
        return secretKey;
    }
	
}
