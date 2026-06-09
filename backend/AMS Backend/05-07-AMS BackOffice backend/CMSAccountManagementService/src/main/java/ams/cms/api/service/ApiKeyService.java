package ams.cms.api.service;

import ams.cms.model.ParticipantAppInfoMaster;

public interface ApiKeyService
{
	public ParticipantAppInfoMaster getApiKeyData(ParticipantAppInfoMaster participantAppInfoMaster);

	public ParticipantAppInfoMaster getApiKeyDataV2(ParticipantAppInfoMaster participantAppInfoMaster);
	
	
}
