package ams.cms.services.impl;


import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.controller.CommonApiController;
import ams.cms.dao.UserAccessMenuMasterDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.UserAccessMenuMaster;
import ams.cms.model.UserAccessMenuRequest;
import ams.cms.services.UserAccessMenuMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@Service
public class UserAccessMenuMasterServiceImpl implements UserAccessMenuMasterService {
	
	private AMSLogger amsLogger = AMSLogger.getInstance(CommonApiController.class);
	
	@Autowired(required=false)
	UserAccessMenuMasterDao userAccessMenuMasterDao;
	
//	@Autowired
	//UserAccessMenuMasterService userAccessMenuMasterService;
	@Override
	public List<UserAccessMenuMaster> saveListOfUserAccessMaster(UserAccessMenuRequest userAccessMenuRequest) 
	{
		List<UserAccessMenuMaster> userAccessMenuMasters = new ArrayList<>();
		if(userAccessMenuRequest != null) 
		{
			userAccessMenuRequest.getMenuMasterList().forEach(m->
			{
				UserAccessMenuMaster userAccessMenuMaster = new UserAccessMenuMaster();
				userAccessMenuMaster.setStrCreatedBy(userAccessMenuRequest.getCreatedBy());
				userAccessMenuMaster.setStrMenuId(m.getStrMenuId());
				userAccessMenuMaster.setStrMenuName(m.getStrMenuName());
				userAccessMenuMaster.setStrMenuRoleId(userAccessMenuRequest.getStrRoleId());
				userAccessMenuMaster.setStrUserId(userAccessMenuRequest.getStrUserId());
				UserAccessMenuMaster userAccessMenuMasterObj;
				try 
				{
					ProcessWebResponse processWebResponse = saveUserAccessMaster(userAccessMenuMaster);
				} catch (Exception e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
					amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
				}
//				if(userAccessMenuMasterObj != null) {
//					userAccessMenuMasters.add(userAccessMenuMasterObj);
//				}
			});
		}
		return userAccessMenuMasters;
		
	}
	@Override
	public ProcessWebResponse saveUserAccessMaster(UserAccessMenuMaster userAccessMenuMaster) throws Exception 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		String value = userAccessMenuMaster.getStrMenuId();
		String[] splitValues = value.split("~sep~");
		
		userAccessMenuMaster.setStrMenuId(splitValues[0]);
		userAccessMenuMaster.setStrparentMenuId(splitValues[1]);
		userAccessMenuMaster.setStrMenuName(splitValues[2]);
		userAccessMenuMaster.setStrCreatedDate(Utils.getCurrentFormattedDate());
		int CheckAlreadyRegistered = userAccessMenuMasterDao.checkAlreadyMenuAccess(userAccessMenuMaster);
		if(CheckAlreadyRegistered == 0)
		{
			 userAccessMenuMasterDao.save(userAccessMenuMaster);
			 processWebResponse.setUserAccessMenuMaster(userAccessMenuMaster);
		}
		else
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setMessage("Menu Already Assigned.");
			processWebResponse.setStatus("Failed");
		}
		return processWebResponse;
	}
	@Override
	public List<UserAccessMenuMaster> menuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception {
		return userAccessMenuMasterDao.menuByRole(userAccessMenuMaster);
	}
	@Override
	public List<UserAccessMenuMaster> parentmenuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception {
		return userAccessMenuMasterDao.parentmenuByRole(userAccessMenuMaster);
	}
	@Override
	public ProcessWebResponse saveUserAccessMastersList(List<UserAccessMenuMaster> userAccessMenuMasterList) throws Exception {
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		
		for(UserAccessMenuMaster userAccessMenuMaster:userAccessMenuMasterList)
		{
			String value = userAccessMenuMaster.getStrMenuId();
			String[] splitValues = value.split("~sep~");
			
			userAccessMenuMaster.setStrMenuId(splitValues[0]);
			userAccessMenuMaster.setStrparentMenuId(splitValues[1]);
			userAccessMenuMaster.setStrMenuName(splitValues[2]);
			userAccessMenuMaster.setStrCreatedDate(Utils.getCurrentFormattedDate());
			int CheckAlreadyRegistered = userAccessMenuMasterDao.checkAlreadyMenuAccess(userAccessMenuMaster);
			if(CheckAlreadyRegistered == 0)
			{
				userAccessMenuMasterDao.save(userAccessMenuMaster);
				processWebResponse.setCode("S0000");
				processWebResponse.setMessage("Successfully Assigned.");
				processWebResponse.setStatus("Success");
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setMessage("Menu Already Assigned.");
				processWebResponse.setStatus("Failed");
			}
		}
		return processWebResponse;
	}

	
	
}
