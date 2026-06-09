package ams.cms.services;

import java.util.List;

import ams.cms.api.model.AccountMaster;
import ams.cms.model.CloseAccountMaster;
import ams.cms.model.CloseAccountResponse;
import ams.cms.util.ProcessResponse;

public interface CloseAccountMasterService {

	CloseAccountResponse saveCloseAccountData(CloseAccountMaster closeAccountMaster);

	CloseAccountMaster saveCloseAccountMaster(CloseAccountMaster closeAccountMaster);

	CloseAccountResponse makerProcessToAccountClouser(CloseAccountMaster closeAccountMaster) throws Exception;

	ProcessResponse makerProcessToAccountClouserForMobile(CloseAccountMaster closeAccountMaster) throws Exception;

	List<CloseAccountMaster> getListOfAccountClouserMaster(CloseAccountMaster closeAccountMaster);

	CloseAccountMaster getDataOfAccountClouserMaster(CloseAccountMaster closeAccountMaster);

	CloseAccountMaster getCloseAccountMasterDetails(CloseAccountMaster closeAccountMaster);

	CloseAccountMaster getCloseAccountMasterByAccountNumber(CloseAccountMaster closeAccountMaster);

	List<AccountMaster> getLinkAccountList(AccountMaster accountMaster);
}
