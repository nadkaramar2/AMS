package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import ams.cms.dao.ControlAccountTallyDetailsDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.AccountCreation;
import ams.cms.model.ControlAccountTallyDetails;

@Repository
public class ControlAccountTallyDetailsDaoImpl extends AbstractGenericDao<ControlAccountTallyDetails> implements ControlAccountTallyDetailsDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<ControlAccountTallyDetails> controlAccountTallyDetailsList(
			ControlAccountTallyDetails controlAccountTallyDetails) {
		List<ControlAccountTallyDetails> accountTallyDetailsList = new ArrayList<>();
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT caatd.date_of_generation AS dateOfGeneration, caatd.time_of_generation AS timeOfGeneration , ");
			queryBuilder.append("caatd.control_account_balance AS controlAccountBalance, caatd.pool_account_balance AS poolAccountBalance , ");
			queryBuilder.append("caatd.account_type AS accountType, caatd.account_type_balance AS accountTypeBalance , ");
			queryBuilder.append(" caatd.third_party_allow AS thirdPartyAllow FROM control_account_tally_details AS caatd");
			queryBuilder.append(" WHERE caatd.date_of_generation = '"+controlAccountTallyDetails.getDate()+" 00:00:00' ");
			
			List<ControlAccountTallyDetails> accountTallyDetails  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<ControlAccountTallyDetails>(ControlAccountTallyDetails.class),
				 new Object[]  { 
						
						});
			accountTallyDetailsList = accountTallyDetails;
			return accountTallyDetails;
		} 
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		
		return accountTallyDetailsList;		
	}

}
