package ams.cms.services;

import java.util.List;

import ams.cms.api.model.CumulativelimitResponse;
import ams.cms.model.AccountTypeTierBasedLimit;
import ams.cms.model.ApproveUpgradeTier;
import ams.cms.util.ProcessWebResponse;

public interface ApproveUpgradeTierService 
{
	List<ApproveUpgradeTier> getUpgradeTierType(ApproveUpgradeTier approveUpgradeTier);
	
	List<CumulativelimitResponse> getAccountTypeTierBasedLimit(AccountTypeTierBasedLimit accountTypeTierBasedLimit);

	ProcessWebResponse getUpgradeTierTypePaginationData(ApproveUpgradeTier approveUpgradeTier, long pageno,
			long rwcount);
}
