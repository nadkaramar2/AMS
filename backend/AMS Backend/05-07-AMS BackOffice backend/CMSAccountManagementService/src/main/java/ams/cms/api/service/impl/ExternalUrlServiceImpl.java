package ams.cms.api.service.impl;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.ExternalServiceUrlDao;
import ams.cms.api.model.ExternalServiceUrlMaster;
import ams.cms.api.service.ExternalUrlService;
import ams.cms.logger.AMSLogger;
//import ams.cms.repository.ExternalServiceUrlRepository;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@Service
public class ExternalUrlServiceImpl implements ExternalUrlService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ExternalUrlServiceImpl.class);
	
    @Autowired
    private ExternalServiceUrlDao externalServiceUrlDao;

	@Override
	public int saveExternalUriService(ExternalServiceUrlMaster externalServiceUriMaster) 
	{
		try 
		{
			externalServiceUriMaster.setCreatedDate(Utils.getCurrentDate());
			externalServiceUriMaster.setUpdatedDate(Utils.getCurrentDate());
			
			Serializable serializableKey =  externalServiceUrlDao.save(externalServiceUriMaster);
			
			System.out.println(serializableKey);
			
			String keyString = serializableKey.toString();
			int integerKey = Integer.parseInt(keyString);
			return integerKey;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public boolean isServiceNameExist(ExternalServiceUrlMaster externalServiceUriMaster)
	{ 
		return externalServiceUrlDao.isEndPointExist(externalServiceUriMaster);
	}

	@Override
	public ProcessWebResponse getExtServiceUrlData(ExternalServiceUrlMaster externalServiceUriMaster, String rwcount, String pageno) 
	{
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try {
			int offset = Utils.getOffsetValue(rwcount,pageno);
			processWebResponse = externalServiceUrlDao.getExtServiceUrlDataWithPagination(externalServiceUriMaster,rwcount,offset);
			
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(rwcount);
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

	@Override
	public int updateExtServiceUrlData(ExternalServiceUrlMaster externalServiceUriMaster) {
		// TODO Auto-generated method stub
		return externalServiceUrlDao.updateExtServiceUrlData(externalServiceUriMaster);
	}

	@Override
	public ExternalServiceUrlMaster getExtSeriveUrlDataByID(ExternalServiceUrlMaster externalServiceUriMaster) {
		// TODO Auto-generated method stub
		return externalServiceUrlDao.getExtServiceUrlDataByID(externalServiceUriMaster);
	}

	@Override
	public ProcessWebResponse getExtServiceUrlSearch(String keyword, String fromDate, String toDate, String pageno,String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = externalServiceUrlDao.getExtServiceUrlSearch(keyword,fromDate,toDate,pageno,offset);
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
