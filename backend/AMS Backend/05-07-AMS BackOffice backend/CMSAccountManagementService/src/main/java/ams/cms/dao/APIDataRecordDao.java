package ams.cms.dao;

import java.util.List;
import java.util.Map;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardTallyResponse;
import ams.cms.api.response.InternalOperationTallyDTO;
import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.model.APIDataRecord;


public interface APIDataRecordDao extends GenericDao<APIDataRecord>
{
	public APIDataRecord getAPIDataRecordBasedOnParam(APIDataRecord apiDataRecord);
	
	public List<InternalOperationTallyDTO> getTxnDataByTransactionId(String txnId);
	
	public int updateApiDataRecord(APIDataRecord apiDataRecord);

	public List<TransactionTallyDTO> getTxnTallyList();

	//created by ankit
	public DashboardTallyResponse getTallyStatusDataByDate(DashboardRequest dashboardRequest);

	public List<Map<String, Object>> getTallyStatusDataByDateForGraph(DashboardRequest dashboardRequest);
	//created by ankit
}
