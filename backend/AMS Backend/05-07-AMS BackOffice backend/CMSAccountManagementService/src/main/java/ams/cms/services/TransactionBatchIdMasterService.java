package ams.cms.services;

import java.util.List;

import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.util.ProcessWebResponse;

public interface TransactionBatchIdMasterService
{

	void addTransactionBatchIdData(TransactionBatchIdMaster transactionBatchIdMaster);
	
	public List<TransactionBatchIdMaster> getAllTransactionBatchIdData();

	ProcessWebResponse getViewTransactionBatchIdPagination(TransactionBatchIdMaster transactionBatchIdMaster,
			String pageno, String rwcount);

	ProcessWebResponse getTransactionBatchMasterStatementSearch(String keyword, String fromDate, String toDate,
			String pageno, String rwcount);
	
}
