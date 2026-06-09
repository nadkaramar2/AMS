package ams.cms.services;

import java.util.List;

import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.util.ProcessWebResponse;

public interface ProcessorBatchIdMasterService
{

	void addProcessorBatchId(ProcessorBatchIdMaster processorBatchSummaryMaster);
	
	public List<ProcessorBatchIdMaster> getAllProcessorBatchIdData();

	ProcessWebResponse getViewProcessorBatchIdPagination(ProcessorBatchIdMaster processorBatchIdMaster, String pageno,
			String rwcount);

	ProcessWebResponse getSearchProcessorBatchStatement(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
	
}
