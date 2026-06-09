package ams.cms.dao;

import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.util.ProcessWebResponse;

public interface ProcessorBatchIdMasterDao extends GenericDao<ProcessorBatchIdMaster>
{
	ProcessWebResponse getViewProcessorBatchIdPagination(ProcessorBatchIdMaster processorBatchIdMaster, String pageno,
			int offset);

	ProcessWebResponse getSearchProcessorBatchStatement(String keyword, String fromDate, String toDate, String pageno,
			int offset);

}
