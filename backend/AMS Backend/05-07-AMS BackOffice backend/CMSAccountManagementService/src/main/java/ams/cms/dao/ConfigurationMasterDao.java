package ams.cms.dao;

import ams.cms.model.ConfigurationMaster;

public interface  ConfigurationMasterDao extends GenericDao<ConfigurationMaster> 
{
	public long getIdleTime(String particiapntId);
}
