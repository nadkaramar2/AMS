package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.RoleMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.RoleMaster;

@Repository
public class RoleMasterDaoImpl extends AbstractGenericDao<RoleMaster> implements RoleMasterDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<RoleMaster> getAllRoles(RoleMaster roleMaster) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT role_name as strRoleName, role_id as strRoleId FROM role_master where participant_id = ? ");
			List<RoleMaster> roleMasterList = this.jdbcTemplate.query(sql.toString(),
					new Object[] {
							roleMaster.getStrParticipantId()
					},
					(RowMapper) new BeanPropertyRowMapper(RoleMaster.class));
			
			if (roleMasterList !=null && roleMasterList.size() > 0) 
			{
				return roleMasterList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public String userRoleId(RoleMaster roleMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT role_id as strRoleId ");
			queryBuilder.append("FROM role_master WHERE participant_id = ? and role_name = ? ");
			
			String userRoleId = jdbcTemplate.queryForObject(queryBuilder.toString(),
					String.class, new Object[] {
							roleMaster.getStrParticipantId(),
							roleMaster.getStrRoleName()
					});
			if(userRoleId != null && userRoleId.length() > 0)
			{
				return userRoleId;
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	@Override
	public int isAlreasyExists(RoleMaster roleMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(role_id) AS strParticipantName from role_master WHERE role_id = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							roleMaster.getStrRoleId()
					});
			if(Count > 0)
			{
				return Count;
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		return 0;
	}

	@Override
	public List<RoleMaster> getAllRolesPagination(RoleMaster roleMaster) {
		try 
		{
//			SELECT role_name as strRoleName, role_id as strRoleId 
//			FROM participant_master_table pmt
//			INNER JOIN 
//			role_master rm ON pmt.participant_name = rm.participant_id
//			where pmt.participant_id = 'MON232070000001'
			StringBuilder sql = new StringBuilder("SELECT role_name as strRoleName, role_id as strRoleId ");
					sql.append("FROM participant_master_table pmt ");
					sql.append("INNER JOIN ");
					sql.append("role_master rm ON pmt.participant_name = rm.participant_id ");
					sql.append("WHERE pmt.participant_id = ?");
			List<RoleMaster> roleMasterList = this.jdbcTemplate.query(sql.toString(),
					new Object[] {
							roleMaster.getStrParticipantId()
					},
					(RowMapper) new BeanPropertyRowMapper(RoleMaster.class));
			
			if (roleMasterList !=null && roleMasterList.size() > 0) 
			{
				return roleMasterList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
}
