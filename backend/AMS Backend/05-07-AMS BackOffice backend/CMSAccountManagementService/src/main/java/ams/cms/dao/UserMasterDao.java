package ams.cms.dao;

import java.util.List;

import ams.cms.model.UserMaster;
import ams.cms.util.ProcessWebResponse;

public interface UserMasterDao extends GenericDao<UserMaster>  {

	UserMaster getUserInformationByUserId(UserMaster userMaster);
	
	int UpdateLastLoginDateWithSessionId(UserMaster userMaster) ;
	
	public String userRole(String user);
	
	public int isAlreasyExistsUserId(UserMaster userMaster);

	int updateUserPassword(UserMaster userMaster);

	//created new for login - logout
	UserMaster getUserMasterBasedOnUserName(UserMaster userMaster);
	//created new for login - logout

	List<UserMaster> getAllUsers(UserMaster userMaster);

	ProcessWebResponse getAllUserInformationPaginationResponse(UserMaster userMaster, String pageno, String rwcount);
}
