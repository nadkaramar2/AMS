package ams.cms.api.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.ThirdPartyBankAppInfoDao;
import ams.cms.api.model.ThirdPartyBankAppInfo;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;

@Repository
public class ThirdPartyBankAppInfoDaoImpl extends AbstractGenericDao<ThirdPartyBankAppInfo> implements ThirdPartyBankAppInfoDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ThirdPartyBankAppInfoDaoImpl.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@SuppressWarnings("unchecked")
	@Override
	public ThirdPartyBankAppInfo getThirdPartyBankAppInfoBasedOnParticipant(ThirdPartyBankAppInfo thirdPartyBankAppInfo) 
	{
		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if (thirdPartyBankAppInfo.getStrParticipantId()!=null && thirdPartyBankAppInfo.getStrParticipantId().trim().length() > 0)
			{
				isCriteriaExist = true;
				criteria.add(Restrictions.eq("strParticipantId", thirdPartyBankAppInfo.getStrParticipantId().trim()));
			}
			
			if (isCriteriaExist)
			{
				List<ThirdPartyBankAppInfo> listData = (List<ThirdPartyBankAppInfo>) criteria.list();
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
	public int updateThirdPartyBankAppInfo(ThirdPartyBankAppInfo thirdPartyBankAppInfo) 
	{
		try 
		{
			StringBuilder updateSbQuery = new StringBuilder("UPDATE third_party_bank_app_info AS tpbai ");
			updateSbQuery.append("SET tpbai.last_audit_ser_no = '"+thirdPartyBankAppInfo.getLastAuditSerNo().trim()+"' ");
			updateSbQuery.append(", tpbai.audit_id = '"+thirdPartyBankAppInfo.getAuditId().trim()+"' ");
			
			if (thirdPartyBankAppInfo.getYear() != null && thirdPartyBankAppInfo.getYear().trim().length() > 0)
			{
				updateSbQuery.append(", tpbai.year = '"+thirdPartyBankAppInfo.getYear().trim()+"' ");
			}
			if (thirdPartyBankAppInfo.getJulianDate() != null && thirdPartyBankAppInfo.getJulianDate().trim().length() > 0)
			{
				updateSbQuery.append(", tpbai.julian_date='"+thirdPartyBankAppInfo.getJulianDate().trim()+"' ");
			}
			
			updateSbQuery.append("WHERE tpbai.participant_id = '"+thirdPartyBankAppInfo.getStrParticipantId().trim()+"'");
			
			return this.jdbcTemplate.update(updateSbQuery.toString(), new Object[] {});
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

}
