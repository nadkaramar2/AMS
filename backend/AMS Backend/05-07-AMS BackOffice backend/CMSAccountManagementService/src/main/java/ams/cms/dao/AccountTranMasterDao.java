package ams.cms.dao;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.model.AccountTranMaster;
import ams.cms.util.ProcessWebResponse;

public interface AccountTranMasterDao extends GenericDao<AccountTranMaster>
{
	List<AccountTranMaster> getAccountTransactionlist(AccountTranMaster accountTranMaster);

	List<AccountTranMaster> getAcctTransactionlist(AccountTranMaster accountTranMaster);
	
	AccountTranMaster getAccountInfo(AccountTranMaster accountTranMaster);
	
	//created by ankit on 16-04-2023
	List<AccountTranMaster> getTransactionIfExist(AccountTranMaster accountTranMaster);
	//created by ankit on 16-04-2023
	
	List<AccountTranMaster> getTxnAccountTypelist(AccountTranMaster accountTranMaster);
	
	int updateAccountTranMasterColumns(AccountTranMaster accountTranMaster);
	
	List<AccountTranMaster> getTransactionByTxnId(AccountTranMaster accountTranMaster);
	
	int[] batchEntryOfAccountTranMaster(List<AccountTranMaster> accountTranMasters);
	
	int updateAccountTranMasterForSendMoney(AccountTranMaster accountTranMaster);

	ProcessWebResponse getTransationByTxnIdpaginationData(AccountTranMaster accountTranMaster, long pageno,
			long rwcount);

	ProcessWebResponse getTxnAccountTypePaginationlist(AccountTranMaster accountTranMaster, String pageno, int rwcount);

	ProcessWebResponse getTxnResponsePaginationlist(AccountTranMaster accountTranMaster, String pageno, int offset);
	
	List<Map<String, Object>> getDeclinedTransactionsByResponseCode(DashboardRequest dashboardRequest);
	
	
	DashboardInternalDTO getSuccessAndDeclinedTransactionCountByDate(DashboardRequest dashboardRequest);
	
	
	List<Map<String, Object>> getDeclinedTransactionsByResponseCodeV2(DashboardRequest dashboardRequest);
	
	
	List<Map<String, Object>> getTransferInAndTransferOutByDate(DashboardRequest dashboardRequest);

	//created by ankit new
	DashboardInternalDTO getUniqueSuccessAndDeclinedTransactionCountByDateV3(DashboardRequest dashboardRequest);

	DashboardInternalDTO getSuccessAndDeclinedTransactionEntriesByDateV3(DashboardRequest dashboardRequest);

	ProcessWebResponse getTxnReportSearchList(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
