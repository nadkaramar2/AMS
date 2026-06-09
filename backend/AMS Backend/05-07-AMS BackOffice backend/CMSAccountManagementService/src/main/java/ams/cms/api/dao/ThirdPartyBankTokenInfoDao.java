package ams.cms.api.dao;

import ams.cms.api.model.ThirdPartyBankTokenInfo;
import ams.cms.dao.generic.GenericDao;

public interface ThirdPartyBankTokenInfoDao extends GenericDao<ThirdPartyBankTokenInfo>
{
	ThirdPartyBankTokenInfo getThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo);
	
	int updateThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo);
}
