package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.FeeTypeMaster;
import ams.cms.util.ProcessWebResponse;

public interface FeeTypeService 
{
	List<FeeTypeMaster> getGLAccountInfoBasedOnFeeType(FeeTypeMaster feeTypeMaster);
	
	List<FeeTypeMaster> getFeeCollectedBalance(FeeTypeMaster feeTypeMaster);

	Boolean validateFeeType(FeeTypeMaster feeTypeMaster);

	FeeTypeMaster saveFeeTypeMappingData(FeeTypeMaster feeTypeMaster);

	boolean isVatTypeAlreadyExist(FeeTypeMaster feeTypeMaster);
	
	public ProcessWebResponse getFeeCollectedBalance(FeeTypeMaster feeTypeMaster,String pageNo, String rwCount);

	List<String> getAllFeeAccountTypes();

	ProcessWebResponse getFeesCollectedSearch(String keyword, String pageno, String rwcount);
}
