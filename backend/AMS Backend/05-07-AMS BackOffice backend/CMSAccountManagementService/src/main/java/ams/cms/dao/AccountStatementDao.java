package ams.cms.dao;

import java.util.List;
import java.util.Map;

import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.api.model.RewardPointAccountMaster;
import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.model.AccountStatement;
import ams.cms.util.ProcessWebResponse;

public interface AccountStatementDao extends GenericDao<AccountStatement>
{
	List<AccountStatement> getAccountStatementBasedonParameter(AccountStatement accountStatement);
	List<AccountStatement> getAccountStatementlist(AccountStatement accountStatement);	
	List<AccountStatement> updateAccountStatementlist(AccountStatement accountStatement);	
	List<AccountStatement> getAccountStatements(AccountStatement accountStatement);	
	List<AccountStatement> getAccountStatementByDate(AccountStatement accountStatement);	
	//Add for Account Transaction list data filter by sagar k [Start]
	List<AccountStatement> getAccountTranscation(AccountStatement accountStatement);	
	List<AccountStatement> getLastFiveAccountTxn(AccountStatement accountStatement);
	//Add for Account Transaction list data filter by sagar K [End]
	
	int[] batchEntryOfAccountStatementMaster(List<AccountStatement> accountStatements);
	
	// added by sunil Yadav
	List<AccountStatement> getAccountStatementListByDates(AccountStatement accountStatement);
	
	
	String getAccountStatementListAmt(AccountStatement accountStatement);
	ProcessWebResponse getAccountStatementPaginationData(AccountStatement accountStatement, String pageno,int rwcount);
	
	
	Map<String, Object> getTotalTxnCountAndAmount(AccountStatement accountStatement);
	
	DashboardInternalDTO getCreditDebitAmountAndCountByDate(DashboardRequest dashboardRequest);
	
	//created new by ankit
	DashboardInternalDTO getCreditDebitAmountAndCountByDateV3(DashboardRequest dashboardRequest);
	
	ProcessWebResponse serchByRewardAccountStatement(String keyword, String pageNo, int offset);
	
	ProcessWebResponse getAccountStatementSearchList(String keyword, String fromDate, String toDate, String pageno,
			int offset);
	
	ProcessWebResponse serchByCashBackAccountStatement(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
