package ams.cms.api.dao;

import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface CashbackTypeMasterDao extends GenericDao<CashbackTypeMaster>
{

		CashbackTypeMaster getCashbackType(CashbackTypeMaster cashbackTypeMaster);

		int updateCashbackType(CashbackTypeMaster cashbackTypeMaster);

		ProcessWebResponse getCashBackTypeSearchList(String keyword, String fromDate, String toDate, String pageno,
				int offset);

}
