package ams.cms.services;

import java.util.List;

import ams.cms.api.response.InternalOperationTallyDTO;
import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.model.APIDataRecord;
public interface APIDataRecordService 
{
	public APIDataRecord getAPIDataRecordBasedOnParam(APIDataRecord apiDataRecord);
	
	public void addAPIDataRecord(APIDataRecord apiDataRecord);	
	
	public List<InternalOperationTallyDTO> getTxnDataByTransactionId(String txnId);
	
	public int updateApiDataRecord(APIDataRecord apiDataRecord);

	public List<TransactionTallyDTO> getTxnTallyList();
}
