package ams.cms.security;

import java.util.HashMap;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.dao.UserMasterDao;
import ams.cms.model.UserMaster;
import ams.cms.util.EncryptDecryptUtil;

@Service
public class CustomUserDetailsService implements CustomUserDetails
{
	@Autowired
	PreAccountMasterService preAccountMasterService;
	
	@Autowired
	private EncryptDecryptUtil encryptDecryptUtil;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	UserMasterDao userMasterDao;
	 
	
	//SecurityUser securityUser;//Added getting for exiting details
	
	public static HashMap<String, SecurityUser> securityUserMap = new HashMap<>();
	public static HashMap<String, String> usernameMap = new HashMap<>();
	
	public static boolean isByPassRequestApi = false;	
	
	/* old method for login before removal of preAccountMaster
	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException 
	{
		
		PreAccountMaster preAccountMaster = new PreAccountMaster();
		try
		{
			// preAccountMaster.setStrMobileNo(userName);
			preAccountMaster.setUserName(userName);
			preAccountMaster.setStrUserId(userName);
			preAccountMaster = preAccountMasterService.getPreAccountMasterBasedOnUserName(preAccountMaster);
			if (preAccountMaster.getStrID() == null && preAccountMaster.getStrPassword() == null)
			{
				throw new UsernameNotFoundException("UserName Not Found!!!");
			}
		}
		catch (NullPointerException e) 
		{
			e.printStackTrace();
			throw new NullPointerException(""+e);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		String decryptPassword = encryptDecryptUtil.decrypt(preAccountMaster.getStrPassword());
		System.out.println("decryptPassword::"+decryptPassword);
		
		String encyptpassword = passwordEncoder.encode(decryptPassword);
		
		preAccountMaster.setStrPassword(encyptpassword);
		
		return UserFactory.create(preAccountMaster, true);
	}
	 */
	
	//created new for usermaster changes 
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserMaster userMaster = new UserMaster();
		try
		{
			userMaster.setStrUserId(username);
			userMaster = userMasterDao.getUserMasterBasedOnUserName(userMaster);
		
			if (userMaster.getStrID() == null && userMaster.getStrPassword() == null)
			{
				throw new UsernameNotFoundException("UserName Not Found!!!");
			}
		}
		catch (NullPointerException e) 
		{
			e.printStackTrace();
			throw new NullPointerException(""+e);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		String decryptPassword = encryptDecryptUtil.decrypt(userMaster.getStrPassword());
		System.out.println("decryptPassword::"+decryptPassword);
		
		String encyptpassword = passwordEncoder.encode(decryptPassword);
		
		userMaster.setStrPassword(encyptpassword);
		
		return UserFactory.create(userMaster, true);
	}
	//created new for usermaster changes 
	
	
	/*
	@Override 
	public SecurityUser getByPassUserDetails(Map<String, String> bypassMapData) 
	{
		PreAccountMaster preAccountMaster = new PreAccountMaster();
		String userName = bypassMapData.get("user_name");
		isByPassRequestApi = true;
		preAccountMaster.setUserName(userName);
		preAccountMaster.setStrUserId(userName);
		//this.securityUser = UserFactory.create(preAccountMaster, false);
		SecurityUser securityUser = UserFactory.create(preAccountMaster, false);
		securityUserMap.put(userName, securityUser);
		//return this.securityUser;
		return securityUser;
	}
	*/
	
	@Override
	public SecurityUser getByPassUserDetails(Map<String, String> bypassMapData) 
	{
	    UserMaster userMaster = new UserMaster();
		String userName = bypassMapData.get("user_name");
		isByPassRequestApi = true;
		userMaster.setStrUserName(userName);
		userMaster.setStrUserId(userName);
		//this.securityUser = UserFactory.create(preAccountMaster, false);
		SecurityUser securityUser = UserFactory.create(userMaster, false);
		securityUserMap.put(userName, securityUser);
		//return this.securityUser;
		return securityUser;
	}
	
	@Override
	public SecurityUser getUserDetailsByUserName(String userName) 
	{
		//return this.securityUser;
		if (securityUserMap.containsKey(userName))
		{
			return securityUserMap.get(userName);
		}
		return null;
	}
	
	/*
	public void updatejwtToken(String jwtToken)
	{
		this.securityUser.setJwtToken(jwtToken);
	}
	*/
	
	public void updatejwtToken(String jwtToken, String userName) 
	{
		if (securityUserMap.containsKey(userName))
		{
			securityUserMap.get(userName).setJwtToken(jwtToken);
			usernameMap.put(jwtToken, userName);
		}
	}
	
	@Override
	public SecurityUser getByPasUserDetails(Map<String, String> bypassMapData) 
	{
		UserMaster userMaster = new UserMaster();
		String userName = bypassMapData.get("user_name");
		isByPassRequestApi = true;
		userMaster.setStrUserId(userName);
		//this.securityUser = UserFactory.create(preAccountMaster, false);
		SecurityUser securityUser = UserFactory.create(userMaster, false);
		securityUserMap.put(userName, securityUser);
		//return this.securityUser;
		return securityUser;
	}

	@Override
	public boolean removeUserDetailsByUserName(String userName) 
	{
		if (securityUserMap.containsKey(userName))
		{
			securityUserMap.remove(userName);
			return true;
		}
		return false;
	}

	
}
