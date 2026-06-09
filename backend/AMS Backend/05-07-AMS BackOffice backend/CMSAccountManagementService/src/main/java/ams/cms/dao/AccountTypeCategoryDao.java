package ams.cms.dao;

import java.util.List;

import ams.cms.model.AccountTypeCategory;

public interface AccountTypeCategoryDao extends GenericDao<AccountTypeCategory>{
	
	Boolean isCategoryExists(AccountTypeCategory AccountTypeCategory);

	List<AccountTypeCategory> getAccountCategoryList();

}
