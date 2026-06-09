package ams.cms.services.impl;

import java.util.List;

//import javax.transaction.Transactional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.response.InternalOperationTallyDTO;
import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.dao.APIDataRecordDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.APIDataRecord;
import ams.cms.services.APIDataRecordService;
import ams.cms.utility.Utils;

//@Transactional
@Service
public class APIDataRecordServiceImpl implements APIDataRecordService 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(APIDataRecordServiceImpl.class);
	
	@Autowired
	private APIDataRecordDao apiDataRecordDao;
	
	@Override
	public void addAPIDataRecord(APIDataRecord apiDataRecord)
	{
		try
		{
			apiDataRecord.setCreatedDate(Utils.getCurrentDate());
			apiDataRecordDao.save(apiDataRecord);
		}
		catch(Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
	}	

	@Override
	public List<InternalOperationTallyDTO> getTxnDataByTransactionId(String txnId) 
	{
		return apiDataRecordDao.getTxnDataByTransactionId(txnId);
	}

	@Override
	public int updateApiDataRecord(APIDataRecord apiDataRecord) 
	{
		return apiDataRecordDao.updateApiDataRecord(apiDataRecord);
	}

	@Override
	public APIDataRecord getAPIDataRecordBasedOnParam(APIDataRecord apiDataRecord) 
	{
		return apiDataRecordDao.getAPIDataRecordBasedOnParam(apiDataRecord);		
	}

	@Override
	public List<TransactionTallyDTO> getTxnTallyList() 
	{
		return apiDataRecordDao.getTxnTallyList();
	}
	
}
