package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.util.ProcessWebResponse;

public interface PreSubAccountMasterService {

	PreSubAccountMaster savePreSubAccountMaster(PreSubAccountMaster preSubAccMaster) throws Exception;

	String getAccountTypeExist(PreSubAccountMaster preSubAccMaster) throws Exception;
	
	int updateIsAccountNoCreatedField(PreSubAccountMaster preSubAccountMaster) throws Exception;
	
	List<PreSubAccountMaster> getPendingRegCustWithLinkAccount(PreSubAccountMaster preSubAccountMaster);

	ProcessWebResponse getPendingRegCustWithLinkAccountPagination(PreSubAccountMaster preSubAccountMaster, String pageno,
			String rwcount);
	
	ProcessWebResponse getRegisterLinkedSearchList(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);

}
