package ams.cms.dao;


import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.util.ProcessWebResponse;

public interface TransactionBatchIdMasterDao extends GenericDao<TransactionBatchIdMaster>
{

	ProcessWebResponse getViewTransactionBatchIdPagination(TransactionBatchIdMaster transactionBatchIdMaster,String pageno, int offset);

	ProcessWebResponse getTransactionBatchMasterStatementSearch(String keyword, String fromDate, String toDate,
			String pageno, int offset);

}
