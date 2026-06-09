package ams.cms.dao;


import java.util.List;

import ams.cms.model.DormantAccountMaster;
import ams.cms.services.impl.DormantAccountResponse;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

public interface DormantMasterDao extends GenericDao<DormantAccountMaster> {

	DormantAccountMaster getAccountInformantion(DormantAccountMaster dormantAccountMaster);

	int updateDormantAccountMasterByAccountNo(DormantAccountMaster dormantAccountMasterObj);

	DormantAccountMaster getDormantAccountInformantion(DormantAccountMaster dormantAccountMasterObj);

	List<DormantAccountMaster> getDormantStatusByAccountNumber(DormantAccountMaster dormantAccountMaster);

	ProcessWebResponse getListOfDormanyAccount(String pageno, int offset);

}
