package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.DenominationMaster;
import ams.cms.dao.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface DenominationMasterDao extends GenericDao<DenominationMaster>
{
	List<DenominationMaster> getTxnDenominationDetails(DenominationMaster denominationMaster);

	List<DenominationMaster> getTxnDenominationDetailsbyAgent(DenominationMaster denominationMaster);

	ProcessWebResponse getTxnDenominationPaginationData(DenominationMaster denominationMaster, String pageno,
			int rwcount);
	
	ProcessWebResponse getCashDeptSearchList(String keyword, String fromDate, String toDate, String pageno, int offset);
}
