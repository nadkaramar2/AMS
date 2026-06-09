package ams.cms.dao;

import java.util.List;
import java.util.Map;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardTransactionTypeResponse;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessWebResponse;

public interface TransactionTypeDao extends GenericDao<TransactionTypeModel>
{	
	TransactionTypeModel getTransactionTypeMaster(TransactionTypeModel transactionTypeModel);
	
	String getTranTypeByProcessinCode(String proceessingCode);
	
	List<TransactionTypeModel> getTransactionTypeData(TransactionTypeModel transactionTypeModel);

	boolean isTransactionTypeAlreadyExist(TransactionTypeModel transactionTypeModel);

	boolean isGLAccountTypeExist(TransactionTypeModel transactionTypeModel);
	
	TransactionTypeModel getGlAccountNoByTxnKeyword(TransactionTypeModel transactionTypeModel);
	
	ProcessWebResponse getTxnTypeCreationDataPagination(TransactionTypeModel transactionTypeModel, String pageno,	int rwcount);

	boolean isProcessCodeAlreadyExist(TransactionTypeModel transactionTypeModel);
	
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - Start.
	int updateTranMasterFields (TransactionTypeModel transactionTypeModel);
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - End.
	
	// Added by Pramod to getData.
	TransactionTypeModel getTransactionTypeMasterDetailData(TransactionTypeModel transactionTypeModel);
	
	//added by ankit for -dashboard-
	List<Map<String, Object>> getTransactingTransactionType(DashboardRequest dashboardRequest);

	List<Map<String, Object>> getNonTransactingTransactionTypes(DashboardRequest dashboardRequest);

	Integer getTotalCountOfTransactionTypeKeyword();
			
	Map<String, Object> getTransactionTypeForDashboard(DashboardRequest dashboardRequest);
	
	List<Map<String, Object>> getControlAndPoolAccountBalance(DashboardRequest dashboardRequest);
	
	Map<String, Object> getSelectedTransactionTypes(DashboardRequest dashboardRequest);
	
	DashboardTransactionTypeResponse getSelectedTransactionTypeByTxnKeyword(DashboardRequest dashboardRequest);
	
	List<DashboardTransactionTypeResponse> getTransactingTransactionTypesV2(DashboardRequest dashboardRequest);
	
	List<DashboardTransactionTypeResponse> getNonTransactingTransactionTypesV2(DashboardRequest dashboardRequest);
	
	List<DashboardTransactionTypeResponse> getTransactingTransactionTypesV3(DashboardRequest dashboardRequest);

	DashboardTransactionTypeResponse getSelectedTransactionTypeByTxnKeywordV3(DashboardRequest dashboardRequest);

	//added new by ankit
	List<DashboardTransactionTypeResponse> getTransactingTransactionTypesV4(DashboardRequest dashboardRequest);

	List<DashboardTransactionTypeResponse> getGLTransactingTransactionTypeByTxnKeywordV4(
			DashboardRequest dashboardRequest);

	List<DashboardTransactionTypeResponse> getSelectedTransactionTypeByTxnKeywordV4(DashboardRequest dashboardRequest);

	List<DashboardTransactionTypeResponse> getGLSelectedTransactionTypeByTxnKeywordV4(
			DashboardRequest dashboardRequest);

	ProcessWebResponse getTransactionTypeSearch(String keyword, String pageno, int offset);
	
}
