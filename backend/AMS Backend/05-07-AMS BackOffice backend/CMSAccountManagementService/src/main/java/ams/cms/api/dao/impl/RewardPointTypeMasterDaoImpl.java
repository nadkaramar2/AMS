package ams.cms.api.dao.impl;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.RewardPointTypeMasterDao;
import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.util.ProcessWebResponse;

@Repository
public class RewardPointTypeMasterDaoImpl extends AbstractGenericDao<RewardPointTypeMaster> implements RewardPointTypeMasterDao
{
	
	@Autowired
	private	JdbcTemplate jdbcTemplate;

	@Override
	public RewardPointTypeMaster getRewardPointTypeMasterByPointType(RewardPointTypeMaster rewardPointTypeMaster) {
		try 
		{
			StringBuilder querySb = new StringBuilder();
			querySb.append("SELECT rptm.id AS id , rptm.points_type AS pointsType , rptm.points_descr AS pointsDescr ");
			querySb.append("FROM reward_points_type_master AS rptm ");
			querySb.append("WHERE rptm.points_type = '"+rewardPointTypeMaster.getPointsType()+"'");
			
			List<RewardPointTypeMaster> rewardPointObj = jdbcTemplate.query(querySb.toString(),
					new BeanPropertyRowMapper<RewardPointTypeMaster>(RewardPointTypeMaster.class), new Object[] {});
			if (rewardPointObj!=null && rewardPointObj.size() > 0) 
			{
				return rewardPointObj.get(0);
			}
		}
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	
	@Override
	public int updateCashbackType(RewardPointTypeMaster rewardPointTypeMaster) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE reward_points_type_master SET points_descr = ? WHERE points_type = ? ",
					new Object[] 
					{ 	
						rewardPointTypeMaster.getPointsDescr(),
						rewardPointTypeMaster.getPointsType()
						
					});
			return count;
		}
		catch (Exception e) 
		{
			//amsLogger.writeInfoLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}


	@Override
	public ProcessWebResponse getRewardPointSearchList(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM reward_points_type_master AS rptm ");
			sqlQuery.append("WHERE rptm.points_type LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR rptm.points_descr LIKE '").append(keyword).append("%') AS strTotalCount, ");
			sqlQuery.append("rptm.points_type as pointsType,rptm.points_descr as pointsDescr,rptm.created_date as createdDate, ");
			sqlQuery.append("rptm.created_by as createdBy FROM  reward_points_type_master AS rptm");
			sqlQuery.append("WHERE rptm.points_type LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR rptm.points_descr LIKE '").append(keyword).append("%'");
			sqlQuery.append("order by rptm.points_type desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<RewardPointTypeMaster> rewardPointSearchList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<RewardPointTypeMaster>(RewardPointTypeMaster.class),
			new Object[] {});
		    if (rewardPointSearchList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
				    processResponse.setRewardPointSearchList(rewardPointSearchList);
					processResponse.setTotalElementsSize(rewardPointSearchList.get(0).getTotalCount().doubleValue());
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



}
