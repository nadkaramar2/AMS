package ams.cms.dao;

import java.util.List;

import ams.cms.model.ParentMenuMaster;

public interface ParentMenuMasterDao extends GenericDao<ParentMenuMaster>{
	
	public List<ParentMenuMaster> getAllParentMenuList(ParentMenuMaster parentMenuMaster);

}
