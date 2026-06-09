package ams.cms.dao.impl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ParticipantMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ParticipantMaster;
import ams.cms.model.ParticipantWiseWalletMaster;
import ams.cms.model.UserMaster;

@Repository
public class ParticipantMasterDaoImpl extends AbstractGenericDao<ParticipantMaster> implements ParticipantMasterDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ParticipantMaster> getAllParticipantList(ParticipantMaster participantMaster) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT participant_name as strParticipantName, participant_id as strParticipantID FROM participant_master_table");
			List<ParticipantMaster> participantList = this.jdbcTemplate.query(sql.toString(),
					new Object[] {},
					(RowMapper) new BeanPropertyRowMapper(ParticipantMaster.class));
			
			if (participantList !=null && participantList.size() > 0) 
			{
				return participantList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public int isAlreasyExists(ParticipantMaster participantMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(participant_name) AS strParticipantName from participant_master_table WHERE participant_name = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							participantMaster.getStrParticipantName()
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
}
