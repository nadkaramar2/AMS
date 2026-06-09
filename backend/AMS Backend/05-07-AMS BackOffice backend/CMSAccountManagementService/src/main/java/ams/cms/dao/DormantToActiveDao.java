package ams.cms.dao;

import java.util.List;

import ams.cms.model.DormantToActiveMaster;

public interface DormantToActiveDao extends GenericDao<DormantToActiveMaster>{

	List<DormantToActiveMaster> getPendingCheckerUserList(DormantToActiveMaster dormantToActiveMaster);

	DormantToActiveMaster findDormantToActiveRequest(DormantToActiveMaster dormantToActiveMaster);

	int updateDormantToActiveByAccountNumber(DormantToActiveMaster dormantToActiveMaster);

	int updateDormantToActiveByAccountNumberForReject(DormantToActiveMaster dormantToActiveMaster);

	
	List<DormantToActiveMaster> getDormantAuthorizedList(DormantToActiveMaster dormantToActiveMaster);

	List<DormantToActiveMaster> getDormantRejectedList(DormantToActiveMaster dormantToActiveMaster);

}
