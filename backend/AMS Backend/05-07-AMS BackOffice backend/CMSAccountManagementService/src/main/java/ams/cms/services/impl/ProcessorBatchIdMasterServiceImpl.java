package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ProcessorBatchIdMasterDao;
import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.services.ProcessorBatchIdMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class ProcessorBatchIdMasterServiceImpl implements ProcessorBatchIdMasterService
{

	@Autowired
	private ProcessorBatchIdMasterDao processorBatchIdMasterDao;
	
	@Override
	public void addProcessorBatchId(ProcessorBatchIdMaster processorBatchSummaryMaster)
	{
		processorBatchIdMasterDao.save(processorBatchSummaryMaster);	
	}

	@Override
	public List<ProcessorBatchIdMaster> getAllProcessorBatchIdData()
	{
		List<ProcessorBatchIdMaster> processorBatchIdMasterData = processorBatchIdMasterDao.findAll();
		return processorBatchIdMasterData;
	}

	@Override
	public ProcessWebResponse getViewProcessorBatchIdPagination(ProcessorBatchIdMaster processorBatchIdMaster,
			String pageno, String rwcount) 
		{
		    ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try 
			{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = processorBatchIdMasterDao.getViewProcessorBatchIdPagination(processorBatchIdMaster,pageno,offset);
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
	public ProcessWebResponse getSearchProcessorBatchStatement(String keyword, String fromDate, String toDate,String pageno, String rwcount)
	 {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = processorBatchIdMasterDao.getSearchProcessorBatchStatement(keyword,fromDate,toDate,pageno,offset);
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
