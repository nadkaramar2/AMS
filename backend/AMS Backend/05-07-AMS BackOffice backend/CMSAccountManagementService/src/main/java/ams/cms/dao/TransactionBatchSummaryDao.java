package ams.cms.dao;

import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.util.ProcessWebResponse;

public interface TransactionBatchSummaryDao extends GenericDao<TransactionBatchSummaryMaster>
{

	ProcessWebResponse getViewBatchTxnBatchSummaryPagination(TransactionBatchSummaryMaster transactionBatchSummaryMaster, String pageno, int offset);

	ProcessWebResponse getbatchTxnMasterSearchList(String keyword, String pageno, int offset);

}
