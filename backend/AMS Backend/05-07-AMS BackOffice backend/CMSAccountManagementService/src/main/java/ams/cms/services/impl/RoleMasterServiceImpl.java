package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.RoleMasterDao;
import ams.cms.model.RoleMaster;
import ams.cms.services.RoleMasterService;
import ams.cms.utility.Utils;

@Service
public class RoleMasterServiceImpl implements RoleMasterService {
	
	@Autowired
	RoleMasterDao roleMasterDao;
	
	@Override
	public RoleMaster saveRole(RoleMaster roleMaster) 
	{
		String roleId = roleMaster.getStrParticipantId().substring(0,3).concat(roleMaster.getStrRoleName());
		roleMaster.setStrRoleId(roleId);
		roleMaster.setStrCreatedDate(Utils.getFormattedDateTimeStr());
		 int alreadyExists = roleMasterDao.isAlreasyExists(roleMaster);
		 if(alreadyExists == 0)
		 {
			 roleMasterDao.save(roleMaster);
		 }
		 else
		 {
			 roleMaster.setStrRoleId("E0000");
		 }
		 return roleMaster;
	}

	@Override
	public List<RoleMaster> getAllRoles(RoleMaster roleMaster) {
		List<RoleMaster> roleList = roleMasterDao.getAllRoles(roleMaster);
		return roleList;
	}

	@Override
	public String userRoleId(RoleMaster roleMaster) {
		return roleMasterDao.userRoleId(roleMaster);
	}

	@Override
	public int isAlreasyExists(RoleMaster roleMaster) {
		return roleMasterDao.isAlreasyExists(roleMaster);
	}

	@Override
	public List<RoleMaster> getAllRolesPagination(RoleMaster roleMaster) {
		List<RoleMaster> roleList = roleMasterDao.getAllRolesPagination(roleMaster);
		return roleList;
	}

}
