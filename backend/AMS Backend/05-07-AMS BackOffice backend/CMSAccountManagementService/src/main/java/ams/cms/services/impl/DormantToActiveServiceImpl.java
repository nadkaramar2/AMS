package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.DormantToActiveDao;
import ams.cms.model.DormantToActiveMaster;
import ams.cms.services.DormantToActiveService;

@Service
public class DormantToActiveServiceImpl implements DormantToActiveService
{

	@Autowired
	DormantToActiveDao dormantToActiveDao;
	
	@Override
	public List<DormantToActiveMaster> getPendingCheckerUserList(DormantToActiveMaster dormantToActiveMaster) {
		
		return dormantToActiveDao.getPendingCheckerUserList(dormantToActiveMaster);
	}

	@Override
	public List<DormantToActiveMaster> getDormantAuthorizedList(DormantToActiveMaster dormantToActiveMaster) {
		return dormantToActiveDao.getDormantAuthorizedList(dormantToActiveMaster);
	}

	@Override
	public List<DormantToActiveMaster> getDormantRejectedList(DormantToActiveMaster dormantToActiveMaster) {
		return dormantToActiveDao.getDormantRejectedList(dormantToActiveMaster);
	}

	

}
