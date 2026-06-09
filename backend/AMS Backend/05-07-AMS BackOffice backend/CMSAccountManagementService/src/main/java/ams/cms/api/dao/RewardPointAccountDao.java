package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.RewardPointAccountMaster;
import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.dao.generic.GenericDao;

public interface RewardPointAccountDao extends GenericDao<RewardPointAccountMaster>
{
	
	RewardPointAccountMaster getRewardPointAccountByAccountNumber(RewardPointAccountMaster rewardPointAccountMaster);

}