package ams.cms.services;

import java.util.List;

import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TcsTypeMaster;

public interface TcsTypeMasterService 
{

	TcsTypeMaster addData(TcsTypeMaster tcsTypeMaster);

	boolean isTcsAlreadyExist(TcsTypeMaster tcsTypeMaster);

	List<GLAccountTypeMaster> getAllGlTypeMasterList();

	boolean IsGLAccTypeAlreadyExistOnTcsType(TcsTypeMaster tcsTypeMaster);
	
	List<String> getTcsType();

}
