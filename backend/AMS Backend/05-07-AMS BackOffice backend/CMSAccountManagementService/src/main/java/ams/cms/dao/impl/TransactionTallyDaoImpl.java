package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.constants.TransactionType.TallyTables;
import ams.cms.dao.TransactionTallyDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.APIDataRecord;
import ams.cms.util.ProcessWebResponse;

@Repository
public class TransactionTallyDaoImpl extends AbstractGenericDao<APIDataRecord> implements TransactionTallyDao
{

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<APIDataRecord> getApiDataRecordList(APIDataRecord apiDataRecord) 
	{
	  try
	  {
		StringBuilder queryBuilder = new StringBuilder("SELECT adr.date AS date, adr.tran_id AS tranId, adr.tran_code AS tranCode, ");
		queryBuilder.append("adr.montra_tran_id AS montraTranId,adr.tran_amount AS tranAmount,adr.fee_amount AS feeAmount, ");
		queryBuilder.append("adr.vat_amount AS vatAmount,adr.levy_amount AS levyAmount, adr.msc_fee_amount AS mscFeeAmount, ");
		queryBuilder.append("adr.msc_vat_amount AS mscVatAmount,adr.convenience_fee_amount AS convenienceFeeAmount,");
		queryBuilder.append("adr.convenience_vat_amount AS convenienceVatAmount,adr.total_amount AS totalAmount, ");
		queryBuilder.append("adr.recipient_account AS recipientAccount,adr.sender_account AS senderAccount, adr.`status` AS status, ");
		queryBuilder.append("adr.tran_resp_code AS tranRespCode,adr.transfer_in_amount AS transferInAmount, ");
		queryBuilder.append("adr.transfer_out_amount AS transferOutAmount,adr.is_two_leg_txn AS isTwoLegTxn, ");
		queryBuilder.append("adr.agent_parked_amount AS agentParkedAmount FROM api_data_record AS adr ");
		queryBuilder.append("Where  adr.tran_id = '"+apiDataRecord.getTranId()+"' ");
		queryBuilder.append("OR adr.tran_code = '"+apiDataRecord.getTranCode()+"' ");
		queryBuilder.append("OR adr.`status` = '"+apiDataRecord.getStatus()+"' ");
		queryBuilder.append("OR adr.date BETWEEN '"+apiDataRecord.getFromDate()+" 00:00:00' AND '"+apiDataRecord.getToDate()+" 23:59:59'");
		//queryBuilder.append(");
		
		System.out.println("check query:"+queryBuilder);
		List<APIDataRecord> getApiRecordList = jdbcTemplate.query(queryBuilder.toString(),
		new BeanPropertyRowMapper<APIDataRecord>(APIDataRecord.class), new Object[] {});
		 return getApiRecordList;
	}
	catch (Exception e) 
	{
		e.printStackTrace();
	}
	return null;
	}

	@Override
	public ProcessWebResponse getApiRecordPaginationData(APIDataRecord apiDataRecord, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		{
		//	StringBuilder  queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM api_data_record) AS strTotalCount, ");
			StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM api_data_record AS adr ");

			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode())
				&& "ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
				&& (apiDataRecord.getStatus() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && !apiDataRecord.getStatus().isEmpty())
				&& (apiDataRecord.getTranId() == null || apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("//pagination 1 ");
				queryBuilder.append("Where adr.`status`= '"+apiDataRecord.getStatus()+"' ");
				queryBuilder.append("AND adr.date BETWEEN '"+apiDataRecord.getFromDate()+" 00:00:00' AND '"+apiDataRecord.getToDate()+" 23:59:59'");
			}
			
			queryBuilder.append(") AS strTotalCount , ");
			
			queryBuilder.append("adr.date AS date, adr.tran_id AS tranId, adr.tran_code AS tranCode, ");
			queryBuilder.append("adr.montra_tran_id AS montraTranId,adr.tran_amount AS tranAmount,adr.fee_amount AS feeAmount, ");
			queryBuilder.append("adr.vat_amount AS vatAmount,adr.levy_amount AS levyAmount, adr.msc_fee_amount AS mscFeeAmount, ");
			queryBuilder.append("adr.msc_vat_amount AS mscVatAmount,adr.convenience_fee_amount AS convenienceFeeAmount,");
			queryBuilder.append("adr.convenience_vat_amount AS convenienceVatAmount,adr.total_amount AS totalAmount, ");
			queryBuilder.append("adr.recipient_account AS recipientAccount,adr.sender_account AS senderAccount, adr.`status` AS status, ");
			queryBuilder.append("adr.tran_resp_code AS tranRespCode,adr.transfer_in_amount AS transferInAmount, ");
			queryBuilder.append("adr.transfer_out_amount AS transferOutAmount,adr.is_two_leg_txn AS isTwoLegTxn, ");
			queryBuilder.append("adr.agent_parked_amount AS agentParkedAmount FROM api_data_record AS adr ");
			queryBuilder.append("Where adr.date BETWEEN '"+apiDataRecord.getFromDate()+" 00:00:00' AND '"+apiDataRecord.getToDate()+" 23:59:59'");
		
			//case 1 From Date + To Date + Specific Tran Code + Specific Response code + Specific Status --pending
			if (apiDataRecord.getTranCode() != null  && !"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) && !apiDataRecord.getTranCode().isEmpty() 
					&& (!"ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) && !apiDataRecord.getTranRespCode().isEmpty())
					&& (!"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && !apiDataRecord.getStatus().isEmpty())
					&& ((apiDataRecord.getTranId() == null || apiDataRecord.getTranId().isEmpty())
					&& !"Success".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
					&& !"Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode() ))) 
			{
				System.err.println("Case 1 Added ");
			  queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.tran_resp_code = '"+apiDataRecord.getTranRespCode()+"' AND adr.`status` = '"+apiDataRecord.getStatus()+"' ");
			}
			
			//case 2 From Date + To Date + Specific Trans Code + Specific Response code + All Status
			if (( apiDataRecord.getTranCode() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) && !apiDataRecord.getTranCode().isEmpty()) 
					&& (!"ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) && apiDataRecord.getTranRespCode() !=null && !apiDataRecord.getTranRespCode().isEmpty())
					&& ("ALL".equalsIgnoreCase(apiDataRecord.getStatus()))
					&&  (apiDataRecord.getTranId() == null || apiDataRecord.getTranId().isEmpty())
					&& !"Success".equalsIgnoreCase(apiDataRecord.getTranRespCode())
					&& !"Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode()))
				   
			{
				System.err.println("Case 2 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.tran_resp_code = '"+apiDataRecord.getTranRespCode()+"' ");
			}
			
			//case 3 From Date + To Date + Specific Tran Code + All Response code + Specific Status
			if (apiDataRecord.getTranCode() != null 
					&& "ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
					&& ( apiDataRecord.getStatus() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus())&& !apiDataRecord.getStatus().isEmpty())
					&& (apiDataRecord.getTranCode() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranCode())  &&  apiDataRecord.getTranCode().isEmpty())
					&&  (apiDataRecord.getTranId() == null && apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case 3 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.`status` = '"+apiDataRecord.getStatus()+"' ");
			}
			
			//case 4 From Date + To Date + Specific Trans Code + All Response code + All Status
			if (( apiDataRecord.getTranCode() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) && !apiDataRecord.getTranCode().isEmpty())
					&& "ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode())
					&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
					&& (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case 4 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' ");
			}
			
			//case 5 From Date + To Date + All Tran Code + Specific Response code + Specific Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) 
					&& ( apiDataRecord.getTranRespCode() !=null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) && !apiDataRecord.getTranRespCode().isEmpty()) 
					&& (apiDataRecord.getStatus() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && !apiDataRecord.getStatus().isEmpty()) 
					&&  (apiDataRecord.getTranId() == null && apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case 5 Added ");
				queryBuilder.append("AND adr.tran_resp_code = '"+apiDataRecord.getTranRespCode()+"' AND adr.`status` = '"+apiDataRecord.getStatus()+"' ");
			}
			
			//case 6  From Date + To Date + All Tran Code + Specific Response code + All Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode())
					&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus())
					&& (apiDataRecord.getTranRespCode() !=null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) && !apiDataRecord.getTranRespCode().isEmpty())
					&& (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty())
				    && !"Success".equalsIgnoreCase(apiDataRecord.getTranRespCode())
				    && !"Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode()))
			{
				System.err.println("Case 6 Added ");
				queryBuilder.append("AND adr.tran_resp_code = '"+apiDataRecord.getTranRespCode()+"' ");
			}
			
			//case 7  From Date + To Date + All Tran Code + All Response code + Specific Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode())
					&& "ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
					&& (apiDataRecord.getStatus() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && !apiDataRecord.getStatus().isEmpty())
					&& (apiDataRecord.getTranId() == null || apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case 7 Added ");
				queryBuilder.append("AND adr.`status`= '"+apiDataRecord.getStatus()+"' ");
			}
			
			//case 8 From Date + To Date + All Tran Code + All Response code + All Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) 
					&& "ALL".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
					&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
					&& (apiDataRecord.getTranId() == null || apiDataRecord.getTranId().isEmpty()))
			{		
				System.err.println("Case 8 Added ");
			} 
			 //case 9  From Date + To Date + Tran ID + All Status
			if (("ALL".equalsIgnoreCase(apiDataRecord.getStatus())
					&& (apiDataRecord.getTranId() != null && !apiDataRecord.getTranId().isEmpty())))
			{		
				System.err.println("Case 9 Added ");
				queryBuilder.append("AND adr.tran_id ='"+apiDataRecord.getTranId()+"' ");
			}
			
			//case 10  From Date + To Date + Tran ID + Specific Status
			if((apiDataRecord.getStatus() != null 
			   && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && !apiDataRecord.getStatus().isEmpty())
			   &&  apiDataRecord.getTranId() != null && !apiDataRecord.getTranId().isEmpty() )
			{		
				System.err.println("Case 10 Added ");
				queryBuilder.append("AND adr.tran_id ='"+apiDataRecord.getTranId()+"' AND adr.`status`= '"+apiDataRecord.getStatus()+"' ");
			}
			
			  //for Decline and Succes Condition
			//1. From Date + To Date + Specific Tran Code + Success + Specific Status
			if (!"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) 
				  && "Success".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
				  && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && apiDataRecord.getTranId() == null)
			{
				System.err.println("Case Decline and Success Condition 1 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.tran_resp_code = '00' AND adr.`status` = '"+apiDataRecord.getStatus()+"' ");
			}
			
			//2. From Date + To Date + Specific Tran Code + Decline + Specific Status
			if (!"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) 
				&& "Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
				&& !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
				&& apiDataRecord.getTranId() == null)
			{
				System.err.println("Case Decline and Success Condition 2 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.tran_resp_code != '00' AND adr.`status` = '"+apiDataRecord.getStatus()+"' ");
			}
			
			//3. From Date + To Date + Specific Trans Code + Success + All Status
			if ((apiDataRecord.getTranCode() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) && !apiDataRecord.getTranCode().isEmpty())
				&& "Success".equalsIgnoreCase(apiDataRecord.getTranRespCode())
				&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus())
				&& (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case Decline and Success Condition 3 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.tran_resp_code = '00' ");
			}
			
			//4. From Date + To Date + Specific Trans Code + Decline + All Status
			if ((apiDataRecord.getTranCode() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) && !apiDataRecord.getTranCode().isEmpty()) 
				&&"Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
				&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
				&& (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case Decline and Success Condition 4 Added ");
				queryBuilder.append("AND adr.tran_code = '"+apiDataRecord.getTranCode()+"' AND adr.tran_resp_code != '00' ");
			}
			
			//5. From Date + To Date + All Tran Code + Sucess + All Status			
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode())  
				&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
				&& "Success".equalsIgnoreCase(apiDataRecord.getTranRespCode())
				&& (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case Decline and Success Condition 5 Added ");
			   queryBuilder.append("AND adr.tran_resp_code = '00' ");
			}
			
			//6. From Date + To Date + All Tran Code + Decline + All Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) 
				&& "ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
				&& "Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode())
				&& (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty()))
			{			
				System.err.println("Case Decline and Success Condition 6 Added ");
			  queryBuilder.append("AND adr.tran_resp_code  != '00' ");
			}
            
			//7. From Date + To Date + All Tran Code + Sucess + Specific Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode())
				 && "Success".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
				 && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) 
				 && apiDataRecord.getStatus() != null 
				 && (apiDataRecord.getTranId() == null || apiDataRecord.getTranId().isEmpty())) 
			 {    
				   
				System.err.println("Case Decline and Success Condition 7 Added ");
				queryBuilder.append("AND adr.tran_resp_code = '00' AND adr.`status`= '"+apiDataRecord.getStatus()+"' ");
			 }
			//8. From Date + To Date + All Tran Code + Decline + Specific Status
			if ("ALL".equalsIgnoreCase(apiDataRecord.getTranCode()) 
				 && "Decline".equalsIgnoreCase(apiDataRecord.getTranRespCode()) 
				 && (apiDataRecord.getStatus() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()) && !apiDataRecord.getStatus().isEmpty()) 
				 && (apiDataRecord.getTranId() == null ||apiDataRecord.getTranId().isEmpty()))
			{
				System.err.println("Case Decline and Succes Condition 8 Added ");
			  queryBuilder.append("AND adr.tran_resp_code != '00' AND adr.`status`= '"+apiDataRecord.getStatus()+"' ");
			}

			queryBuilder.append("ORDER BY adr.date ASC LIMIT " + pageno + " OFFSET "+rwcount+" "); 
			
			System.out.println("........."+queryBuilder);
			List<APIDataRecord> getApiRecordTallyList = this.jdbcTemplate.query(queryBuilder.toString(),
	         (RowMapper<APIDataRecord>) new BeanPropertyRowMapper<APIDataRecord>(APIDataRecord.class), 
						new Object[] {}
				);
				if (getApiRecordTallyList.isEmpty()) 
				{
					processResponse.setMessage("Data Not Found");
					processResponse.setCode("E0000");
				}
				else {
					processResponse.setCode("S0000");
					processResponse.setGetApiRecordTallyList(getApiRecordTallyList);
					processResponse.setTotalElementsSize(getApiRecordTallyList.get(0).getStrTotalCount());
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
	public ProcessWebResponse getApiRecordByTranIdAndSpecificStatus(APIDataRecord apiDataRecord, String pageno,
			int rwcount, String tranId, String status) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();

		try 
		{
			StringBuilder  queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM api_data_record) AS strTotalCount, ");
			queryBuilder.append("adr.date AS date, adr.tran_id AS tranId, adr.tran_code AS tranCode, ");
			queryBuilder.append("adr.montra_tran_id AS montraTranId,adr.tran_amount AS tranAmount,adr.fee_amount AS feeAmount, ");
			queryBuilder.append("adr.vat_amount AS vatAmount,adr.levy_amount AS levyAmount, adr.msc_fee_amount AS mscFeeAmount, ");
			queryBuilder.append("adr.msc_vat_amount AS mscVatAmount,adr.convenience_fee_amount AS convenienceFeeAmount,");
			queryBuilder.append("adr.convenience_vat_amount AS convenienceVatAmount,adr.total_amount AS totalAmount, ");
			queryBuilder.append("adr.recipient_account AS recipientAccount,adr.sender_account AS senderAccount, adr.`status` AS status, ");
			queryBuilder.append("adr.tran_resp_code AS tranRespCode,adr.transfer_in_amount AS transferInAmount, ");
			queryBuilder.append("adr.transfer_out_amount AS transferOutAmount,adr.is_two_leg_txn AS isTwoLegTxn, ");
			queryBuilder.append("adr.agent_parked_amount AS agentParkedAmount FROM api_data_record AS adr ");
			queryBuilder.append("WHERE ");
			
			if(apiDataRecord.getTranId() != null && "ALL".equalsIgnoreCase(apiDataRecord.getStatus()))
			{		
				System.err.println("Case 1 Added ");
				queryBuilder.append("adr.tran_id ='"+apiDataRecord.getTranId()+"' ");
			}
			
			if(apiDataRecord.getTranId() != null && !"ALL".equalsIgnoreCase(apiDataRecord.getStatus()))
			{		
				System.err.println("Case 2 Added ");
				queryBuilder.append("adr.tran_id ='"+apiDataRecord.getTranId()+"' AND adr.`status`= '"+apiDataRecord.getStatus()+"' ");
			}
			queryBuilder.append("ORDER BY adr.date ASC LIMIT " + pageno + " OFFSET "+rwcount+" "); 
          

			System.out.println("........."+queryBuilder);
			List<APIDataRecord>getApiRecordByTranId = this.jdbcTemplate.query(queryBuilder.toString(),
	         (RowMapper<APIDataRecord>) new BeanPropertyRowMapper<APIDataRecord>(APIDataRecord.class), 
						new Object[] {}
				);
				if (getApiRecordByTranId.isEmpty()) 
				{
					processResponse.setMessage("Data Not Found");
					processResponse.setCode("E0000");
				}
				else {
					processResponse.setCode("S0000");
					processResponse.setGetApiRecordByTranId(getApiRecordByTranId);
					processResponse.setTotalElementsSize(getApiRecordByTranId.get(0).getStrTotalCount());
					return processResponse;
				}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return processResponse;
	}

	@Override
	public List<TransactionTallyDTO> getTxnIdByApiRecord(APIDataRecord apiDataRecordIns) 
	{
		try
		{
			StringBuilder tallySelectQueryTb = new StringBuilder();

            tallySelectQueryTb.append("SELECT '"+TallyTables.AST.getTallyTable()+"' AS tableName,ast.account_number AS accountNumber,");
            tallySelectQueryTb.append(" ast.transaction_amount AS txnAmount, ast.txn_mode AS txnMode");
            tallySelectQueryTb.append(" FROM account_statement ast WHERE ast.transaction_id = '"+apiDataRecordIns.getTranId().trim()+"'");
            tallySelectQueryTb.append(" UNION ALL ");
            tallySelectQueryTb.append("SELECT '"+TallyTables.GAST.getTallyTable()+"' AS tableName,");
            tallySelectQueryTb.append(" gast.account_number AS accountNumber, gast.amount AS txnAmount,");
            tallySelectQueryTb.append(" gast.tran_mode AS txnMode FROM gl_account_statement gast");
            tallySelectQueryTb.append(" LEFT JOIN gl_account_type_master gatm ON gast.account_number = gatm.account_number");
            tallySelectQueryTb.append(" WHERE gatm.third_party_allow = 'Y' AND gast.tran_type NOT IN ('TOT','TIN') AND gast.tran_id = '"+apiDataRecordIns.getTranId().trim()+"'");
            tallySelectQueryTb.append(" UNION ALL ");
            tallySelectQueryTb.append("SELECT '"+TallyTables.ATM.getTallyTable()+"' AS tableName,");
            tallySelectQueryTb.append(" CONCAT(atm.from_account_number, ':', atm.to_account_number) AS accountNumber,");
            tallySelectQueryTb.append(" atm.transaction_amount AS txnAmount, NULL AS txnMode");
            tallySelectQueryTb.append(" FROM account_tran_master atm WHERE atm.txn_id = '"+apiDataRecordIns.getTranId().trim()+"'");
            tallySelectQueryTb.append(" AND atm.tran_type NOT IN ('TOT','TIN') ");

			// Now tallySelectQueryTb contains the complete SQL query as a string.
			System.out.println("........."+tallySelectQueryTb);
			List<TransactionTallyDTO> responseList = jdbcTemplate.query(tallySelectQueryTb.toString(),
					new BeanPropertyRowMapper<TransactionTallyDTO>(TransactionTallyDTO.class), new Object[] {});
			return responseList;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public ProcessWebResponse getTxnTallySearchList(String keyword, String fromDate, String toDate, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();

			sqlQuery.append("SELECT (SELECT COUNT(*) FROM api_data_record adr WHERE ");
			sqlQuery.append("adr.tran_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.montra_tran_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.tran_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.levy_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.msc_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.msc_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.convenience_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.convenience_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.agent_parked_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.total_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.sender_account LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.recipient_account LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.`status` LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.tran_resp_code LIKE '%").append(keyword).append("%' AND adr.date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append("adr.date AS date, adr.tran_id AS tranId, adr.tran_code AS tranCode, ");
			sqlQuery.append("adr.montra_tran_id AS montraTranId,adr.tran_amount AS tranAmount,adr.fee_amount AS feeAmount, ");
			sqlQuery.append("adr.vat_amount AS vatAmount,adr.levy_amount AS levyAmount, adr.msc_fee_amount AS mscFeeAmount, ");
			sqlQuery.append("adr.msc_vat_amount AS mscVatAmount,adr.convenience_fee_amount AS convenienceFeeAmount,");
			sqlQuery.append("adr.convenience_vat_amount AS convenienceVatAmount,adr.agent_parked_amount AS agentParkedAmount, ");
			sqlQuery.append("adr.total_amount AS totalAmount,adr.recipient_account AS recipientAccount,");
			sqlQuery.append("adr.sender_account AS senderAccount, adr.`status` AS status, ");
			sqlQuery.append("adr.tran_resp_code AS tranRespCode FROM api_data_record AS adr ");
			sqlQuery.append("WHERE adr.tran_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.tran_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.montra_tran_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.tran_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.levy_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.msc_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.msc_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.convenience_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.convenience_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.agent_parked_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.total_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.sender_account LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.recipient_account LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.`status` LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR adr.tran_resp_code LIKE '%").append(keyword).append("%' AND adr.date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by adr.tran_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<APIDataRecord> txnTallySearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<APIDataRecord>(APIDataRecord.class),
			new Object[] {});
		    if (txnTallySearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setTxnTallySearchlist(txnTallySearchlist);
					processResponse.setTotalElementsSize(txnTallySearchlist.get(0).getStrTotalCount());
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
