package ams.cms.services;

import ams.cms.model.MultiCurrencyFeeTypeMaster;

public interface MultiCurrencyFeeTypeMasterService {
	

MultiCurrencyFeeTypeMaster getFeeTypeDetails(MultiCurrencyFeeTypeMaster feeTypeMaster);

MultiCurrencyFeeTypeMaster addData(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster);

boolean isFeeTypeAlreadyExit(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster);

boolean IsGLAccTypeAlreadyExistOnFeeType(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster);

}
