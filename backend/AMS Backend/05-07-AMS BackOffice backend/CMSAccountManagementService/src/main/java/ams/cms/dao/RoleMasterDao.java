package ams.cms.dao;

import java.util.List;

import ams.cms.model.RoleMaster;

public interface RoleMasterDao extends GenericDao<RoleMaster>
{
	List<RoleMaster> getAllRoles(RoleMaster roleMaster);
	
	public String userRoleId(RoleMaster roleMaster);
	
	public int isAlreasyExists(RoleMaster roleMaster);

	List<RoleMaster> getAllRolesPagination(RoleMaster roleMaster);
}
