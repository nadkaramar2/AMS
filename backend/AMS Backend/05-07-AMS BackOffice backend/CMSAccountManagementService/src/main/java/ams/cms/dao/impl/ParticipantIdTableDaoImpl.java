package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ParticipantIdTableDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ParticipantIdTable;

@Repository
public class ParticipantIdTableDaoImpl extends AbstractGenericDao<ParticipantIdTable> implements ParticipantIdTableDao
{
	@Autowired
	JdbcTemplate jdbcCMSTemplate;

	@Override
	public List<ParticipantIdTable> getTransactionIdList(String year, String julianDate) 
	{
		StringBuilder selectSb = new StringBuilder("SELECT id AS strID, year AS strYear, julian_date AS strJulianDate, participant_id AS strParticipantId ");
		selectSb.append("from participant_id_table where year = ? AND julian_date = ? ORDER BY id DESC ");
		
		List<ParticipantIdTable> getTransactionIdTableList = jdbcCMSTemplate.query(selectSb.toString(), new BeanPropertyRowMapper<ParticipantIdTable>(ParticipantIdTable.class), new Object[] 
				{
					year, 
					julianDate
				});
        return getTransactionIdTableList;
	}

	@Override
	public int updateTransactionIdDetails(ParticipantIdTable participantIdTable) 
	{
		String updateQuery = "UPDATE participant_id_table SET participant_id = ?, created_date = ? WHERE year = ? and julian_date = ?";
		int count = jdbcCMSTemplate.update(updateQuery,
				new Object[]
				{
					participantIdTable.getStrParticipantId(),
					participantIdTable.getStrCreatedDate(),
					participantIdTable.getStrYear(), 
					participantIdTable.getStrJulianDate()
				});
		return count;
	}
}
