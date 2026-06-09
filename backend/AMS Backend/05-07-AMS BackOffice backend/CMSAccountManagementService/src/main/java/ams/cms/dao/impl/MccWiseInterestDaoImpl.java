package ams.cms.dao.impl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MccWiseInterestDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MccWiseInterestModel;
import ams.cms.util.ProcessWebResponse;

@Repository
public class MccWiseInterestDaoImpl extends AbstractGenericDao<MccWiseInterestModel> implements MccWiseInterestDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;

	@SuppressWarnings("unchecked")
	@Override
	public List<MccWiseInterestModel> getMccWiseInterest(MccWiseInterestModel mccWiseInterestModel) 
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			if (mccWiseInterestModel.getStrParticipantID()!=null && mccWiseInterestModel.getStrParticipantID().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantID", mccWiseInterestModel.getStrParticipantID()));
			}
			if (mccWiseInterestModel.getStrAccountType()!=null && mccWiseInterestModel.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", mccWiseInterestModel.getStrAccountType()));
			}
			
			List<MccWiseInterestModel> listData = (List<MccWiseInterestModel>) criteria.list();
			return listData;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	//Added by Pankaj P for validate values - Start
	@SuppressWarnings("unchecked")
	@Override
	public Boolean validateMccWiseInterst(MccWiseInterestModel mccWiseInterestModel) {
		
		try {	
			String sql = "SELECT COUNT(mcc_code) FROM mcc_wise_interest "
					+ "where account_type = ? "
					+ "AND mcc_code = ?";

			String validateCount = this.jdbcTemplate.queryForObject(sql, String.class,
					new Object[]
					{
						mccWiseInterestModel.getStrAccountType(),
						mccWiseInterestModel.getStrMccCode()
					}
			);
			if(Integer.valueOf(validateCount) > 0)
			{
				return true;
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}
	//Added by Pankaj P for validate values - End
	
	
	//Added by Abhishek T for view Mcc_wise_interest table-start
	@Override
	public List<MccWiseInterestModel> getMccWiseInterestView(MccWiseInterestModel mccWiseInterestModel)
	{
		try 
		{
		   String statementQuery = "SELECT account_type As strAccountType,mcc_code AS strMccCode ,interest_rate AS strInterestRate,grace_period AS strGracePeriod,"
		    + "payment_received_within AS strPaymentReceivedWithinDays FROM mcc_wise_interest ORDER BY created_date DESC ";
			List<MccWiseInterestModel> merchantCategoryCodeMasters  = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<MccWiseInterestModel>(MccWiseInterestModel.class),
					new Object[]{}
			);
			return merchantCategoryCodeMasters ;
		}
	catch (Exception e) 
	{
		System.out.println("Exception in AccountTransactionlist::"+e);
		e.printStackTrace();
	}
	return null;
	}
	//Added by Abhishek T for view Mcc_wise_interest table-End
	
	@Override
	public String getGracePeriod(String mcc) {
	try 
	{
		String gracePeriod = this.jdbcTemplate.queryForObject("select grace_period from mcc_wise_interest"
				+ " where mcc_code = ?",
				new Object[] { mcc }, String.class);
		System.out.println("gracePeriod::" + gracePeriod);
		return gracePeriod;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return null;
	}
	
	
	@Override
	public ProcessWebResponse getMccWiseInterestViewPaginationData(MccWiseInterestModel mccWiseInterestModels,
			long pageno,long rwcount) {
		
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try 
			{	
				long pagn = 1;
				if (rwcount == 0) {
					rwcount = 10;
				}	
			//	pagn = (pageno * rwcount) - rwcount;
				
				String statementQuery = "SELECT account_type As strAccountType,mcc_code AS strMccCode ,interest_rate AS strInterestRate,grace_period AS strGracePeriod,"
					    + "payment_received_within AS strPaymentReceivedWithinDays FROM mcc_wise_interest order by id desc LIMIT "+pageno+" OFFSET "+rwcount+"";
						
				List<MccWiseInterestModel> merchantCategoryCodeMasters  = jdbcTemplate.query(statementQuery,
								new BeanPropertyRowMapper<MccWiseInterestModel>(MccWiseInterestModel.class),
								new Object[]{}
						);
						
				if (merchantCategoryCodeMasters.isEmpty())
				{
					processResponse.setMessage("Data Not Found");
				}
				else
				{
					processResponse.setMccWiseInterestModels(merchantCategoryCodeMasters);
					processResponse.setTotalElementsSize(Double.valueOf(merchantCategoryCodeMasters.size()));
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
	@Override
	public ProcessWebResponse getMcWiseInterestViewSearch(String keyword, String pageno, int offset) {
		
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM mcc_wise_interest atm WHERE ");
			sqlQuery.append("atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mcc_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.interest_rate LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.grace_period LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.payment_received_within LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.amount_due_percentage LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.late_payment_fees LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			
			sqlQuery.append(" atm.id AS strID , atm.participant_id AS participantId , atm.account_type AS strAccountType ,atm.mcc_code AS strMccCode , atm.interest_rate AS strInterestRate , atm.grace_period AS strGracePeriod ,  ");
			sqlQuery.append("atm.payment_received_within AS strPaymentReceivedWithinDays,atm.amount_due_percentage AS strAmountDuePercentage, ");
			sqlQuery.append("atm.late_payment_fees AS strLatePaymentFees , atm.created_by as strCreatedBy , atm.created_date AS strCreatedDate  ");
			
			sqlQuery.append("FROM mcc_wise_interest atm WHERE ");
			sqlQuery.append("atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mcc_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.interest_rate LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.grace_period LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.payment_received_within LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.amount_due_percentage LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.late_payment_fees LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("order by atm.created_date desc LIMIT "+pageno+" OFFSET "+offset+" ");
		   
			System.out.println(sqlQuery.toString());
		    List<MccWiseInterestModel> mccWiseInterestSearchList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<MccWiseInterestModel>(MccWiseInterestModel.class),
			new Object[] {});
		    if (mccWiseInterestSearchList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setMccWiseInterestModels(mccWiseInterestSearchList);
					processResponse.setTotalElementsSize(mccWiseInterestSearchList.get(0).getStrTotalCount());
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
