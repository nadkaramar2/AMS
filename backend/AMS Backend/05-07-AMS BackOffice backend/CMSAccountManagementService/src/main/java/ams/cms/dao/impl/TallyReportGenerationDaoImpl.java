package ams.cms.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.TallyReportGenerationDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.TallyReportGeneration;

@Repository
public class TallyReportGenerationDaoImpl extends AbstractGenericDao<TallyReportGeneration> implements TallyReportGenerationDao {

	private AMSLogger amsLogger = AMSLogger.getInstance(TallyReportGenerationDaoImpl.class);
	
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public TallyReportGeneration tallyReportGeneration(TallyReportGeneration tallyReportGeneration) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT tca.time_of_generation as timeOfGeneration, tca.control_account_balance as controlAccountBalance, ");
			queryBuilder.append("tca.pool_account_blance as poolAccountBlance, tca.account_type_total_balance as accountTypeTotalBalance, ");
			queryBuilder.append("tca.gl_account_type_total_Balance as glAccountTypeTotalBalance, tca.date_of_generation as dateOfGeneration ");
			queryBuilder.append("from tally_control_account as tca ");
			queryBuilder.append(" where tca.date_of_generation = '"+ tallyReportGeneration.getDateOfGeneration()+"' " );
		
			
			List<TallyReportGeneration> accountCretion  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<TallyReportGeneration>(TallyReportGeneration.class),
			     new Object[]  { 
			    		
			    		});
			if (accountCretion!=null && accountCretion.size() > 0) 
			{
				return accountCretion.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	

}
