package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ResponseCodeMasterDao;
import ams.cms.model.ResponseCodeMaster;
import ams.cms.services.ResponseCodeMasterService;
import ams.cms.utility.Utils;

@Service
public class ResponseCodeMasterServiceImpl implements ResponseCodeMasterService{

	@Autowired
	ResponseCodeMasterDao responseCodeMasterDao;
		
	@Override
	public ResponseCodeMaster addResponseCode(ResponseCodeMaster codeMaster) {
		codeMaster.setStrCreatedDate(Utils.getCurrentDate());
		 responseCodeMasterDao.save(codeMaster);
		 return codeMaster;
	}

	@Override
	public int isAlreadyExists(ResponseCodeMaster responseCodeDescrptionMaster) {
		return responseCodeMasterDao.isAlreadyExists(responseCodeDescrptionMaster);
	}

	@Override
	public List<ResponseCodeMaster> viewAllCodes(ResponseCodeMaster responseCodeDescrptionMaster) {
		return responseCodeMasterDao.viewAllCodes(responseCodeDescrptionMaster);
	}


	@Override
	public List<ResponseCodeMaster> getResponseData() {
		return responseCodeMasterDao.getResponseData();
	}

	
	


}
