package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.TransactionBatchIdMasterDao;
import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.services.TransactionBatchIdMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class TransactionBatchIdMasterServiceImpl implements TransactionBatchIdMasterService
{

	@Autowired
	private TransactionBatchIdMasterDao transactionBatchIdMasterDao;
	
	@Override
	public void addTransactionBatchIdData(TransactionBatchIdMaster transactionBatchIdMaster)
	{
		transactionBatchIdMasterDao.save(transactionBatchIdMaster);
		
	}

	@Override
	public List<TransactionBatchIdMaster> getAllTransactionBatchIdData()
	{
		List<TransactionBatchIdMaster> transactionBatchIdData = transactionBatchIdMasterDao.findAll();
		return transactionBatchIdData;
	}

	@Override
	public ProcessWebResponse getViewTransactionBatchIdPagination(TransactionBatchIdMaster transactionBatchIdMaster,String pageno, String rwcount) 
		{
		    ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try 
			{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = transactionBatchIdMasterDao.getViewTransactionBatchIdPagination(transactionBatchIdMaster,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
	     }
		 catch (Exception e) {
			e.printStackTrace();
	     }
		return processWebResponse;
	    }

	@Override
	public ProcessWebResponse getTransactionBatchMasterStatementSearch(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = transactionBatchIdMasterDao.getTransactionBatchMasterStatementSearch(keyword,fromDate,toDate,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}
}
