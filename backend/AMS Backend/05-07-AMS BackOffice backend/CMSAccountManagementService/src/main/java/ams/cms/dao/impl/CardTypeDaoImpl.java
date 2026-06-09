package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.CardTypeDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.CardTypeResponse;

@Repository
public class CardTypeDaoImpl extends AbstractGenericDao<CardTypeResponse> implements CardTypeDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@SuppressWarnings("unchecked")
	@Override
	public List<CardTypeResponse> geCardTypeBasedOnParticipantId(CardTypeResponse cardTypeModel) 
	{
		try 
		{
			
			StringBuilder sqlQuery = new StringBuilder("SELECT cct.participant_id as strParticipantID,cct.card_type as strCardType,cct.description as strdescription FROM cfg_card_type as cct WHERE participant_id=? "); 
			List<CardTypeResponse> viewCardTypelist = this.jdbcTemplate.query(sqlQuery.toString(),
					new BeanPropertyRowMapper<CardTypeResponse>(CardTypeResponse.class),
					new Object[] 
					{
							cardTypeModel.getStrParticipantID()
					});
			return viewCardTypelist;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

}




