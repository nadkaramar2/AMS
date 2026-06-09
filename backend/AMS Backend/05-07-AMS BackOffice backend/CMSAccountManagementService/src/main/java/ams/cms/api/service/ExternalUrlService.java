package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.ExternalServiceUrlMaster;
import ams.cms.util.ProcessWebResponse;

public interface ExternalUrlService 
{
	public boolean isServiceNameExist(ExternalServiceUrlMaster externalServiceUrlMaster);
	
	public int saveExternalUriService(ExternalServiceUrlMaster externalServiceUrlMaster);
		
	public ProcessWebResponse getExtServiceUrlData(ExternalServiceUrlMaster externalServiceUrlMaster ,String pageno, String rwcount);

	int updateExtServiceUrlData (ExternalServiceUrlMaster externalServiceUrlMaster);
	
	public ExternalServiceUrlMaster getExtSeriveUrlDataByID(ExternalServiceUrlMaster externalServiceUrlMaster);

	public ProcessWebResponse getExtServiceUrlSearch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}
