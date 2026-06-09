package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ParentMenuMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ParentMenuMaster;

@Repository
public class ParentMenuMasterDaoImpl extends AbstractGenericDao<ParentMenuMaster> implements ParentMenuMasterDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ParentMenuMaster> getAllParentMenuList(ParentMenuMaster parentMenuMaster) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT menu_name as strMenuName, strMenuNameDesc as strParticipantID, ");
			sql.append("parentmenu_id as strMenuId FROM participant_master_table");
			List<ParentMenuMaster> parentMenuList = this.jdbcTemplate.query(sql.toString(),
					new Object[] {},
					(RowMapper) new BeanPropertyRowMapper(ParentMenuMaster.class));
			
			if (parentMenuList !=null && parentMenuList.size() > 0) 
			{
				return parentMenuList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
}
