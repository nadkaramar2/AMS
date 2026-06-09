package ams.cms.services.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.TransactionBatchSummaryDao;
import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.services.TransactionBatchSummaryService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class TransactionBatchSummaryServiceImpl implements TransactionBatchSummaryService
{

	@Autowired 
	private TransactionBatchSummaryDao transactionBatchSummaryDao;

	@Override
	public void addTransactionBatchSummary(TransactionBatchSummaryMaster transactionBatchSummaryMaster)
	{
		transactionBatchSummaryDao.save(transactionBatchSummaryMaster);
		
	}

	@Override
	public List<TransactionBatchSummaryMaster> getAllTransactionBatchSummaryData()
	{
		List<TransactionBatchSummaryMaster> transactionBatchSummryData = transactionBatchSummaryDao.findAll();
		return transactionBatchSummryData;
	}

	@Override
	public ProcessWebResponse getViewBatchTxnBatchSummaryPagination(TransactionBatchSummaryMaster transactionBatchSummaryMaster, String pageno, String rwcount) 
	{
	    ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try 
			{
				
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = transactionBatchSummaryDao.getViewBatchTxnBatchSummaryPagination(transactionBatchSummaryMaster,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
	     }
		 catch (Exception e) 
		{
			e.printStackTrace();
	     }
		return processWebResponse;
	    }
	
	 @Override
		public ProcessWebResponse getbatchTxnMasterSearchList(String keyword,String pageno,String rwcount) 
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try
			{
				int offset = Utils.getOffsetValue(pageno,rwcount);
				processWebResponse = transactionBatchSummaryDao.getbatchTxnMasterSearchList(keyword,pageno,offset);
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
