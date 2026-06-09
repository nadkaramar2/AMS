package ams.cms.dao;

import java.util.List;

import org.springframework.http.ResponseEntity;

import ams.cms.api.model.AccountStatementHeader;
import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.util.ProcessWebResponse;

public interface GLAccountStatementDao extends GenericDao<GLAccountStatement> 
{
	List<GLAccountStatement> getGLAccountStatement(GLAccountStatement glAccountStatement);
	
	List<AccountStatementHeader> getAccountStatementAndGlDetails(String  strAccountNumber);

	List<GLAccountTypeMaster> getGlDetailsHeader(String strAccountNumber);
	
	int[] batchEntryOfGLAccountStatement(List<GLAccountStatement> glAccountStatements); 
	
	//added by sunil y
	String getGlAccountStatementListAmt(GLAccountStatement glAccountStatementObj);
	
	List<GLAccountStatement> getGlDetailsBasedOnDateAndAccountType(GLAccountStatement glAccountStatement);

	ProcessWebResponse getGLAccountStatementPaginationlist(GLAccountStatement glAccountStatement, String pageno,
			int rwcount);
	

	DashboardInternalDTO getCreditDebitGLAmountAndCountByDate(DashboardRequest dashboardRequest);

	DashboardInternalDTO getLinkedGLCreditDebitGLAmountAndCountByDate(DashboardRequest dashboardRequest);

	//created new by ankit
	DashboardInternalDTO getCreditDebitGLAmountAndCountByDateV3(DashboardRequest dashboardRequest);

	ProcessWebResponse getGlAccountStatementSearchList(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
