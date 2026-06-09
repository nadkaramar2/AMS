package ams.cms.api.service;

import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;


public interface RewardPointTypeMasterService 
{

	ProcessResponse createPointsTypeCreation(RewardPointTypeMaster rewardPointTypeMaster);

	ProcessResponse viewRewardPointTypeCreation();

	ProcessResponse updateTypeCreation(RewardPointTypeMaster rewardPointTypeMaster);

	ProcessWebResponse getRewardPointSearchList(String keyword, String pageno, String rwcount);
}
