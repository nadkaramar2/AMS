package ams.cms.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.ThirdPartyBankAppInfoDao;
import ams.cms.api.model.ThirdPartyBankAppInfo;
import ams.cms.logger.AMSLogger;


@Service
public class ThirdPartyBankAppInfoServiceImpl implements ThirdPartyBankAppInfoService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ThirdPartyBankAppInfoServiceImpl.class);

	@Autowired
	private ThirdPartyBankAppInfoDao thirdPartyBankAppInfoDao;
	
	@Override
	public ThirdPartyBankAppInfo getThirdPartyBankAppInfoBasedOnParticipant(ThirdPartyBankAppInfo thirdPartyBankAppInfo) 
	{
		return thirdPartyBankAppInfoDao.getThirdPartyBankAppInfoBasedOnParticipant(thirdPartyBankAppInfo);
	}

	@Override
	public int updateThirdPartyBankAppInfo(ThirdPartyBankAppInfo thirdPartyBankAppInfo) 
	{
		return thirdPartyBankAppInfoDao.updateThirdPartyBankAppInfo(thirdPartyBankAppInfo);
	}
	
	
	
}
