package ams.cms.services;

import java.util.List;

import ams.cms.model.BankGLAccountTypeMaster;

public interface BankGLAccountTypeMasterService 
{

	int addBankGLAccountTypeMaster(BankGLAccountTypeMaster bankGLAccountTypeMaster);

	List<BankGLAccountTypeMaster> getallBankGLdata(BankGLAccountTypeMaster bankGLAccountTypeMaster);

	List<BankGLAccountTypeMaster> getAllBankGLType();

}
