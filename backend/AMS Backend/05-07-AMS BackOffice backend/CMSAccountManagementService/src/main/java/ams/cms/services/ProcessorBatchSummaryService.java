package ams.cms.services;



import java.util.List;

import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.util.ProcessWebResponse;

public interface ProcessorBatchSummaryService
{

	void addBatchProcessorSummary(ProcessorBatchSummaryMaster processorBatchSummaryMaster);
	
	public List<ProcessorBatchSummaryMaster> getAllBatchProcessorSummaryData();

	ProcessWebResponse getViewProcessorBatchSummaryPagination(ProcessorBatchSummaryMaster processorBatchSummaryMaster,
			String pageno, String rwcount);

	ProcessWebResponse getBatchProcessorSummaryStatement(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);

}
