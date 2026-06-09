package ams.cms.services;



import java.util.List;

import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.util.ProcessWebResponse;

public interface TransactionBatchSummaryService
{

	void addTransactionBatchSummary(TransactionBatchSummaryMaster transactionBatchSummaryMaster);
	
	public List<TransactionBatchSummaryMaster> getAllTransactionBatchSummaryData();

	ProcessWebResponse getViewBatchTxnBatchSummaryPagination(TransactionBatchSummaryMaster transactionBatchSummaryMaster, String pageno, String rwcount);

	ProcessWebResponse getbatchTxnMasterSearchList(String keyword, String pageno, String rwcount);

}
