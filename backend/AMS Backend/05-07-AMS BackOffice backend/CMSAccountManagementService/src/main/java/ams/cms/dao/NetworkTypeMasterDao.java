package ams.cms.dao;

import java.util.List;

import ams.cms.model.NetworkTypeMaster;

public interface NetworkTypeMasterDao extends GenericDao<NetworkTypeMaster>{

	boolean isTcsAlreadyExist(NetworkTypeMaster networkTypeMaster);

	boolean IsGLAccTypeAlreadyExistOnNetworkType(NetworkTypeMaster networkTypeMaster);

	List<NetworkTypeMaster> getNetworkTypeList();


}
