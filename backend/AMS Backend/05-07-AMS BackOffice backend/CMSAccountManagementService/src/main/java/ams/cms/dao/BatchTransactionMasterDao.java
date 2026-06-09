package ams.cms.dao;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.util.ProcessWebResponse;

public interface BatchTransactionMasterDao extends GenericDao<BatchTransactionMaster>
{
	ProcessWebResponse getViewBatchTransactionPagination(BatchTransactionMaster batchTransactionMaster, String pageno,int offset);
	
	ProcessWebResponse getTransactionBatchSummaryStatementSearch(String keyword, String fromDate, String toDate,String pageno, int offset);

}
