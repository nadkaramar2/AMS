package ams.cms.api.service;

//import javax.transaction.Transactional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.ThirdPartyBankTokenInfoDao;
import ams.cms.api.model.ThirdPartyBankTokenInfo;
import ams.cms.api.utitlity.Utils;
import ams.cms.logger.AMSLogger;

//@Transactional
@Service
public class ThirdPartyBankTokenInfoServiceImpl implements ThirdPartyBankTokenInfoService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ThirdPartyBankTokenInfoServiceImpl.class);
	
	@Autowired
	private ThirdPartyBankTokenInfoDao thirdPartyBankTokenInfoDao;
	
	@Override
	public ThirdPartyBankTokenInfo saveThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo) 
	{
		try 
		{
			thirdPartyBankTokenInfo.setCreatedDate(Utils.getCurrentDate());
			thirdPartyBankTokenInfoDao.save(thirdPartyBankTokenInfo);
			return thirdPartyBankTokenInfo;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int updateThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo) 
	{
		return thirdPartyBankTokenInfoDao.updateThirdPartyBankTokenInfo(thirdPartyBankTokenInfo);
	}

	@Override
	public ThirdPartyBankTokenInfo getThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo) 
	{
		return thirdPartyBankTokenInfoDao.getThirdPartyBankTokenInfo(thirdPartyBankTokenInfo);
	}	
}
