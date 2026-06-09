package ams.cms.services;

import java.util.List;

import ams.cms.model.BatchTransactionMaster;
import ams.cms.util.ProcessWebResponse;


public interface BatchTransactionMasterService
{

	void addBatchTransaction(BatchTransactionMaster transactionBatchIdMaster);

	List<BatchTransactionMaster> getAllBatchTransactionData();

	ProcessWebResponse getViewBatchTransactionPagination(BatchTransactionMaster batchTransactionMaster, String pageno,
			String rwcount);

	ProcessWebResponse getTransactionBatchSummaryStatementSearch(String keyword, String fromDate, String toDate,String pageno, String rwcount);
	
}
