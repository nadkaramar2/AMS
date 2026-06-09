package ams.cms.utility;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.model.UserLogin;
import ams.cms.model.UserMaster;
import ams.cms.services.UserLoginService;

@Component
public class UserSessioncontrolMgt 
{
	@Autowired
	private UserLoginService serviceProvider;

	public String CreateSessionRecord(UserMaster userMaster) throws Exception {

		String sessionId = TokenUtils.generteSessionId(userMaster);
		System.out.println("CreateSession - sessionId [" + sessionId + "]");
		UserLogin userLogin = new UserLogin();
		userLogin.setLoginTime(TokenUtils.getDate());
		userLogin.setActiveTime(userLogin.getLoginTime());
		userLogin.setIpAddress("");
		userLogin.setSessionId(sessionId);
		userLogin.setUserId(userMaster.getStrUserId());
		userLogin.setStatus("A");

		serviceProvider.saveUserLogin(userLogin);

		System.out.println("validateLoginOtp - userLogin:\n" + TokenUtils.convertJsonToString(userLogin));
		return sessionId;
	}

	public String logOutSessionUpdate(UserMaster userMaster)
	{

		List<UserLogin> userLoginList = serviceProvider.getUserLoginDetail(userMaster.getStrUserId(),userMaster.getStrSessionId());
		
		if (null == userLoginList) {

			String message = "No record found";

			return message;
		}
		
		System.out.println("Size:::"+userLoginList.size());

		if (userLoginList.size() != 1) {

			String message = "Multiple record found";

			return message;
		}

		UserLogin userLoginDb = userLoginList.get(0);

		userLoginDb.setLogoutTime(TokenUtils.getDate()); 
		userLoginDb.setStatus("I");

		serviceProvider.updateUserLogin(userLoginDb);

		int result = serviceProvider.updateUserLogin(userLoginDb);
		if (result > 0) {
			return "Success";
		}
		return "Failure";
	}

	public String validateLoginSession(UserMaster userMaster) {

		System.out.println("validateLoginSession - Request-\n" + userMaster);

		List<UserLogin> userLoginList = serviceProvider.getUserLoginDetail(userMaster.getStrSessionId());

		if (null == userLoginList) {

			String message = "No record found";

			return message;
		}

		if (userLoginList.size() != 1) {

			String message = "Multiple record found";

			return message;
		}

		UserLogin userLoginDb = userLoginList.get(0);

		if (!("A".equalsIgnoreCase(userLoginDb.getStatus()))) {

			String message = "Session Expired";

			return message;

		}

		return null;
	}

	public String updateLoginSession(UserMaster userMaster) {

		List<UserLogin> userLoginList = serviceProvider.getUserLoginDetail(userMaster.getStrID(),
				userMaster.getStrSessionId());

		if (null == userLoginList) {

			String message = "No record found";

			return message;
		}

		if (userLoginList.size() != 1) {

			String message = "Multiple record found";

			return message;
		}

		UserLogin userLoginDb = userLoginList.get(0);

		if (!("A".equalsIgnoreCase(userLoginDb.getStatus()))) {

			String message = "Invalid Session";

			return message;

		}

		userLoginDb.setActiveTime(new Date());
		serviceProvider.updateUserLogin(userLoginDb);
		String message = "Successfull";

		return message;
	} 

	public String terminateActiveSession(UserMaster userMaster)
	{

		System.out.println("terminateActiveSession - Request-\n" + userMaster);

		List<UserLogin> userLoginList = serviceProvider.getUserLoginDetail(userMaster.getStrMobileNo(),
				userMaster.getStrSessionId());

		if (null == userLoginList) {

			String message = "No record found";

			return message;
		}

		if (userLoginList.size() != 1) {

			String message = "Multiple record found";

			return message;
		}

		UserLogin userLoginDb = userLoginList.get(0);

		if (!("A".equalsIgnoreCase(userLoginDb.getStatus()))) {

			String message = "Invalid Session";

			return message;

		}

		userLoginDb.setStatus("T");
		userLoginDb.setActiveTime(new Date());
		serviceProvider.updateUserLogin(userLoginDb);

		String message = "Success";

		return message;
	}

	//created new 
	public void updateLogoutTime(UserMaster userMaster)
	{
		serviceProvider.updateLogoutTimeAndTerminateSession(userMaster.getStrUserId());
	}
	//created new 
}
