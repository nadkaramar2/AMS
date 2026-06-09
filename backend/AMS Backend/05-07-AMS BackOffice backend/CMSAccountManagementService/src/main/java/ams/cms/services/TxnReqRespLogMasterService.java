package ams.cms.services;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;

import ams.cms.config.TransactionPostingConfig;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.util.ProcessWebResponse;

public interface TxnReqRespLogMasterService {
	
	 void addTransactionRequestLogData(TransactionPostingConfig transactionPostingConfig) throws JsonProcessingException;

	List<TxnReqRespLogMaster> getTxnReqResLogs(TxnReqRespLogMaster txnReqRespLogMaster);
	
	ProcessWebResponse getTxnReqResLogspagination(TxnReqRespLogMaster txnReqRespLogMaster,String pageNo,String rwCount);
	
	ProcessWebResponse getTxnReqResLogsSearch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}
