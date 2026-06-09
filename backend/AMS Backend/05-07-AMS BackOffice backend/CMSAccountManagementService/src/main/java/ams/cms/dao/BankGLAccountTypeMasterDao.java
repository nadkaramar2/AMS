package ams.cms.dao;


import java.util.List;

import ams.cms.model.BankGLAccountTypeMaster;

public interface BankGLAccountTypeMasterDao extends GenericDao<BankGLAccountTypeMaster> 
{

	List<BankGLAccountTypeMaster> getAllBankGLType();

}
