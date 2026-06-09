package ams.cms.dao;

import java.util.List
;

import ams.cms.model.ParticipantMaster;
import ams.cms.model.TransactionIdTable;
import ams.cms.model.UserAccessMenuMaster;

public interface UserAccessMenuMasterDao extends GenericDao<UserAccessMenuMaster> {

	List<UserAccessMenuMaster> getAccessedMenuList(ParticipantMaster participantMaster);
	
	public int checkAlreadyMenuAccess(UserAccessMenuMaster userAccessMenuMaster);
	
	List<UserAccessMenuMaster> menuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception;
	
	public List<UserAccessMenuMaster> parentmenuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception;
}
