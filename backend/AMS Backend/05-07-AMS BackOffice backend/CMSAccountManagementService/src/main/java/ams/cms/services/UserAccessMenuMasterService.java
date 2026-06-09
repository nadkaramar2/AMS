package ams.cms.services;

import java.util.List
;

import ams.cms.model.UserAccessMenuMaster;
import ams.cms.model.UserAccessMenuRequest;
import ams.cms.util.ProcessWebResponse;

public interface UserAccessMenuMasterService {

	List<UserAccessMenuMaster>  saveListOfUserAccessMaster(UserAccessMenuRequest userAccessMenuRequest);
	
	ProcessWebResponse  saveUserAccessMaster(UserAccessMenuMaster userAccessMenuMaster) throws Exception;
	
	List<UserAccessMenuMaster> menuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception;
	
	List<UserAccessMenuMaster> parentmenuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception;
	
	ProcessWebResponse  saveUserAccessMastersList(List<UserAccessMenuMaster> userAccessMenuMaster) throws Exception;
}
