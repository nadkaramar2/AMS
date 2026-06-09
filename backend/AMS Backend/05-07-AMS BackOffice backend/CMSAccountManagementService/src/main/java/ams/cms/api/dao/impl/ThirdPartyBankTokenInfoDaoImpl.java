package ams.cms.api.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.ThirdPartyBankTokenInfoDao;
import ams.cms.api.model.ThirdPartyBankTokenInfo;
import ams.cms.api.utitlity.Utils;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;

@Repository
public class ThirdPartyBankTokenInfoDaoImpl extends AbstractGenericDao<ThirdPartyBankTokenInfo> implements ThirdPartyBankTokenInfoDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ThirdPartyBankAppInfoDaoImpl.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings("unchecked")
	@Override
	public ThirdPartyBankTokenInfo getThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo) 
	{

		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if (thirdPartyBankTokenInfo.getStrParticipantId()!=null && thirdPartyBankTokenInfo.getStrParticipantId().trim().length() > 0)
			{
				isCriteriaExist = true;
				criteria.add(Restrictions.eq("strParticipantId", thirdPartyBankTokenInfo.getStrParticipantId().trim()));
			}
			
			if (isCriteriaExist)
			{
				List<ThirdPartyBankTokenInfo> listData = (List<ThirdPartyBankTokenInfo>) criteria.list();
				if (listData != null && listData.size() > 0) 
				{
					return listData.get(0);
				}
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	
	}

	@Override
	public int updateThirdPartyBankTokenInfo(ThirdPartyBankTokenInfo thirdPartyBankTokenInfo) 
	{
		try 
		{
			StringBuilder updateSbQuery = new StringBuilder("UPDATE third_party_bank_token_info AS tpbti ");
			updateSbQuery.append("SET tpbti.token_type = '"+thirdPartyBankTokenInfo.getTokenType().trim()+"' ");
			updateSbQuery.append(", tpbti.expires_in = '"+thirdPartyBankTokenInfo.getExpiresIn().trim()+"' ");			
			updateSbQuery.append(", tpbti.ext_expires_in = '"+thirdPartyBankTokenInfo.getExtExpiresIn().trim()+"' ");			
			updateSbQuery.append(", tpbti.expires_on='"+thirdPartyBankTokenInfo.getExpiresOn().trim()+"' ");
			updateSbQuery.append(", tpbti.not_before='"+thirdPartyBankTokenInfo.getNotBefore().trim()+"' ");
			updateSbQuery.append(", tpbti.resource='"+thirdPartyBankTokenInfo.getResource().trim()+"' ");
			updateSbQuery.append(", tpbti.access_token='"+thirdPartyBankTokenInfo.getAccessToken().trim()+"' ");
			updateSbQuery.append(", tpbti.created_date= ? ");
			//updateSbQuery.append(", tpbti.created_date='"+Utils.getCurrentDate()+"' ");
			
			updateSbQuery.append("WHERE tpbti.participant_id = '"+thirdPartyBankTokenInfo.getStrParticipantId().trim()+"'");
			
			amsLogger.writeInfoLog("Inside updateThirdPartyBankTokenInfo updateSbQuery::"+updateSbQuery);
			
			return this.jdbcTemplate.update(updateSbQuery.toString(), new Object[] 
			{
					Utils.getCurrentDate()
			});		
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
}
