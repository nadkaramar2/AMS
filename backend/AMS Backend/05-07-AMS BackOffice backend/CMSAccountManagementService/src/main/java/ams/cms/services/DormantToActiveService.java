package ams.cms.services;

import java.util.List;

import ams.cms.model.DormantToActiveMaster;

public interface DormantToActiveService 
{
	List<DormantToActiveMaster> getPendingCheckerUserList(DormantToActiveMaster dormantToActiveMaster);

	List<DormantToActiveMaster> getDormantAuthorizedList(DormantToActiveMaster dormantToActiveMaster);

	List<DormantToActiveMaster> getDormantRejectedList(DormantToActiveMaster dormantToActiveMaster);

	

}
