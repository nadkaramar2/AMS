package ams.cms.services;

import java.util.List;

import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.util.ProcessWebResponse;

public interface MerchantCategoryCodeMasterService 
{
	List<MerchantCategoryCodeMaster> getAllListOfMerchantCategoryCode(MerchantCategoryCodeMaster merchantCategoryCodeMaster) throws Exception;

	List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster) throws Exception;

	List<MerchantCategoryCodeMaster> getSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster) throws Exception;

	List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster, long pageno, long rwcount);

	List<MerchantCategoryCodeMaster> getSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster, long pageno, long rwcount);

	boolean alreadyExists(MerchantCategoryCodeMaster merchantCategoryCodeMaster);

	MerchantCategoryCodeMaster addMccode(MerchantCategoryCodeMaster merchantCategoryCodeMaster);

	ProcessWebResponse getUnSelectedallMccSearch(String keyword, String pageno, String rwcount);
}
