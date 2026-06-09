package ams.cms.services;

import java.util.List;

import ams.cms.model.AccountTypeCategory;

public interface AccountTypeCategoryService {
	
	AccountTypeCategory addCategory(AccountTypeCategory AccountTypeCategory) throws Exception;
	
	Boolean isCategoryExists(AccountTypeCategory AccountTypeCategory);
	
	List<AccountTypeCategory> getAccountCategoryList();
}
