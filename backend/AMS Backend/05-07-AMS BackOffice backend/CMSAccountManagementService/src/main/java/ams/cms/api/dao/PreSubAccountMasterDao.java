package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.dao.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface PreSubAccountMasterDao extends GenericDao<PreSubAccountMaster>
{
	String getAccountTypeExist(PreSubAccountMaster preSubAccMaster);
	
	int updateIsAccountNoCreatedField(PreSubAccountMaster preSubAccountMaster);
	
	List<PreSubAccountMaster> getPendingRegCustWithLinkAccount(PreSubAccountMaster preSubAccountMaster);

	ProcessWebResponse getPendingRegCustWithLinkAccountPagination(PreSubAccountMaster preSubAccountMaster, String pageno,
			int rwcount);
	
	ProcessWebResponse getRegisterLinkedSearchList(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
