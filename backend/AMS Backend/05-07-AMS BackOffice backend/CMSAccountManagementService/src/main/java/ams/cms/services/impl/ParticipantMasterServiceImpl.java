package ams.cms.services.impl;


import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ParticipantMasterDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.ParticipantAppInfoMaster;
import ams.cms.model.ParticipantMaster;
import ams.cms.services.ParticipantAppInfoMasterService;
import ams.cms.services.ParticipantIdTableService;
import ams.cms.services.ParticipantMasterService;
import ams.cms.utility.Utils;

@Service
public class ParticipantMasterServiceImpl implements ParticipantMasterService 
{
private AMSLogger amsLogger = AMSLogger.getInstance(ParticipantMasterServiceImpl.class);
	
	private static final String PARTICIPANT_SEPARATOR = "|$|";
	@Autowired
	ParticipantMasterDao participantDao;
	
	@Autowired
	ParticipantIdTableService participantIdTableService;
	
	@Autowired
	private ParticipantAppInfoMasterService participantAppInfoMasterService;

	@Override
	public ParticipantMaster addParticipant(ParticipantMaster participantMaster) throws Exception 
	{
		boolean isExist = isParticipantAppInfoExist(participantMaster);			
		if (!isExist) 
		{
			String participantId = "";
			if(participantMaster != null && participantMaster.getStrParticipantName() != null )
			{
				String firstthree = participantMaster.getStrParticipantName().substring(0, 3).toUpperCase();
				participantId = participantIdTableService.getparticipantid(firstthree);
			}
			participantMaster.setStrCreatedDate(Utils.getCurrentDate());
			participantMaster.setStrParticipantID(participantId);
			addParticipantAppInfo(participantMaster); 
			participantDao.save(participantMaster);
		}
		else
		{
			updateParticipantAppInfo(participantMaster);
		}
		return participantMaster;
	}

	@Override
	public List<ParticipantMaster> getAllParticipantList(ParticipantMaster participantMaster) {
		List<ParticipantMaster> participantMasterList = participantDao.getAllParticipantList(participantMaster);
		return participantMasterList;
	}

	@Override
	public int isAlreasyExists(ParticipantMaster participantMaster) {
		return participantDao.isAlreasyExists(participantMaster);
	}
	
	private boolean isParticipantAppInfoExist(ParticipantMaster participantMaster) 
	{
		boolean isExist = false;
		try 
		{
			String participantId = participantMaster.getStrParticipantID();
			ParticipantAppInfoMaster participantAppInfoMaster = new ParticipantAppInfoMaster();
			participantAppInfoMaster.setStrParticipantId(participantId);
			
			ParticipantAppInfoMaster participantAppInfoMasterInstance = participantAppInfoMasterService.getParticipantAppInfoObject(participantAppInfoMaster);
			
			if (participantAppInfoMasterInstance != null && participantAppInfoMasterInstance.getStrID() != null) 
			{
				participantMaster.setStrApikey(participantAppInfoMasterInstance.getStrApiKey());
				isExist = true;
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return isExist;
	}
	private int updateParticipantAppInfo(ParticipantMaster participantMaster) 
	{
		try 
		{
			ParticipantAppInfoMaster participantAppInfoMaster = new ParticipantAppInfoMaster();
			participantAppInfoMaster.setStrParticipantId(participantMaster.getStrParticipantID());
			participantAppInfoMaster.setStrParticipantName(participantMaster.getStrParticipantName());
			
			return participantAppInfoMasterService.updateParticipantAppInfo(participantAppInfoMaster);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	private void addParticipantAppInfo(ParticipantMaster participantMaster) 
	{
		try 
		{
			ParticipantAppInfoMaster participantAppInfoMaster = new ParticipantAppInfoMaster();
			participantAppInfoMaster.setStrParticipantId(participantMaster.getStrParticipantID());
			participantAppInfoMaster.setStrParticipantName(participantMaster.getStrParticipantName());
			
			participantAppInfoMaster = participantAppInfoMasterService.addParticipantAppInfo(participantAppInfoMaster);
			
			if (participantAppInfoMaster!=null && participantAppInfoMaster.getStrApiKey()!=null) 
			{
				participantMaster.setStrApikey(participantAppInfoMaster.getStrApiKey());
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
	}
	
}
