
package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MultiCurrencyFeeTypeMasterDao;
import ams.cms.model.MultiCurrencyFeeTypeMaster;
import ams.cms.services.MultiCurrencyFeeTypeMasterService;

@Service
public class MultiCurrencyFeeTypeMasterServiceImpl implements MultiCurrencyFeeTypeMasterService
{
	@Autowired
	 MultiCurrencyFeeTypeMasterDao multiCurrencyFeeTypeMasterDao;

	@Override
	public MultiCurrencyFeeTypeMaster getFeeTypeDetails(MultiCurrencyFeeTypeMaster feeTypeMaster) {
		
		return multiCurrencyFeeTypeMasterDao.getFeeTypeDetails(feeTypeMaster);
	}

	@Override
	public MultiCurrencyFeeTypeMaster addData(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster) 
	{
		 multiCurrencyFeeTypeMasterDao.save(multiCurrencyFeeTypeMaster);
		 return multiCurrencyFeeTypeMaster;
	}

	@Override
	public boolean isFeeTypeAlreadyExit(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster) 
	{
		return multiCurrencyFeeTypeMasterDao.isFeeTypeAlreadyExit(multiCurrencyFeeTypeMaster);
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnFeeType(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster) 
	{
		return multiCurrencyFeeTypeMasterDao.IsGLAccTypeAlreadyExistOnFeeType(multiCurrencyFeeTypeMaster);
	}

}


