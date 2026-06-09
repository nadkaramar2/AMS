package ams.cms.dao.impl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MultiCurrencyWalletAccountTypeDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MultiCurrencyWalletAccountTypeMaster;


@Repository
public class MultiCurrencyWalletAccountTypeDaoImpl extends AbstractGenericDao<MultiCurrencyWalletAccountTypeMaster> implements MultiCurrencyWalletAccountTypeDao
{

	@Autowired
	JdbcTemplate jdbcTemplate;
		

	@SuppressWarnings("unchecked")
	@Override
	public List<MultiCurrencyWalletAccountTypeMaster> getAccountTypeWiseMultiCurrencyWalletList(MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallet) 
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			criteria.add(Restrictions.eq("strAccountType", accountWisePriorityWallet.getStrAccountType()));
			
			List<MultiCurrencyWalletAccountTypeMaster> listData = (List<MultiCurrencyWalletAccountTypeMaster>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			System.out.println("AccountWisePriorityWalletDaoImpl.getAccountTypeWiseMultiCurrencyWalletList()"+e);
			e.printStackTrace();
		}
		return null;
	}

	

}
