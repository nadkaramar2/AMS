package ams.cms.dao;

import java.util.List;

import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.model.APIDataRecord;
import ams.cms.util.ProcessWebResponse;

public interface TransactionTallyDao extends GenericDao<APIDataRecord>
{
	List<APIDataRecord> getApiDataRecordList(APIDataRecord apiDataRecord);
	
	ProcessWebResponse getApiRecordPaginationData(APIDataRecord apiDataRecord, String pageno, int rwcount);

	ProcessWebResponse getApiRecordByTranIdAndSpecificStatus(APIDataRecord apiDataRecord, String pageno, int offset,
			String tranId, String status);

	List<TransactionTallyDTO> getTxnIdByApiRecord(APIDataRecord apiDataRecord);

	ProcessWebResponse getTxnTallySearchList(String keyword, String fromDate, String toDate, String pageno, int offset);
}
