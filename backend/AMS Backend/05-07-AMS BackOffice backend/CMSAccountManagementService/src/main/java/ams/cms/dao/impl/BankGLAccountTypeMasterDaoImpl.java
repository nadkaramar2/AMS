package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.BankGLAccountTypeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.BankGLAccountTypeMaster;

@Repository
public class BankGLAccountTypeMasterDaoImpl extends AbstractGenericDao<BankGLAccountTypeMaster> implements BankGLAccountTypeMasterDao
{
   
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<BankGLAccountTypeMaster> getAllBankGLType() 
	{

		try {
			StringBuilder statementQuery = new StringBuilder("SELECT CONCAT(bgatm.account_type,'-',bgatm.account_number) AS accountType FROM bank_gl_account_type_master AS bgatm ");
	 
	     	System.out.println(statementQuery);		
			List<BankGLAccountTypeMaster> glTypelist = jdbcTemplate.query(statementQuery.toString(),
					new BeanPropertyRowMapper<BankGLAccountTypeMaster>(BankGLAccountTypeMaster.class), new Object[] {});
	 
			
			if (glTypelist !=null && glTypelist.size() > 0)
			{
				return glTypelist;
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
			return null;
	}
}
