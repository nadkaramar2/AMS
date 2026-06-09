package ams.cms.services.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ProcessorBatchSummaryDao;
import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.services.ProcessorBatchSummaryService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class ProcessorBatchSummaryServiceImpl implements ProcessorBatchSummaryService
{

	@Autowired 
	private ProcessorBatchSummaryDao processorBatchSummaryDao;
	
	@Override
	public void addBatchProcessorSummary(ProcessorBatchSummaryMaster processorBatchSummaryMaster)
	{
		processorBatchSummaryDao.save(processorBatchSummaryMaster);
	}

	@Override
	public List<ProcessorBatchSummaryMaster> getAllBatchProcessorSummaryData()
	{
		List<ProcessorBatchSummaryMaster> findAllBatchSummaryData = processorBatchSummaryDao.findAllBatchSummaryData();
		return findAllBatchSummaryData;
	}

	@Override
	public ProcessWebResponse getViewProcessorBatchSummaryPagination(ProcessorBatchSummaryMaster processorBatchSummaryMaster,String pageno, String rwcount)
	{
		 ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try 
			{
				
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = processorBatchSummaryDao.getViewProcessorBatchSummaryPagination(processorBatchSummaryMaster,pageno,offset);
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
	public ProcessWebResponse getBatchProcessorSummaryStatement(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = processorBatchSummaryDao.getBatchProcessorSummaryStatement(keyword,fromDate,toDate,pageno,offset);
			if(processWebResponse.getCode().equalsIgnoreCase("S0000")) {
			
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
	    	}
        }
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
		
	}
}
