package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ConfigurationMasterDao;
import ams.cms.services.ConfigurationMasterService;

@Service
public class ConfigurationMasterServiceImpl implements ConfigurationMasterService
{

	@Autowired
	ConfigurationMasterDao configurationMasterDao;
	
	@Override
	public long getIdleTime(String particiapntId) {
		// TODO Auto-generated method stub
		return configurationMasterDao.getIdleTime(particiapntId);
	}

}
