package ams.cms.security;

import ams.cms.api.model.PreAccountMaster;
import ams.cms.model.UserMaster;

public class UserFactory 
{
	public static SecurityUser create(PreAccountMaster preAccountMaster, boolean isAlreadyLogin)
	{
		String userName = null;
		String password = null;
		
		if (preAccountMaster.getUserName() != null)
		{
			userName = preAccountMaster.getUserName();
		}
		else if (preAccountMaster.getStrMobileNo() != null)
		{
			userName = preAccountMaster.getStrMobileNo();
		}
		 
		if (preAccountMaster.getStrPassword() != null)
		{
			password = preAccountMaster.getStrPassword();
		}
		
		//password = preAccountMaster.getEncryptedPassword();
		
		return new SecurityUser(userName, password, null, isAlreadyLogin);
	}
	
	public static SecurityUser create(UserMaster userMaster, boolean isAlreadyLogin)
	{
		String userName = null;
		String password = null;
		
		if (userMaster.getStrUserId() != null)
		{
			userName = userMaster.getStrUserId();
		}
		else if (userMaster.getStrMobileNo() != null)
		{
			userName = userMaster.getStrMobileNo();
		}
		 
		if (userMaster.getStrPassword() != null)
		{
			password = userMaster.getStrPassword();
		}
		
		//password = preAccountMaster.getEncryptedPassword();
		
		return new SecurityUser(userName, password, null, isAlreadyLogin);
	}
	
}
