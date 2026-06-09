package ams.cms.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.impl.ConvenienceFeeDaoImpl;
import ams.cms.model.ConvenienceFeeMaster;
import ams.cms.services.ConvenienceService;

@Service
public class ConvenienceServiceImpl implements ConvenienceService {

	@Autowired
	private ConvenienceFeeDaoImpl convenienceFeeDaoImpl;
	
	@Override
	public ConvenienceFeeMaster addConvenienceFeeData(ConvenienceFeeMaster convenienceFeeMaster) {
		convenienceFeeMaster.setCreatedDate(new Date());
		convenienceFeeDaoImpl.save(convenienceFeeMaster);
		return convenienceFeeMaster;	
	}

	@Override
	public List<ConvenienceFeeMaster> getConvenienceFeeTypeList() {
		// TODO Auto-generated method stub
		return convenienceFeeDaoImpl.getConvenienceFeeTypeList();
	}

}
