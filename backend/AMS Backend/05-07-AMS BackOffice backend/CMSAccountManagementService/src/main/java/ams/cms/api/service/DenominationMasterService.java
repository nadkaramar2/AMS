package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.DenominationMaster;
import ams.cms.util.ProcessWebResponse;

public interface DenominationMasterService 
{
	DenominationMaster saveDenominationMasterData(DenominationMaster denominationMaster) throws Exception;

	List<DenominationMaster> getTxnDenominationDetails(DenominationMaster denominationMaster);

	List<DenominationMaster> getTxnDenominationDetailsbyAgent(DenominationMaster denominationMaster);

	ProcessWebResponse getTxnDenominationPaginationData(DenominationMaster denominationMaster, String pageno,
			String rwcount);

	ProcessWebResponse getCashDeptSearchList(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}
