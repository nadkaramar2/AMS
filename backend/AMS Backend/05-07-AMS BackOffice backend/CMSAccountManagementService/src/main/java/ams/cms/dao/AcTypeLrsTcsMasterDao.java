package ams.cms.dao;

import java.util.List;

import ams.cms.model.AcTypeLrsTcsMaster;

public interface AcTypeLrsTcsMasterDao extends GenericDao<AcTypeLrsTcsMaster> 
{

	List<AcTypeLrsTcsMaster> getAccountTypeTcsAndLrs(AcTypeLrsTcsMaster acTypeLrsTcsMaster);

}
