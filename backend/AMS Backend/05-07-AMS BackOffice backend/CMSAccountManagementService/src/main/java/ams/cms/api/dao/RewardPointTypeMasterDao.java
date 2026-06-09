package ams.cms.api.dao;

import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface RewardPointTypeMasterDao extends GenericDao<RewardPointTypeMaster> 
{

	RewardPointTypeMaster getRewardPointTypeMasterByPointType(RewardPointTypeMaster rewardPointTypeMaster);

	int updateCashbackType(RewardPointTypeMaster rewardPointTypeMaster);

	ProcessWebResponse getRewardPointSearchList(String keyword, String pageno, int offset);
	
}
