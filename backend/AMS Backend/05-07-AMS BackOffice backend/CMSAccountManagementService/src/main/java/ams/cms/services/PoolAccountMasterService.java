package ams.cms.services;

import java.util.List;

import ams.cms.model.PoolAccountMaster;

public interface PoolAccountMasterService {
	
	public PoolAccountMaster addPoolAccountMasterInfo(PoolAccountMaster poolAccountMaster);

	public int isAlreasyExists(PoolAccountMaster poolAccountMaster);

	public List<PoolAccountMaster> getAllPoolAccountList();
}
