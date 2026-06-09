package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.AccountTypeCategoryDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.AccountTypeCategory;

@Repository
public class AccountTypeCategoryDaoImpl extends AbstractGenericDao<AccountTypeCategory> implements AccountTypeCategoryDao
{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public Boolean isCategoryExists(AccountTypeCategory AccountTypeCategory) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT count(*) FROM account_type_category_master WHERE type = ?;");
			int basecountryExists = this.jdbcTemplate.queryForObject(
					sql.toString(),
					Integer.class,
					new Object[]
					{
						AccountTypeCategory.getType()
					}
				);
			if(basecountryExists > 0)
			{
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<AccountTypeCategory> getAccountCategoryList() {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT * FROM account_type_category_master ;");
			List<AccountTypeCategory> accountTypeCategoryList = this.jdbcTemplate.query(
					sql.toString(),
					new BeanPropertyRowMapper<AccountTypeCategory>(AccountTypeCategory.class),
					new Object[]
					{
					}
				);
			if(accountTypeCategoryList.size() > 0)
			{
				return accountTypeCategoryList;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
