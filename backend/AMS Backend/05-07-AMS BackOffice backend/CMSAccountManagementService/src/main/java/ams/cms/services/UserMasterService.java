package ams.cms.services;

import java.util.List;
import java.util.Map;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import ams.cms.model.UserMaster;
import ams.cms.security.SecurityUser;
import ams.cms.util.ProcessWebResponse;

public interface UserMasterService {
	
	UserMaster saveUserMaster(UserMaster userMaster);

	UserMaster getUserInformationByUserId(UserMaster userMaster);
	
	int UpdateLastLoginDateWithSessionId(UserMaster userMaster) throws Exception;
	
	UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException ;
	
	public SecurityUser getByPasUserDetails(Map<String, String> bypassMapData) ;
	
	public void updatejwtToken(String jwtToken, String userName) ;
	
	public int addUserInPreAccountMaster(UserMaster userMaster, String passwd) throws Exception;
	
	public String userRole(String username);
	
	public int isAlreasyExistsUserId(UserMaster userMaster);
	
	public int updateUserPassword(UserMaster userMaster) throws Exception;

	List<UserMaster> getAllUsers(UserMaster userMaster);

	ProcessWebResponse getUserInformationPaginationResponse(UserMaster userMaster, String pageno, String rwcount);
}
