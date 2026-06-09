package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.BatchTransactionMasterDao;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.services.BatchTransactionMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class BatchTransactionMasterServiceImpl implements BatchTransactionMasterService
{
	@Autowired
	private BatchTransactionMasterDao batchTransactionMasterDao;

	@Override
	public void addBatchTransaction(BatchTransactionMaster transactionBatchIdMaster)
	{
		batchTransactionMasterDao.save(transactionBatchIdMaster);
		
	}

	@Override
	public List<BatchTransactionMaster> getAllBatchTransactionData()
	{
		List<BatchTransactionMaster> transactionBatchIdData = batchTransactionMasterDao.findAll();
		return transactionBatchIdData;
	}

	@Override
	public ProcessWebResponse getViewBatchTransactionPagination(BatchTransactionMaster batchTransactionMaster,
			String pageno, String rwcount) 
	{
	    ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try 
		{
			
		int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse = batchTransactionMasterDao.getViewBatchTransactionPagination(batchTransactionMaster,pageno,offset);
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
	public ProcessWebResponse getTransactionBatchSummaryStatementSearch(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = batchTransactionMasterDao.getTransactionBatchSummaryStatementSearch(keyword,fromDate,toDate,pageno,offset);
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
	
	