package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.GstTypeMasterDao;
import ams.cms.model.GstTypeMaster;
import ams.cms.services.GstTypeMasterService;

@Service
public class GstTypeMasterServiceImpl implements GstTypeMasterService 
{

	@Autowired
	private GstTypeMasterDao gstTypeMasterDao;
	
	@Override
	public GstTypeMaster getGstTypeMasterByGstType(GstTypeMaster gstTypeMaster) 
	{	
		return gstTypeMasterDao.getGstTypeMasterByGstType(gstTypeMaster);
	}

	@Override
	public GstTypeMaster getAddGstTypelist(GstTypeMaster gstTypeMaster) 
	{
	  gstTypeMasterDao.save(gstTypeMaster);
      return gstTypeMaster;
	}

	@Override
	public boolean isGLAccTypeAlreadyExistOnGstType(GstTypeMaster gstTypeMaster) {
		// TODO Auto-generated method stub
		return gstTypeMasterDao.isGLAccTypeAlreadyExistOnGstType(gstTypeMaster);

	}

	@Override
	public boolean isGstTypeAlreadyExist(GstTypeMaster gstTypeMaster) 
	{	
		return gstTypeMasterDao.isGstTypeAlreadyExist(gstTypeMaster);
	}

	@Override
	public List<String> getGstTypeList() 
	{
		List<String> gstTypeList = new ArrayList<>();
		List<GstTypeMaster> gstTypeMasterList = gstTypeMasterDao.getGstTypeList();
		if(gstTypeMasterList.size()>0) {
			gstTypeList = gstTypeMasterList.stream().map(GstTypeMaster::getGstType).collect(Collectors.toList());
		}
		return gstTypeList;
	}
	

}
