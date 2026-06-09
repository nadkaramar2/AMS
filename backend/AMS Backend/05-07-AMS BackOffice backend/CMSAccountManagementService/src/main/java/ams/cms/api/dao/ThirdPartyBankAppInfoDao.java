package ams.cms.api.dao;

import ams.cms.api.model.ThirdPartyBankAppInfo;
import ams.cms.dao.generic.GenericDao;

public interface ThirdPartyBankAppInfoDao extends GenericDao<ThirdPartyBankAppInfo> 
{
	ThirdPartyBankAppInfo getThirdPartyBankAppInfoBasedOnParticipant(ThirdPartyBankAppInfo thirdPartyBankAppInfo);
	
	int updateThirdPartyBankAppInfo(ThirdPartyBankAppInfo thirdPartyBankAppInfo);
}
