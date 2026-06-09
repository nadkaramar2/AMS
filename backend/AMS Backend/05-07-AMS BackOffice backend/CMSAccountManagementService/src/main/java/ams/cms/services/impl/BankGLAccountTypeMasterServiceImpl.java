package ams.cms.services.impl;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.BankGLAccountTypeMasterDao;
import ams.cms.model.BankGLAccountTypeMaster;
import ams.cms.services.BankGLAccountTypeMasterService;
import ams.cms.utility.Utils;


@Service
public class BankGLAccountTypeMasterServiceImpl implements BankGLAccountTypeMasterService
{
	@Autowired
	BankGLAccountTypeMasterDao  bankGLAccountTypeMasterDao;

	@Override
	public int addBankGLAccountTypeMaster(BankGLAccountTypeMaster bankGLAccountTypeMaster)
	{
		try 
		{
			bankGLAccountTypeMaster.setAccountOpenedDate(Utils.getCurrentDate());
			Serializable saveKey = bankGLAccountTypeMasterDao.save(bankGLAccountTypeMaster);
			String keyString = saveKey.toString();
			int parseInt = Integer.parseInt(keyString);
			
			return parseInt;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	   return 0;
	}

	@Override
	public List<BankGLAccountTypeMaster> getallBankGLdata(BankGLAccountTypeMaster bankGLAccountTypeMaster) 
	{
		List<BankGLAccountTypeMaster> BankGLlistdata = bankGLAccountTypeMasterDao.findAll();
		return  BankGLlistdata;
	}

	@Override
	public List<BankGLAccountTypeMaster> getAllBankGLType() {
		
		return bankGLAccountTypeMasterDao.getAllBankGLType();
		
	}

}
