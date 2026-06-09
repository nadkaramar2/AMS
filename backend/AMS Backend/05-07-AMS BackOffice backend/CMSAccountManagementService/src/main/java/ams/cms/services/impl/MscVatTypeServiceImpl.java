package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MscVatDao;
import ams.cms.dao.impl.MscTypeDaoImpl;
import ams.cms.model.MscVatTypeMaster;
import ams.cms.services.MscVatTypeService;

@Service
public class MscVatTypeServiceImpl implements MscVatTypeService {
	
	@Autowired
	private MscTypeDaoImpl mscTypeDaoImpl;
	
	@Autowired
	private MscVatDao mscVatDao;
	

	@Override
	public MscVatTypeMaster saveMscVatTypeList(MscVatTypeMaster mscVatTypeMaster) {
		// TODO Auto-generated method stub
		mscVatTypeMaster.setCreatedDate(new Date());
		mscVatTypeMaster.setUpdatedDate(new Date());
		mscTypeDaoImpl.save(mscVatTypeMaster);
		return mscVatTypeMaster;	
	}


	@Override
	public List<MscVatTypeMaster> getMscVatTypeList() {
		
		return mscVatDao.getMscVatTypeList();
	}


}
