package ams.cms.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.config.TransactionPostingConfig;
import ams.cms.dao.TxnReqRespLogMasterDao;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.services.TxnReqRespLogMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class TxnReqRespLogMasterServiceImpl implements TxnReqRespLogMasterService
{
	@Autowired
	private TxnReqRespLogMasterDao txnReqRespLogMasterDao;

	@Override
	public void addTransactionRequestLogData(TransactionPostingConfig transactionPostingConfig) throws JsonProcessingException 
	{
		if(transactionPostingConfig != null) 
		{
		String jsonRequest = new ObjectMapper().writeValueAsString(transactionPostingConfig);
		TxnReqRespLogMaster txnReqRespLogMaster = new TxnReqRespLogMaster();
		txnReqRespLogMaster.setReqTxnDate(new Date());
		txnReqRespLogMaster.setTxnRequest(jsonRequest);
		txnReqRespLogMaster.setTxnId(transactionPostingConfig.getTxnId());
		txnReqRespLogMaster.setMontraTxnId(transactionPostingConfig.getStrSrcTxnId());
		txnReqRespLogMasterDao.save(txnReqRespLogMaster);
		
		}
		
	}

	@Override
	public List<TxnReqRespLogMaster> getTxnReqResLogs(TxnReqRespLogMaster txnReqRespLogMaster) 
	{
		return txnReqRespLogMasterDao.getTxnReqResLogs(txnReqRespLogMaster);
	}

	@Override
	public ProcessWebResponse getTxnReqResLogspagination(TxnReqRespLogMaster txnReqRespLogMaster,String pageNo,String rwCount) 
	{
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try 
		{
			int offset = Utils.getOffsetValue(pageNo,rwCount);
		processWebResponse = txnReqRespLogMasterDao.getTxnReqResLogsPagination(txnReqRespLogMaster,pageNo,offset);
		double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageNo);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			pageCount = Double.parseDouble(pageCnt)+1;
		}
        processWebResponse.setPageCount(pageCount);
		return processWebResponse;
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}

	@Override
	public ProcessWebResponse getTxnReqResLogsSearch(String keyword, String fromDate, String toDate, String pageno,String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = txnReqRespLogMasterDao.getTxnReqResLogsSearch(keyword,fromDate,toDate,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return processWebResponse;
	}
}
