package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.NetworkTypeMasterDao;
import ams.cms.model.NetworkTypeMaster;
import ams.cms.services.NetworkTypeMasterService;

@Service
public class NetworkTypeMasterServiceImpl implements NetworkTypeMasterService
{
	
	@Autowired
	private NetworkTypeMasterDao networkTypeMasterDao;

	@Override
	public boolean isNetworkTypeAlreadyExist(NetworkTypeMaster networkTypeMaster) 
	{	
		return networkTypeMasterDao.isTcsAlreadyExist(networkTypeMaster);
	}

	@Override
	public NetworkTypeMaster addNetworkTypeMaster(NetworkTypeMaster networkTypeMaster) 
	{
		 networkTypeMasterDao.save(networkTypeMaster); 
		 return networkTypeMaster;
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnNetworkType(NetworkTypeMaster networkTypeMaster) 
	{	
		return networkTypeMasterDao.IsGLAccTypeAlreadyExistOnNetworkType(networkTypeMaster);
	}

	@Override
	public List<String> getNetworkTypeList() 
	{
		List<String> networkTypeList = new ArrayList<>();
		List<NetworkTypeMaster> networkTypeMasterList = networkTypeMasterDao.getNetworkTypeList();
		if(networkTypeMasterList.size()>0) {
			networkTypeList = networkTypeMasterList.stream().map(NetworkTypeMaster::getNetworkType).collect(Collectors.toList());
		}
		return networkTypeList;
	}

}
