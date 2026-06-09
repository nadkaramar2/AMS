package ams.cms.services;

import java.util.List;

import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.model.APIDataRecord;
import ams.cms.util.ProcessWebResponse;

public interface TransactionTallyService 
{
	List<APIDataRecord> getApiDataRecordList(APIDataRecord apiDataRecord);

	ProcessWebResponse getApiRecordPaginationData(APIDataRecord apiDataRecord, String pageno, String rwcount);

	List<TransactionTallyDTO> getTxnIdByApiRecord(APIDataRecord apiDataRecord);

	ProcessWebResponse getTxnTallySearchList(String keyword, String fromDate, String toDate, String pageno,String rwcount);
}
