package ams.cms.dao;

import java.util.List;

import ams.cms.model.PoolAccountMaster;

public interface PoolAccountMasterDao  extends GenericDao<PoolAccountMaster> {
	
	int isAlreasyExists(PoolAccountMaster poolAccountMaster);

	List<PoolAccountMaster> getAllPoolAccountList();

}
