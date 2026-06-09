package ams.cms.services;

import ams.cms.model.RoleMaster;
import java.util.List;

public interface RoleMasterService {
	
	RoleMaster saveRole(RoleMaster roleMaster);
	
	List<RoleMaster> getAllRoles(RoleMaster roleMaster);	
	
	public String userRoleId(RoleMaster roleMaster);
	
	public int isAlreasyExists(RoleMaster roleMaster);

	List<RoleMaster> getAllRolesPagination(RoleMaster roleMaster);
}
