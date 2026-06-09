package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.TcsTypeMasterDao;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TcsTypeMaster;
import ams.cms.services.TcsTypeMasterService;

@Service
public class TcsTypeMasterServiceImpl implements TcsTypeMasterService 
{

	@Autowired
	private TcsTypeMasterDao tcsTypeMasterDao;
	
	@Override
	public TcsTypeMaster addData(TcsTypeMaster tcsTypeMaster) 
	{
		tcsTypeMasterDao.save(tcsTypeMaster);
		return tcsTypeMaster;
	
	}

	@Override
	public boolean isTcsAlreadyExist(TcsTypeMaster tcsTypeMaster) 
	{	
		return tcsTypeMasterDao.isTcsAlreadyExist(tcsTypeMaster);
	}

	@Override
	public List<GLAccountTypeMaster> getAllGlTypeMasterList() 
	{
		return tcsTypeMasterDao.getAllGlTypeMasterList();
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnTcsType(TcsTypeMaster tcsTypeMaster) 
	{
		return tcsTypeMasterDao.IsGLAccTypeAlreadyExistOnTcsType(tcsTypeMaster);
	}
	
	@Override
	public List<String> getTcsType() {
		List<String> chargeTypeList = new ArrayList<>();
		List<TcsTypeMaster> chargeTypeMasterList = tcsTypeMasterDao.getTcsType();
		if(chargeTypeMasterList.size()>0) {
			 chargeTypeList = chargeTypeMasterList.stream().map(TcsTypeMaster::getTcsType).collect(Collectors.toList());
		}
		return chargeTypeList;
	}

}
