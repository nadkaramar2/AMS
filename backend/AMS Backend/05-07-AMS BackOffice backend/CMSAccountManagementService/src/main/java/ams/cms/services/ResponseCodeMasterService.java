package ams.cms.services;

import java.util.List;

import ams.cms.model.ResponseCodeMaster;

public interface ResponseCodeMasterService {
	
	ResponseCodeMaster addResponseCode(ResponseCodeMaster codeMaster);

	int isAlreadyExists(ResponseCodeMaster responseCodeDescrptionMaster);
	
	public List<ResponseCodeMaster> viewAllCodes(ResponseCodeMaster responseCodeDescrptionMaster);

	List<ResponseCodeMaster> getResponseData();

	
}
