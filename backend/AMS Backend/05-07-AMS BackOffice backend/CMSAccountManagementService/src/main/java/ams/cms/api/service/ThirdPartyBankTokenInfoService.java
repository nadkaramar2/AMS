package ams.cms.api.service;

import ams.cms.api.model.ThirdPartyBankTokenInfo;

public interface ThirdPartyBankTokenInfoService 
{
	ThirdPartyBankTokenInfo saveThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo);
	
	ThirdPartyBankTokenInfo getThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo);
	
	int updateThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo);
}
