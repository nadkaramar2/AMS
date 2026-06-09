package ams.cms.services;

import java.util.List;

import ams.cms.model.LevyfeeTypeMaster;

public interface LevyFeeTypeService {
	
	public LevyfeeTypeMaster saveLevyTypeList(LevyfeeTypeMaster levyfeeTypeMaster);
	
	public List<LevyfeeTypeMaster> getLevyTypeList();

}
