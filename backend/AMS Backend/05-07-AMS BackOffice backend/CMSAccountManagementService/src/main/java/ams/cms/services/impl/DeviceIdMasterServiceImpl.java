package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.DeviceIdMasterDao;
import ams.cms.model.DeviceIdMaster;
import ams.cms.services.DeviceIdMasterService;

@Service
public class DeviceIdMasterServiceImpl implements DeviceIdMasterService {
	
	@Autowired
	DeviceIdMasterDao deviceIdMasterDao;
	
	@Override
	public DeviceIdMaster saveDeviceTokenInfo(DeviceIdMaster deviceIdMaster) throws Exception {
		deviceIdMasterDao.save(deviceIdMaster);
		return null;
	}

}
