package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.RewardPointAccountStatement;

public interface RewardPointStatementDao {
	
	List<RewardPointAccountStatement> getRewardPointsAccountStatementList(RewardPointAccountStatement rewardPointAccountStatement, int offset);


}
