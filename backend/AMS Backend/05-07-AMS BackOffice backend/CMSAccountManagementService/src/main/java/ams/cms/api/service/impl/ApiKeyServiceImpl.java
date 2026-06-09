package ams.cms.api.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.service.ApiKeyService;
import ams.cms.dao.ParticipantAppInfoMasterDao;
import ams.cms.model.ParticipantAppInfoMaster;

@Service
public class ApiKeyServiceImpl implements ApiKeyService{

	
	@Autowired
	private ParticipantAppInfoMasterDao participantAppInfoMasterDao;
	

	@Override
	public ParticipantAppInfoMaster getApiKeyData(ParticipantAppInfoMaster participantAppInfoMaster) 
	{
		ParticipantAppInfoMaster participantAppInfoObject = participantAppInfoMasterDao.getParticipantAppInfoObject(participantAppInfoMaster);
		return participantAppInfoObject;
	}


	@Override
	public ParticipantAppInfoMaster getApiKeyDataV2(ParticipantAppInfoMaster participantAppInfoMaster) {
		ParticipantAppInfoMaster participantAppInfoObject = participantAppInfoMasterDao.getParticipantAppInfoBySubsystemObject(participantAppInfoMaster);
		
		return participantAppInfoObject;
	}

}
