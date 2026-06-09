package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.PoolAccountMasterDao;
import ams.cms.model.PoolAccountMaster;
import ams.cms.services.PoolAccountMasterService;
import ams.cms.utility.Utils;

@Service
public class PoolAccountMasterServiceImpl implements PoolAccountMasterService{
	
	@Autowired
	PoolAccountMasterDao poolAccountMasterDao;
	
	@Override
	public int isAlreasyExists(PoolAccountMaster poolAccountMaster) {
		return poolAccountMasterDao.isAlreasyExists(poolAccountMaster);
	}

	@Override
	public List<PoolAccountMaster> getAllPoolAccountList() {
		// TODO Auto-generated method stub
		return poolAccountMasterDao.getAllPoolAccountList();
	}

	@Override
	public PoolAccountMaster addPoolAccountMasterInfo(PoolAccountMaster poolAccountMaster) {
		poolAccountMaster.setStrCreatedDate(Utils.getCurrentDate());
		poolAccountMasterDao.save(poolAccountMaster);
		return poolAccountMaster;
	}

}
