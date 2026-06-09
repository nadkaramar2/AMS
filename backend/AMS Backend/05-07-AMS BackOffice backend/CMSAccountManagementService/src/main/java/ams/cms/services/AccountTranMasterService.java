package ams.cms.services;

import java.util.List;

import ams.cms.api.model.AccountTranMasterResponse;
import ams.cms.api.model.RefundRequest;
import ams.cms.api.model.ReverseTransactionRequest;
import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardResponse;
import ams.cms.model.AccountTranMaster;
import ams.cms.util.ProcessWebResponse;

public interface AccountTranMasterService 
{
	AccountTranMaster addAccountTransactionData(AccountTranMaster accountTranMaster);

	List<AccountTranMasterResponse> getAccountTransactionlist(AccountTranMaster accountTranMaster);

	List<AccountTranMasterResponse> getAcctTransactionlist(AccountTranMaster accountTranMaster);
	
	AccountTranMaster getAccountInfo(AccountTranMaster accountTranMaster) throws Exception;
	
	//created by ankit on 16-04-2023
	List<AccountTranMaster> verifyTransactionForRefund(RefundRequest refundRequest);

	List<AccountTranMaster> verifyTransactionForReversal(ReverseTransactionRequest refundTransactionRequest);
	//created by ankit on 16-04-2023
	
	List<AccountTranMaster> getTxnAccountTypelist(AccountTranMaster accountTranMaster);
	
	AccountTranMaster addEntryInAccountTranMasterData(AccountTranMaster accountTranMaster);
	
	int updateAccountTranMasterColumns(AccountTranMaster accountTranMaster);
	
	List<AccountTranMaster> getTransactionByTxnId(AccountTranMaster accountTranMaster);
	
	int[] batchEntryOfAccountTranMaster(List<AccountTranMaster> accountTranMasters) throws Exception;

	ProcessWebResponse getTransationByTxnIdpaginationData(AccountTranMaster accountTranMaster, long pageno,
			long rwcount);

	ProcessWebResponse getTxnAccountTypePaginationlist(AccountTranMaster accountTranMaster, String pageno, String rwcount);

	ProcessWebResponse getTxnResponsePaginationlist(AccountTranMaster accountTranMaster, String pageno, String rwcount);
	
	DashboardResponse getDeclinedTransactionsByResponseCode(DashboardRequest dashboardRequest);

	ProcessWebResponse getTxnReportSearchList(String keyword, String fromDate, String toDate,String pageno, 
			String rwcount);
	
}
