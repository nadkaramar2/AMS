package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.FeeTypeMaster;
import ams.cms.dao.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface FeeTypeMasterDao extends GenericDao<FeeTypeMaster>
{
	List<FeeTypeMaster> getGLAccountInfoBasedOnFeeType(FeeTypeMaster feeTypeMaster);
	
	List<FeeTypeMaster> getFeeCollectedBalance(FeeTypeMaster feeTypeMaster);

	Boolean validateFeeType(FeeTypeMaster feeTypeMaster);

	boolean isVatTypeAlreadyExist(FeeTypeMaster feeTypeMaster);
	
	public ProcessWebResponse getFeeCollectedBalance(FeeTypeMaster feeTypeMaster, String pageNo, int offSet);

	List<FeeTypeMaster> getAllFeeAccountTypes();

	ProcessWebResponse getFeesCollectedSearch(String keyword, String pageno, int offset);
}
