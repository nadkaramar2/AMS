package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.dao.TransactionTallyDao;
import ams.cms.model.APIDataRecord;
import ams.cms.services.TransactionTallyService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class TransactionTallyServiceImpl implements TransactionTallyService
{
    @Autowired
    TransactionTallyDao transactionTallyDao;

	@Override
	public List<APIDataRecord> getApiDataRecordList(APIDataRecord apiDataRecord) 
	{
		return transactionTallyDao.getApiDataRecordList(apiDataRecord);
	}

	@Override
	public ProcessWebResponse getApiRecordPaginationData(APIDataRecord apiDataRecord, String pageno, String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try 
		{
			
			int offset = Utils.getOffsetValue(pageno,rwcount);
			
			if (apiDataRecord.getFromDate() != null && apiDataRecord.getToDate() != null) 
			{
			    processWebResponse = transactionTallyDao.getApiRecordPaginationData(apiDataRecord,pageno,offset);
			} 
			else if (apiDataRecord.getTranId() != null && apiDataRecord.getStatus() != null && apiDataRecord.getFromDate() == null && apiDataRecord.getToDate() == null ) 
			{
			    processWebResponse = transactionTallyDao.getApiRecordByTranIdAndSpecificStatus(apiDataRecord,pageno,offset,apiDataRecord.getTranId(), apiDataRecord.getStatus());
			}
		    double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
	     }
		 catch (Exception e)
		{
			e.printStackTrace();
	    }
	  return processWebResponse;
	}

	@Override
	public List<TransactionTallyDTO> getTxnIdByApiRecord(APIDataRecord apiDataRecordIns)
	{
		return transactionTallyDao.getTxnIdByApiRecord(apiDataRecordIns);
	}

	@Override
	public ProcessWebResponse getTxnTallySearchList(String keyword, String fromDate, String toDate, String pageno,String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = transactionTallyDao.getTxnTallySearchList(keyword,fromDate,toDate,pageno,offset);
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
