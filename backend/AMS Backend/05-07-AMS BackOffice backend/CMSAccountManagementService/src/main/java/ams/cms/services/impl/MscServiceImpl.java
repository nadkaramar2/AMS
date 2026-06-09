package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.impl.MscDaoImpl;
import ams.cms.model.MscMaster;
import ams.cms.services.MscService;


@Service
public class MscServiceImpl implements MscService
{

	@Autowired
	private MscDaoImpl mscDaoImpl;
	
	@Override
	public MscMaster addMscTypelist(MscMaster mascMaster) 
	{
		    mascMaster.setCreatedDate(new Date());
			mscDaoImpl.save(mascMaster);
			return mascMaster;		
	}
	
	
	@Override
	public List<String> getAllMscTypeMaster()
	{	
		List<String> mscTypeList = new ArrayList<>();
		List<MscMaster> mscTypeMasterList = mscDaoImpl.getAllMscTypeMaster();
		if(mscTypeMasterList.size()>0) 
		{
			mscTypeList = mscTypeMasterList.stream().map(MscMaster::getMscType).collect(Collectors.toList());
		}
		return mscTypeList;
	}

}
