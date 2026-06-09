package ams.cms.dao;

import java.util.List;

import ams.cms.api.model.AccountMaster;
import ams.cms.model.CloseAccountMaster;

public interface CloseAccountMasterDao extends GenericDao<CloseAccountMaster> {
	
	
	int updateCloseAccountMaster(CloseAccountMaster  CloseAccountMaster);
	
	int updateCloseAccountMasterForRejection(CloseAccountMaster  CloseAccountMaster);
	
	List<CloseAccountMaster> getListOfAccountClouserMaster(CloseAccountMaster CloseAccountMaster);

	CloseAccountMaster getDataOfAccountClouserMaster(CloseAccountMaster closeAccountMaster);

	CloseAccountMaster getCloseAccountMasterDetails(CloseAccountMaster closeAccountMaster);

	CloseAccountMaster getCloseAccountMasterByAccountNumber(CloseAccountMaster closeAccountMaster);

	List<AccountMaster> getLinkAccountList(AccountMaster accountMaster);
	
	

}
