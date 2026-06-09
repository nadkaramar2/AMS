package ams.cms.api.service;

import ams.cms.api.model.ThirdPartyBankAppInfo;

public interface ThirdPartyBankAppInfoService 
{
	ThirdPartyBankAppInfo getThirdPartyBankAppInfoBasedOnParticipant(ThirdPartyBankAppInfo thirdPartyBankAppInfo);
	
	int updateThirdPartyBankAppInfo(ThirdPartyBankAppInfo thirdPartyBankAppInfo);
}
