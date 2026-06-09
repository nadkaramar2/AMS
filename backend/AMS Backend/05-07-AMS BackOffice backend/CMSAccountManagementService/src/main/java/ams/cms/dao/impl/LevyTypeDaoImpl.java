package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;


import ams.cms.dao.LevyfeeDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.LevyfeeTypeMaster;

@Repository
public class LevyTypeDaoImpl extends AbstractGenericDao<LevyfeeTypeMaster> implements LevyfeeDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public LevyfeeTypeMaster saveLevyTypeList(LevyfeeTypeMaster levyfeeTypeMaster) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<LevyfeeTypeMaster> getLevyTypeList() {
		// TODO Auto-generated method stub
		try 
		{
			String sql = "SELECT levy_fee_type AS levyFeeType "
					+ "FROM levy_fee_type_master ";
			List<LevyfeeTypeMaster> list = this.jdbcTemplate.query(sql, (RowMapper) new BeanPropertyRowMapper(LevyfeeTypeMaster.class), new Object[] {});
			System.out.println("GLAccountCreationDaoImpl.getGlAccTypeAccNumberList()"+list);
			return list;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("Exception in getLevyTypeList()"+e);
		}
		return null;
	}

	

}
