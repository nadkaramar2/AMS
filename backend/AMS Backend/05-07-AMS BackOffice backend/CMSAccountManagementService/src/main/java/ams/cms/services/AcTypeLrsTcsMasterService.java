package ams.cms.services;

import java.util.List;

import ams.cms.model.AcTypeLrsTcsMaster;

public interface AcTypeLrsTcsMasterService {
	
	AcTypeLrsTcsMaster addLrsTcs(AcTypeLrsTcsMaster acTypeLrsTcsMaster);

	List<AcTypeLrsTcsMaster> getAccountTypeTcsAndLrs(AcTypeLrsTcsMaster acTypeLrsTcsMaster);
}
