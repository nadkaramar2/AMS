package ams.cms.dao.impl;


import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ChannelsDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.Channels;
import ams.cms.util.ProcessWebResponse;

@Repository
public class ChannelsDaoImpl extends AbstractGenericDao<Channels> implements ChannelsDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Channels> getChannelsList(Channels channels)
	{
		try
		{
			Criteria criteria = createEntityCriteria();			
			if (channels.getStrParticipantId()!=null && channels.getStrParticipantId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantId", channels.getStrParticipantId()));
			}			
			List<Channels> channList = (List<Channels>) criteria.list();
			return channList;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public Boolean isAlreadyExists(Channels channels) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT count(*) FROM channels WHERE channel_code = ?;");
			int basecountryExists = this.jdbcTemplate.queryForObject(
					sql.toString(),
					Integer.class,
					new Object[]
					{
							channels.getChannelCode()
					}
				);
			if(basecountryExists > 0)
			{
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public ProcessWebResponse getChannelSearchList(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM channels AS ch ");
			sqlQuery.append("WHERE ch.channel_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR ch.channel_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR ch.channel_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR ch.channel_description LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			sqlQuery.append("ch.channel_id  AS strChannelId,ch.channel_code AS channelCode, ");
			sqlQuery.append("ch.channel_type AS strChannelType,ch.channel_description AS strChannelDescription ");
			sqlQuery.append("FROM channels AS ch ");
			sqlQuery.append("WHERE ch.channel_id LIKE  '%").append(keyword).append("%' ");
			sqlQuery.append("OR ch.channel_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR ch.channel_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR ch.channel_description LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("order by ch.channel_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<Channels> channelSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<Channels>(Channels.class),
			new Object[] {});
		    if (channelSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setChannelSearchlist(channelSearchlist);
					processResponse.setTotalElementsSize(channelSearchlist.get(0).getStrTotalCount());
					return processResponse;
				}
			}
			catch (Exception e)
			{
				processResponse.setMessage("Internal Server Error");
				e.printStackTrace();
			}
		return processResponse;
	}

	/*
	@Override
	public boolean IsGLAccTypeAlreadyExistOnchnnel(Channels channels) {
		try
		{
			String sql = "SELECT COUNT(*) FROM channels AS ch WHERE ch.gl_accountType= '"+channels.getGlAccountType()+"' AND ch.gl_accountNumber='"+channels.getGlAccountNumber()+"'";
	
			int count = jdbcTemplate.queryForObject(sql, Integer.class,
					new Object[] {  });
			
			if (count > 0)
			{
				return true;
			}
			else 
			{
				return false;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return false;
	}
	
	*/
}
