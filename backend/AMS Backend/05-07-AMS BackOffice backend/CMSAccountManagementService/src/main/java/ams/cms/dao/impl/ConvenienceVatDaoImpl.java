package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ConvenienceVatDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ConvenienceVatTypeMaster;

@Repository
public class ConvenienceVatDaoImpl extends AbstractGenericDao<ConvenienceVatTypeMaster> implements ConvenienceVatDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public ConvenienceVatTypeMaster saveConvenienceVatTypeList(ConvenienceVatTypeMaster convenienceVatTypeMaster) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ConvenienceVatTypeMaster> getConvenienceVatTypeList() {
		// TODO Auto-generated method stub
		try 
		{
			String sql = "SELECT convenience_vat_type AS convenienceVatType "
					+ "FROM convenience_vat_type_master ";
			List<ConvenienceVatTypeMaster> list = this.jdbcTemplate.query(sql, (RowMapper) new BeanPropertyRowMapper(ConvenienceVatTypeMaster.class), new Object[] {});
			System.out.println("GLAccountCreationDaoImpl.getGlAccTypeAccNumberList()"+list);
			return list;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("getMscVatTypeList.getMscVatTypeList()"+e);
		}
		return null;
	}


}
