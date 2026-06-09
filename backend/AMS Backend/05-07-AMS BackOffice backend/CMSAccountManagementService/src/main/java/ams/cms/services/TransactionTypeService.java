package ams.cms.services;


import java.util.List;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardResponse;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessWebResponse;

public interface TransactionTypeService 
{
	TransactionTypeModel getTransactionTypeMaster(TransactionTypeModel transactionTypeModel) throws Exception;

	int addTransactionTypelist(TransactionTypeModel transactionTypeModel);
	
	public String getTranTypeByProcessinCode(String proceessingCode);
	
	List<TransactionTypeModel> getTransactionTypeData(TransactionTypeModel transactionTypeModel);

	boolean isTransactionTypeAlreadyExist(TransactionTypeModel transactionTypeModel);

	boolean isGLAccountTypeExist(TransactionTypeModel transactionTypeModel);
	
	TransactionTypeModel getGlAccountNoByTxnKeyword(TransactionTypeModel transactionTypeModel);
	
	ProcessWebResponse getTxnTypeCreationDataPagination(TransactionTypeModel transactionTypeModel, String pageno,String rwcount);

	TransactionTypeModel addTransactionTypeData(TransactionTypeModel transactionTypeModel);

	boolean isProcessCodeAlreadyExist(TransactionTypeModel transactionTypeModel);
		
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - Start.
	int updateTranMasterFields (TransactionTypeModel transactionTypeModel);
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - End.
	
	// Added by pramod for getData.
	TransactionTypeModel getTransactionTypeMasterDetailData(TransactionTypeModel transactionTypeModel) throws Exception;
	
	//added by ankit for dashboard-
	ProcessWebResponse getTransactingTransactionTypes(DashboardRequest DashboardRequest);
			
	ProcessWebResponse getNonTransactingTransactionTypes(DashboardRequest DashboardRequest);
			
	DashboardResponse getTransactionType(DashboardRequest dashboardRequest);
	//added by ankit for dashboard-
	
	//added new for dashboard by ankit 
	DashboardResponse getControlAndPoolAccountBalance(DashboardRequest dashboardRequest);
	//added new for dashboard by ankit 

	ProcessWebResponse getTransactionTypeSearch(String keyword, String pageno, String rwcount);
}
