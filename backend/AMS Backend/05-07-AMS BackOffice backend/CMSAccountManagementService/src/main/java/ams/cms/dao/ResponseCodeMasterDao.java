package ams.cms.dao;

import java.util.List;

import ams.cms.model.ResponseCodeMaster;

public interface ResponseCodeMasterDao extends GenericDao<ResponseCodeMaster>{
	
	public int isAlreadyExists(ResponseCodeMaster codeDescrptionMaster);

	public List<ResponseCodeMaster> viewAllCodes(ResponseCodeMaster responseCodeDescrptionMaster);



	public List<ResponseCodeMaster> getResponseData();
}
