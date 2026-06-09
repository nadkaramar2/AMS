package ams.cms.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ConvenienceVatDao;
import ams.cms.dao.impl.ConvenienceVatDaoImpl;
import ams.cms.model.ConvenienceVatTypeMaster;

import ams.cms.services.ConvenienceVatTypeService;


@Service
public class ConvenienceVatServiceImpl implements ConvenienceVatTypeService{
	
	@Autowired
	private ConvenienceVatDaoImpl convenienceVatDaoImpl;
	
	@Autowired
	private ConvenienceVatDao convenienceVatDao;


	@Override
	public ConvenienceVatTypeMaster saveConvenienceVatTypeList(ConvenienceVatTypeMaster convenienceVatTypeMaster) {
		// TODO Auto-generated method stub
		convenienceVatTypeMaster.setCreatedDate(new Date());
		convenienceVatTypeMaster.setUpdatedDate(new Date());
		convenienceVatDaoImpl.save(convenienceVatTypeMaster);
		return convenienceVatTypeMaster;
	}


	@Override
	public List<ConvenienceVatTypeMaster> getConvenienceVatTypeList() {
		// TODO Auto-generated method stub
		return convenienceVatDao.getConvenienceVatTypeList();
	}


}
