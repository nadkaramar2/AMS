package ams.cms.dao;

import java.util.List;

import ams.cms.model.LevyfeeTypeMaster;

public interface LevyfeeDao {
	
	public LevyfeeTypeMaster saveLevyTypeList(LevyfeeTypeMaster levyfeeTypeMaster);
	
	public List<LevyfeeTypeMaster> getLevyTypeList();

}
