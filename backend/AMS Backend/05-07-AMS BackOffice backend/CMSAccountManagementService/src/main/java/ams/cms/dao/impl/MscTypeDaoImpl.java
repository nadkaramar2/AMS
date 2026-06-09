package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MscVatDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MscVatTypeMaster;

@Repository
public class MscTypeDaoImpl extends AbstractGenericDao<MscVatTypeMaster> implements MscVatDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public MscVatTypeMaster saveMscVatTypeList(MscVatTypeMaster mscVatTypeMaster) {
		// TODO Auto-generated method stub
		return null;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public List<MscVatTypeMaster> getMscVatTypeList( ) {
		// TODO Auto-generated method stub
		try 
		{
			String sql = "SELECT msc_vat_type AS mscVatType "
					+ "FROM msc_vat_type_master ";
			List<MscVatTypeMaster> list = this.jdbcTemplate.query(sql, (RowMapper) new BeanPropertyRowMapper(MscVatTypeMaster.class), new Object[] {});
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
