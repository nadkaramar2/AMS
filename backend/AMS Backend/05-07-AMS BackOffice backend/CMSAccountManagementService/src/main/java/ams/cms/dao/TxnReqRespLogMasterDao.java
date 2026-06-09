package ams.cms.dao;

import java.util.List;

import ams.cms.config.TransactionPostingConfig;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.util.ProcessWebResponse;

public interface TxnReqRespLogMasterDao extends GenericDao<TxnReqRespLogMaster> {
	
	 void addTransactionRequestLogData(TransactionPostingConfig transactionPostingConfig);
	
	 void updateTransactionRequestLogData(TxnReqRespLogMaster txnReqRespLogMaster);
	
	
	TxnReqRespLogMaster getReqRespLogMasterByTxnId(TransactionPostingConfig transactionPostingConfig);

	List<TxnReqRespLogMaster> getTxnReqResLogs(TxnReqRespLogMaster txnReqRespLogMaster);

	ProcessWebResponse getTxnReqResLogsPagination(TxnReqRespLogMaster txnReqRespLogMaster, String pageNo, int offset);
	
	ProcessWebResponse getTxnReqResLogsSearch(String keyword, String fromDate, String toDate, String pageno,
			int offset);
	


}
