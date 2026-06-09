package ams.cms.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.impl.LevyTypeDaoImpl;
import ams.cms.model.LevyfeeTypeMaster;
import ams.cms.services.LevyFeeTypeService;

@Service
public class LevyServiceImpl implements LevyFeeTypeService {

	@Autowired
	LevyTypeDaoImpl levyTypeDaoImpl;

	@Override
	public LevyfeeTypeMaster saveLevyTypeList(LevyfeeTypeMaster levyfeeTypeMaster) {
		// TODO Auto-generated method stub
		levyfeeTypeMaster.setCreatedDate(new Date());
		levyfeeTypeMaster.setUpdatedDate(new Date());
		levyTypeDaoImpl.save(levyfeeTypeMaster);
		return levyfeeTypeMaster;	
    }

	@Override
	public List<LevyfeeTypeMaster> getLevyTypeList() {
		// TODO Auto-generated method stub
		return levyTypeDaoImpl.getLevyTypeList();
	}

}