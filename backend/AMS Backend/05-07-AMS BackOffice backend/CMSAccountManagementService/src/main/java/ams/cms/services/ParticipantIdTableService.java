package ams.cms.services;

import ams.cms.model.ParticipantIdTable;

public interface ParticipantIdTableService {
	
	ParticipantIdTable addParticipant(ParticipantIdTable participantIdTable) throws Exception;
	
	public String getparticipantid(String participantName);
}
