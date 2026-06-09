package ams.cms.dao;


import java.util.List;

import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TcsTypeMaster;

public interface TcsTypeMasterDao extends GenericDao<TcsTypeMaster>
{

	boolean isTcsAlreadyExist(TcsTypeMaster tcsTypeMaster);

	List<GLAccountTypeMaster> getAllGlTypeMasterList();

	boolean IsGLAccTypeAlreadyExistOnTcsType(TcsTypeMaster tcsTypeMaster);

	List<TcsTypeMaster> getTcsType();

}
