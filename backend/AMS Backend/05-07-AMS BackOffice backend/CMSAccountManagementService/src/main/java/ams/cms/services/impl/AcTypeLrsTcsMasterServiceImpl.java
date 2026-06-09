package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.AcTypeLrsTcsMasterDao;
import ams.cms.model.AcTypeLrsTcsMaster;
import ams.cms.services.AcTypeLrsTcsMasterService;
import ams.cms.utility.Utils;

@Service
public class AcTypeLrsTcsMasterServiceImpl implements AcTypeLrsTcsMasterService 
{
	
	@Autowired
	AcTypeLrsTcsMasterDao acTypeLrsTcsMasterDao;
	
	@Override
	public AcTypeLrsTcsMaster addLrsTcs(AcTypeLrsTcsMaster acTypeLrsTcsMaster) 
	{
			acTypeLrsTcsMaster.setStrDate(Utils.getCurrentDate());
		 acTypeLrsTcsMasterDao.save(acTypeLrsTcsMaster);
		 return acTypeLrsTcsMaster;
	}

	@Override
	public List<AcTypeLrsTcsMaster> getAccountTypeTcsAndLrs(AcTypeLrsTcsMaster acTypeLrsTcsMaster) 
	{
		return  acTypeLrsTcsMasterDao.getAccountTypeTcsAndLrs(acTypeLrsTcsMaster);
	}

}
