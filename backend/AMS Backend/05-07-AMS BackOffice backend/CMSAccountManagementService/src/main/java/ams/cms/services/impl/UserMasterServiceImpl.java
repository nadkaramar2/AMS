package ams.cms.services.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.dao.UserMasterDao;
import ams.cms.model.UserMaster;
import ams.cms.security.SecurityUser;
import ams.cms.security.UserFactory;
import ams.cms.services.UserMasterService;
import ams.cms.util.EncryptDecryptUtil;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class UserMasterServiceImpl implements UserMasterService {

	@Autowired
	private UserMasterDao userMasterDao;
	
	@Autowired
	PreAccountMasterService preAccountMasterService;
	
	@Autowired
	EncryptDecryptUtil encryptDecryptUtil;
	
	public static HashMap<String, SecurityUser> securityUserMap = new HashMap<>();
	
	public static boolean isByPassRequestApi = false;	
	public static HashMap<String, String> usernameMap = new HashMap<>();
	
	@Override
	public UserMaster saveUserMaster(UserMaster userMaster) {
		userMaster.setStrCreatedDate(Utils.getCurrentDate());
		userMasterDao.save(userMaster);
		return userMaster;
	}

	@Override
	public UserMaster getUserInformationByUserId(UserMaster userMaster) {
		UserMaster userInformationObj = userMasterDao.getUserInformationByUserId(userMaster);
		return userInformationObj;
	}

	@Override
	public int UpdateLastLoginDateWithSessionId(UserMaster userMaster) throws Exception {
		return userMasterDao.UpdateLastLoginDateWithSessionId(userMaster);
	}
	
	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException 
	{
		UserMaster userMaster = new UserMaster();
		try
		{
			userMaster.setStrMobileNo(userName);
			userMaster = userMasterDao.getUserInformationByUserId(userMaster);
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
		
		// String decryptPassword = encryptDecryptUtil.decrypt(preAccountMaster.getStrPassword());
		// System.out.println("decryptPassword::"+decryptPassword);
		
		// String encyptpassword = passwordEncoder.encode(decryptPassword);
		
		// preAccountMaster.setStrPassword(encyptpassword);
		
		return UserFactory.create(userMaster, true);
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
	public void updatejwtToken(String jwtToken, String userName) 
	{
		if (securityUserMap.containsKey(userName))
		{
			securityUserMap.get(userName).setJwtToken(jwtToken);
			usernameMap.put(jwtToken, userName);
		}
	}

	@Override
	public int addUserInPreAccountMaster(UserMaster userMaster, String passwd) throws Exception {
		
		PreAccountMaster preAccountMaster = new PreAccountMaster();
		preAccountMaster.setUserName(userMaster.getStrUserId());
		preAccountMaster.setStrPassword(passwd);
		preAccountMaster.setStrMobileNo(userMaster.getStrMobileNo());
		preAccountMaster.setStrFirstName(userMaster.getStrFirstName());
		preAccountMaster.setStrMiddleName(userMaster.getStrMiddleName());
		preAccountMaster.setStrEmailID(userMaster.getStrEmailID());
		preAccountMaster.setStrLastName(userMaster.getStrLastName());
		preAccountMaster.setCity(userMaster.getStrCity());
		preAccountMaster.setCountry(userMaster.getStrCountry());
		preAccountMaster.setAddress(userMaster.getStrAddress1());
		preAccountMaster.setStrGender(userMaster.getStrGender());
		preAccountMaster.setStrIsWeb("Y");
		preAccountMasterService.saveSignUpData(preAccountMaster);
		return 0;
	}

	@Override
	public String userRole(String username) {
		return userMasterDao.userRole(username);
	}

	@Override
	public int isAlreasyExistsUserId(UserMaster userMaster) {
		return userMasterDao.isAlreasyExistsUserId(userMaster);
	}

	@Override
	public int updateUserPassword(UserMaster userMaster) throws Exception {
		PreAccountMaster preAccountMaster = new PreAccountMaster();
		preAccountMaster.setStrMobileNo(userMaster.getStrMobileNo());
		preAccountMaster.setStrPassword(userMaster.getStrPassword());
		int i = preAccountMasterService.updatePassword(preAccountMaster);
		if(i > 0)
		{
			return userMasterDao.updateUserPassword(userMaster);
		}
		return 0;
	}

	@Override
	public List<UserMaster> getAllUsers(UserMaster userMaster) {
		List<UserMaster> allUsers = userMasterDao.getAllUsers(userMaster);
		return allUsers;
	}

	@Override
	public ProcessWebResponse getUserInformationPaginationResponse(UserMaster userMaster,String pageno, String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			//processWebResponse = merchantTransactionMasterDao.merchantTransactionSettledPaginationResponse(merchantTransactionMaster,pageno,offset);
			processWebResponse = userMasterDao.getAllUserInformationPaginationResponse(userMaster,pageno,String.valueOf(offset));
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return processWebResponse;
	}

}
