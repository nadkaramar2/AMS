package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MerchantCategoryCodeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.model.ParticipantWiseWalletMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class MerchantCategoryCodeMasterDaoImpl extends AbstractGenericDao<MerchantCategoryCodeMaster> implements MerchantCategoryCodeMasterDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings({ "deprecation", "unchecked", "rawtypes" })
	@Override
	public List<MerchantCategoryCodeMaster> getSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster) 
	{
		try 
		{
			List<MerchantCategoryCodeMaster> merchantCategoryCodeMasters = this.jdbcTemplate.query(
					"SELECT pwwm.mcc_code AS strMccCode, mccm.mcc_desc AS strMccCodeDesc "
					+ "FROM participant_wise_wallet_master pwwm "
					+ "INNER JOIN merchant_category_code_master mccm "
					+ "ON pwwm.mcc_code = mccm.mcc_code WHERE pwwm.participant_id= ?",
					new Object[] { merchantCategoryCodeMaster.getStrParticipantID() },
					(RowMapper) new BeanPropertyRowMapper(MerchantCategoryCodeMaster.class));
			
			return merchantCategoryCodeMasters;
		}
		catch (Exception e) {
		}
		return null;
	}
	
	@SuppressWarnings({ "deprecation", "unchecked", "rawtypes" })
	@Override
	public List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster) 
	{
		try 
		{
			List<MerchantCategoryCodeMaster> merchantCategoryCodeMasters = this.jdbcTemplate.query(
					"SELECT mcc_code AS strMccCode, mcc_desc AS strMccCodeDesc "
					+ "FROM merchant_category_code_master AS mc WHERE "
					+ "NOT EXISTS ( SELECT pwm.mcc_code FROM participant_wise_wallet_master AS "
					+ "pwm WHERE pwm.mcc_code = mc.mcc_code AND pwm.participant_id = ?)",
					new Object[] { merchantCategoryCodeMaster.getStrParticipantID() },
					(RowMapper) new BeanPropertyRowMapper(MerchantCategoryCodeMaster.class));
			
			return merchantCategoryCodeMasters;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster,long pageno, long rwcount) {
		try 
		{
			List<MerchantCategoryCodeMaster> merchantCategoryCodeMasters = this.jdbcTemplate.query(
					"SELECT mcc_code AS strMccCode, mcc_desc AS strMccCodeDesc "
					+ "FROM merchant_category_code_master AS mc WHERE "
					+ "NOT EXISTS ( SELECT pwm.mcc_code FROM participant_wise_wallet_master AS "
					+ "pwm WHERE pwm.mcc_code = mc.mcc_code AND pwm.participant_id = ?) order by mc.mcc_code desc LIMIT "+pageno+" OFFSET "+rwcount+"",
					new Object[] { merchantCategoryCodeMaster.getStrParticipantID() },
					(RowMapper) new BeanPropertyRowMapper(MerchantCategoryCodeMaster.class));
			
			return merchantCategoryCodeMasters;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<MerchantCategoryCodeMaster> getSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster,long pageno, long rwcount) {
		try 
		{
			List<MerchantCategoryCodeMaster> merchantCategoryCodeMasters = this.jdbcTemplate.query(
					"SELECT pwwm.mcc_code AS strMccCode, mccm.mcc_desc AS strMccCodeDesc "
					+ "FROM participant_wise_wallet_master pwwm "
					+ "INNER JOIN merchant_category_code_master mccm "
					+ "ON pwwm.mcc_code = mccm.mcc_code WHERE pwwm.participant_id= ? order by pwwm.mcc_code desc LIMIT "+pageno+", "+rwcount+"",
					new Object[] { merchantCategoryCodeMaster.getStrParticipantID() },
					(RowMapper) new BeanPropertyRowMapper(MerchantCategoryCodeMaster.class));
			
			return merchantCategoryCodeMasters;
		}
		catch (Exception e) {
			
		}
		return null;
	}

	@Override
	public boolean alreadyExists(MerchantCategoryCodeMaster merchantCategoryCodeMaster) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT count(*) FROM merchant_category_code_master WHERE mcc_code = ?;");
			int basecountryExists = this.jdbcTemplate.queryForObject(
					sql.toString(),
					Integer.class,
					new Object[]
					{
							merchantCategoryCodeMaster.getStrMccCode()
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
	public ProcessWebResponse getUnSelectedallMccSearch(String keyword, String pageno, int rwcount) 
	{	
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM merchant_category_code_master atm WHERE ");
			sqlQuery.append("atm.mcc_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mcc_desc LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			sqlQuery.append("atm.id AS strID,atm.mcc_code AS strMccCode , atm.mcc_desc AS strMccCodeDesc ");		
			sqlQuery.append("FROM merchant_category_code_master atm WHERE ");
			sqlQuery.append("atm.mcc_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mcc_desc LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("order by atm.mcc_code desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		 
			System.out.println(sqlQuery.toString());
		    List<MerchantCategoryCodeMaster> mccDataList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<MerchantCategoryCodeMaster>(MerchantCategoryCodeMaster.class),
			new Object[] {});
		    if (mccDataList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setMccListData(mccDataList);
					processResponse.setTotalElementsSize(mccDataList.get(0).getStrTotalCount());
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
