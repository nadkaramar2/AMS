package ams.cms.services;

import java.util.List;


import ams.cms.api.model.AccountStatementResponse;
import ams.cms.api.model.AccountStatementSortResponse;
import ams.cms.api.model.AccountTranscationResponse;
import ams.cms.model.AccountStatement;
import ams.cms.util.ProcessWebResponse;

public interface AccountStatementService 
{
	AccountStatement addAccountTransactionData(AccountStatement accountStatement) throws Exception;
	
	List<AccountStatement> getAccountStatementBasedonParameter(AccountStatement accountStatement) throws Exception;

	List<AccountStatementResponse> getAccountStatementlist(AccountStatement accountStatement) throws Exception;

	List<AccountStatementSortResponse>  updateAccountStatementlist(AccountStatement accountStatement) throws Exception;	
	
	List<AccountStatement> getAccountStatements(AccountStatement accountStatement) throws Exception;
	
	List<AccountStatement> getAccountStatementByDate(AccountStatement accountStatement) throws Exception;
	
	AccountStatement saveSenderAccountstAccountStatement(AccountStatement accountStatement) throws Exception;
	
	AccountStatement saveRecipientAccountStatement(AccountStatement accountStatement) throws Exception;
	
	//Add for Account Transaction list data filter by sagark-- Start
	List<AccountTranscationResponse> getAccountTranscation(AccountStatement accountStatement);

	List<AccountTranscationResponse> getLastFiveAccountTxn(AccountStatement accountStatement);
	//Add for Account Transaction list data filter by sagark-- End
	
	AccountStatement addAccountStatement(AccountStatement accountStatement) throws Exception;
	
	AccountStatement addAccountStatementData(AccountStatement accountStatement);
	
	int[] batchEntryOfAccountStatementMaster(List<AccountStatement> accountStatements) throws Exception;

	ProcessWebResponse getAccountStatementPaginationData(AccountStatement accountStatement, String pageno, String rwcount);
	
	//added by ankit -for dashboard-
	public ProcessWebResponse getTotalTxnCountAndAmount(AccountStatement accountStatement);
	//added by ankit -for dashboard-

	ProcessWebResponse serchByRewardAccountStatement(String keyword, String pageno, String rwcount);

	ProcessWebResponse getAccountStatementSearchList(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);

	ProcessWebResponse serchByCashBackAccountStatement(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}
