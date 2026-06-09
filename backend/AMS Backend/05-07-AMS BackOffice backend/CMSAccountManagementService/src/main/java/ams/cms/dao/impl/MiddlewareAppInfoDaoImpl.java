package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MiddlewareAppInfoDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MiddlewareAppInfo;

@Repository
public class MiddlewareAppInfoDaoImpl extends AbstractGenericDao< MiddlewareAppInfo> implements MiddlewareAppInfoDao 
{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public int isAlreasyExists(MiddlewareAppInfo middlewareAppInfo) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(audit_id) AS strAudit from middleware_app_info WHERE audit_id = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							middlewareAppInfo.getStrAuditId()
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
	public List<MiddlewareAppInfo> getAllMiddleWareList() {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT participant_id as strParticipantId, audit_id as strAuditId, app_id as strAppId, channel_code as strChannelCode, initial_value as strInitialValue FROM middleware_app_info");
			List<MiddlewareAppInfo> middlewareAppInfoList = this.jdbcTemplate.query(sql.toString(),
					new Object[] {},
					(RowMapper) new BeanPropertyRowMapper(MiddlewareAppInfo.class));
			
			if (middlewareAppInfoList !=null && middlewareAppInfoList.size() > 0) 
			{
				return middlewareAppInfoList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

}
