package ams.cms.dao.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.api.response.DashboardResponse;
import ams.cms.api.response.DashboardTallyResponse;
import ams.cms.api.response.InternalOperationTallyDTO;
import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.constants.TransactionType.TallyTables;
import ams.cms.dao.APIDataRecordDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.APIDataRecord;


@Repository
public class APIDataRecordDaoImpl extends AbstractGenericDao<APIDataRecord> implements APIDataRecordDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(APIDataRecordDaoImpl.class);
	
	@Autowired
	private	JdbcTemplate jdbcTemplate;
	
	@Override
	public APIDataRecord getAPIDataRecordBasedOnParam(APIDataRecord apiDataRecord) 
	{
		try 
		{
			boolean isCriteria = false;
			Criteria criteria = createEntityCriteria();
			if(apiDataRecord.getTranId() != null && apiDataRecord.getTranId().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("tranId", apiDataRecord.getTranId().trim()));
			   isCriteria = true;
			}
			
			if (isCriteria) 
			{
				APIDataRecord apiRecordIns = (APIDataRecord) criteria.uniqueResult();
				
				if (apiRecordIns != null && apiRecordIns.getId() > 0) 
				{
					return apiRecordIns;
				}
			}			
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}

		return null;
	}	

	@Override
	public List<InternalOperationTallyDTO> getTxnDataByTransactionId(String txnId) 
	{
		StringBuilder tallyQuery = new StringBuilder("");
		tallyQuery.append("SELECT ");
		tallyQuery.append("'"+TallyTables.ATM.getTallyTable()+"' AS tableName , ");
		tallyQuery.append("COALESCE(SUM(atm.transaction_amount) , 0) AS transactionAmount, ");
		tallyQuery.append("CAST(0.00 AS DECIMAL(10,2)) AS creditAmount, ");
		tallyQuery.append("CAST(0.00 AS DECIMAL(10,2)) AS debitAmount ");
		tallyQuery.append("FROM account_tran_master atm  ");
		tallyQuery.append("WHERE atm.txn_id = '"+txnId+"' AND atm.tran_type NOT IN ('TOT','TIN') ");
		
		tallyQuery.append("UNION ALL ");
		
		tallyQuery.append("SELECT '"+TallyTables.AST.getTallyTable()+"' AS tableName, ");
		tallyQuery.append("COALESCE(SUM(ast.transaction_amount) , 0) AS transactionAmount, ");
		tallyQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS creditAmount, ");
		tallyQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS debitAmount ");
		tallyQuery.append("FROM account_statement ast ");
		tallyQuery.append("WHERE ast.transaction_id = '"+txnId+"' ");
		
		tallyQuery.append("UNION ALL ");
		
		tallyQuery.append("SELECT ");
		tallyQuery.append("'"+TallyTables.GAST.getTallyTable()+"' AS tableName, ");
		tallyQuery.append("COALESCE(SUM(gas.amount) , 0) AS transactionAmount, ");
		tallyQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'CREDIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS creditAmount, ");
		tallyQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'DEBIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS debitAmount ");
		tallyQuery.append("FROM gl_account_statement gas ");
		tallyQuery.append("LEFT JOIN gl_account_type_master gatm ON gas.account_number = gatm.account_number ");
		tallyQuery.append("WHERE gatm.third_party_allow = 'Y' AND gas.tran_type NOT IN ('TOT','TIN') ");
		tallyQuery.append("AND gas.tran_id = '"+txnId+"' ");	

		List<InternalOperationTallyDTO> responseList = jdbcTemplate.query(tallyQuery.toString(), new BeanPropertyRowMapper<InternalOperationTallyDTO>(InternalOperationTallyDTO.class), new Object[] {});
		return responseList;
	}

	@Override
	public int updateApiDataRecord(APIDataRecord apiDataRecord) 
	{
		int count = 0;
		try 
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE api_data_record SET ");
			
			if (apiDataRecord.getTranRespCode() != null && apiDataRecord.getTranRespCode().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tran_resp_code = ").append("?");
				objectList.add(apiDataRecord.getTranRespCode().trim());
			}
			if (apiDataRecord.getStatus() != null && apiDataRecord.getStatus().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("status = ").append("?");
				objectList.add(apiDataRecord.getStatus().trim());
			}
			if (apiDataRecord.getAgentParkedAmount() != null && apiDataRecord.getAgentParkedAmount().compareTo(BigDecimal.ZERO) > 0) 
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("agent_parked_amount = ").append("?");
				objectList.add(apiDataRecord.getAgentParkedAmount());
			}
			if (apiDataRecord.getFeeAmount() != null && apiDataRecord.getFeeAmount().compareTo(BigDecimal.ZERO) > 0) 
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("fee_amount = ").append("?");
				objectList.add(apiDataRecord.getFeeAmount());
			}
			if (apiDataRecord.getVatAmount() != null && apiDataRecord.getVatAmount().compareTo(BigDecimal.ZERO) > 0) 
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("vat_amount = ").append("?");
				objectList.add(apiDataRecord.getVatAmount());
			}
			if (apiDataRecord.getTotalAmount() != null && apiDataRecord.getTotalAmount().compareTo(BigDecimal.ZERO) > 0) 
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_amount = ").append("?");
				objectList.add(apiDataRecord.getTotalAmount());
			}
			if (apiDataRecord.getTranAmount() != null && apiDataRecord.getTranAmount().compareTo(BigDecimal.ZERO) > 0) 
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tran_amount = ").append("?");
				objectList.add(apiDataRecord.getTranAmount());
			}
			if (apiDataRecord.getLevyAmount() != null && apiDataRecord.getLevyAmount().compareTo(BigDecimal.ZERO) > 0) 
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("levy_amount = ").append("?");
				objectList.add(apiDataRecord.getLevyAmount());
			}
			
			queryBuilder.append(" WHERE tran_id = ").append("?");
			objectList.add(apiDataRecord.getTranId());
			Object[] object = objectList.toArray();
			
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;			
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}

	@Override
	public List<TransactionTallyDTO> getTxnTallyList() 
	{
		return null;
	}

	@Override
	public DashboardTallyResponse getTallyStatusDataByDate(DashboardRequest dashboardRequest) {
		
		try
		{
			StringBuilder tallyQuery = new StringBuilder("");
			tallyQuery.append("SELECT ");
			tallyQuery.append("COUNT(adr.tran_id) AS transactionCount,");
			tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'Tallied' THEN 1 ELSE 0 END),0) AS talliedCount, ");
			tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'Untallied' THEN 1 ELSE 0 END),0) AS UntalliedCount, ");
			tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'UntalliedA' THEN 1 ELSE 0 END),0) AS UntalliedACount, ");
			tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'UntalliedT' THEN 1 ELSE 0 END),0) AS UntalliedTCount, ");
			tallyQuery.append("COALESCE(SUM(CASE WHEN adr.tran_resp_code = '00' THEN 1 ELSE 0 END),0) AS successCount, ");
			tallyQuery.append("COALESCE(SUM(CASE WHEN adr.tran_resp_code <> '00' THEN 1 ELSE 0 END),0) AS declinedCount ");
			tallyQuery.append("FROM api_data_record adr ");
			
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				tallyQuery.append("WHERE adr.date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				tallyQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
		
			List<DashboardTallyResponse> query = jdbcTemplate.query(
					tallyQuery.toString(),
			 new BeanPropertyRowMapper<DashboardTallyResponse>(DashboardTallyResponse.class), new Object[]
			  {});
			return query.get(0);
			}
			catch (Exception e) 
			{
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
		return null;
	}

	@Override
	public List<Map<String,Object>> getTallyStatusDataByDateForGraph(DashboardRequest dashboardRequest) {
		StringBuilder tallyQuery = new StringBuilder("");
		tallyQuery.append("SELECT ");
		tallyQuery.append("COUNT(adr.tran_id) AS transactionCount, ");
		tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'Tallied' THEN 1 ELSE 0 END),0) AS talliedCount, ");
		tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'Untallied' THEN 1 ELSE 0 END),0) AS untalliedCount, ");
		tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'UntalliedA' THEN 1 ELSE 0 END),0) AS untalliedACount, ");
		tallyQuery.append("COALESCE(SUM(CASE WHEN adr.`status` = 'UntalliedT' THEN 1 ELSE 0 END),0) AS untalliedTCount, ");
		tallyQuery.append("COALESCE(SUM(CASE WHEN adr.tran_resp_code = '00' THEN 1 ELSE 0 END),0) AS successCount, ");
		tallyQuery.append("COALESCE(SUM(CASE WHEN adr.tran_resp_code <> '00' THEN 1 ELSE 0 END),0) AS declinedCount ");
		tallyQuery.append("FROM api_data_record adr ");
		
		if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
				&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
		{
			tallyQuery.append("WHERE adr.date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
			tallyQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
		}
		List<Map<String,Object>> queryForList = jdbcTemplate.queryForList(tallyQuery.toString());
		return queryForList;
	}
}
