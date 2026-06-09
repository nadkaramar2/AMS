package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.AccountTypeCategoryDao;
import ams.cms.model.AccountTypeCategory;
import ams.cms.services.AccountTypeCategoryService;

@Service
public class AccountTypeCategoryServiceImpl implements AccountTypeCategoryService{
	
	@Autowired
	AccountTypeCategoryDao accountTypeCategoryDao;
	
	@Override
	public AccountTypeCategory addCategory(AccountTypeCategory AccountTypeCategory) throws Exception {
		accountTypeCategoryDao.save(AccountTypeCategory);
		return AccountTypeCategory;
	}

	@Override
	public Boolean isCategoryExists(AccountTypeCategory AccountTypeCategory) {
		Boolean isCategoryExists = accountTypeCategoryDao.isCategoryExists(AccountTypeCategory);
		return isCategoryExists;
	}

	@Override
	public List<AccountTypeCategory> getAccountCategoryList() {
		List<AccountTypeCategory> accountTypeCategoryList = accountTypeCategoryDao.getAccountCategoryList();
		return accountTypeCategoryList;
	}

}
