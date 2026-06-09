package ams.cms.services;

import java.util.List;

import ams.cms.model.NetworkTypeMaster;

public interface NetworkTypeMasterService {

	boolean isNetworkTypeAlreadyExist(NetworkTypeMaster networkTypeMaster);

	NetworkTypeMaster addNetworkTypeMaster(NetworkTypeMaster networkTypeMaster);

	boolean IsGLAccTypeAlreadyExistOnNetworkType(NetworkTypeMaster networkTypeMaster);

	List<String> getNetworkTypeList();
	
	

}
