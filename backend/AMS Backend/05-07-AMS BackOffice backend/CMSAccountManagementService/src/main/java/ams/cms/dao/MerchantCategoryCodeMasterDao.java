package ams.cms.dao;

import java.util.List;

import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.util.ProcessWebResponse;

public interface MerchantCategoryCodeMasterDao extends GenericDao<MerchantCategoryCodeMaster>
{
	List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster);
	List<MerchantCategoryCodeMaster> getSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster);
	List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster,
			long pageno, long rwcount);
	List<MerchantCategoryCodeMaster> getSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster,long pageno, long rwcount);
	
	boolean alreadyExists(MerchantCategoryCodeMaster merchantCategoryCodeMaster);

	ProcessWebResponse getUnSelectedallMccSearch(String keyword, String pageno, int offset);
}
