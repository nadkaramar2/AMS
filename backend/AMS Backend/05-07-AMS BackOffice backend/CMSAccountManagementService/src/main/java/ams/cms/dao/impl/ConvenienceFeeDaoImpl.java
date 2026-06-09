package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ConvenienceFeeDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ConvenienceFeeMaster;
import ams.cms.model.ConvenienceVatTypeMaster;

@Repository
public class ConvenienceFeeDaoImpl extends AbstractGenericDao<ConvenienceFeeMaster> implements ConvenienceFeeDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ConvenienceFeeMaster> getConvenienceFeeTypeList() {
		// TODO Auto-generated method stub
			try 
			{
				String sql = "SELECT convenience_fee_type AS convenienceFeeType "
						+ "FROM convenience_fee_type_master ";
				List<ConvenienceFeeMaster> list = this.jdbcTemplate.query(sql, (RowMapper) new BeanPropertyRowMapper(ConvenienceFeeMaster.class), new Object[] {});
				System.out.println("GLAccountCreationDaoImpl.getGlAccTypeAccNumberList()"+list);
				return list;
			}
			catch (Exception e) 
			{
				e.printStackTrace();
				System.out.println("Exception in getConvenienceFeeTypeList()"+e);
			}
			return null;
	}
}
