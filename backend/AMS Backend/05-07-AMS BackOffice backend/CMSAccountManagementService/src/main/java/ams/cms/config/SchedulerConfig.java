package ams.cms.config;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import ams.cms.dao.JwtTokenDao;
import ams.cms.model.JwtToken;
import ams.cms.model.UserMaster;
import ams.cms.services.ConfigurationMasterService;
import ams.cms.services.JwtTokenService;
import ams.cms.services.UserLoginService;
import ams.cms.services.UserMasterService;

@Component
public class SchedulerConfig {
	
	@Autowired
	private JwtTokenService jwtTokenService;
	
	@Autowired
	JwtTokenDao jwtTokenDao;
	
	@Autowired
	UserMasterService userMasterService;
	
	@Autowired
	ConfigurationMasterService configurationService;
	
	@Autowired
	UserLoginService userLoginService;
	//@Autowired
	//private ConfigurationRepo config;*/
	
   @Scheduled(fixedRate = 10000)
   public void fixedRateSch() throws Exception  {
	   
	   SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	   String currenttime =dateFormat.format(new Date());
	   
	   System.out.println("---Scheduler...");
	   
	   int tc=0;
	   Date timefromdb;
	   long mins=0;
	   long idletimeout = 0;
	   String participantId ="";
	   
	   try 
	   {
		   List<JwtToken> JwtTokenList =  jwtTokenService.selectAllToken();
		   
		   System.out.println("JwtTokenList ->"+JwtTokenList);
		   
		   if(JwtTokenList != null && JwtTokenList.size() > 0 )
		   {
			   System.out.println("JwtTokenList.get(0).getUserId() ->"+JwtTokenList.get(0).getUserId());
			   
			   UserMaster um = new UserMaster();
			   um.setStrUserId(JwtTokenList.get(0).getUserId());
			   um = userMasterService.getUserInformationByUserId(um);
			   
			   participantId = um.getStrParticipantId();
			   
			   idletimeout = configurationService.getIdleTime(participantId);
			   
			   for( JwtToken jToken : JwtTokenList)
			   {
				   
				   timefromdb = dateFormat.parse(dateFormat.format(jToken.getCreatedDateTime()));
				   
				   mins = ((dateFormat.parse(currenttime)).getTime() - timefromdb.getTime()) / (1000 * 60);
				   
				   System.out.println("mins ->"+mins);
				   System.out.println("idletimeout ->"+idletimeout);
				   
				   if(mins >= idletimeout) 
				   {
					 //	jwtTokenDao.delete(jToken);	
				    	jwtTokenService.deleteExpiredToken(jToken);
				    	userLoginService.updateLogoutTimeAndTerminateSession(um.getStrUserId());
				   }
				    
			   }
		   }   
	   }
	   catch(Exception ex)
	   {
		   ex.printStackTrace();
		   System.out.println("Exception inside fixedRateSch()"+ex);
	   }  
   }
   
   
}