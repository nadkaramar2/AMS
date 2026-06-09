package ams.cms.dao;

import java.util.List;

import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.util.ProcessWebResponse;

public interface ProcessorBatchSummaryDao extends GenericDao<ProcessorBatchSummaryMaster>
{

	List<ProcessorBatchSummaryMaster> findAllBatchSummaryData();

	List<ProcessorBatchSummaryMaster> findAllByProcessorBatchId(ProcessorBatchSummaryMaster processorBatchSummaryMaster);

	ProcessWebResponse getViewProcessorBatchSummaryPagination(ProcessorBatchSummaryMaster processorBatchSummaryMaster,
			String pageno, int offset);

	ProcessWebResponse getBatchProcessorSummaryStatement(String keyword, String fromDate, String toDate, String pageno,
			int offset);

	

}
