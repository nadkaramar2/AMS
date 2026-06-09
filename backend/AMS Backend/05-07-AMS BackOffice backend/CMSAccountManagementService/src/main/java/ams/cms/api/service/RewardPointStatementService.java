package ams.cms.api.service;

import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.api.model.RewardPointAccountStatementResponse;

public interface RewardPointStatementService {

	RewardPointAccountStatementResponse getRewardPointStatement(RewardPointAccountStatement rewardPointAccountStatement);

}
