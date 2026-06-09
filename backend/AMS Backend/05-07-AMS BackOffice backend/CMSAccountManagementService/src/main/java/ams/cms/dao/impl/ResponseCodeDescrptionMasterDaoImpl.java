package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ResponseCodeDescrptionMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class ResponseCodeDescrptionMasterDaoImpl extends AbstractGenericDao<ResponseCodeDescrptionMaster> implements ResponseCodeDescrptionMasterDao{
	
	@Autowired
	@Qualifier("jdbcTemplate")
	JdbcTemplate jdbcTemplate;
	
	@Override
	public int isAlreadyExists(ResponseCodeDescrptionMaster codeDescrptionMaster) {
		try
		{
			String sql = "SELECT count(*) FROM response_code_descrption_master ct WHERE ct.resp_code = ?";
			System.out.println(sql);
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] { codeDescrptionMaster.getStrRespCode() });
			if(count > 0)
			{
				return count;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	
	@Override
	public List<ResponseCodeDescrptionMaster> viewAllCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster) {
		try 
		{
	/*		StringBuilder sqlQuery = new StringBuilder("SELECT rcdm.resp_code AS strRespCode, rcdm.resp_descr AS strRespDescr ");
			sqlQuery.append(" FROM response_code_descrption_master AS rcdm ");
			sqlQuery.append(" LEFT JOIN response_code_participant_wise_master AS rcpwm ON rcdm.resp_code = rcpwm.linked_resp_code ");
			sqlQuery.append(" WHERE rcpwm.linked_resp_code IS NULL ");    */
			
	    	StringBuilder sqlQuery = new StringBuilder("SELECT rcdm.resp_code AS strRespCode, rcdm.resp_descr AS strRespDescr,rcpwm.linked_resp_code as strLinkedRespCode ");
			sqlQuery.append("FROM response_code_descrption_master AS rcdm ");
			sqlQuery.append("INNER JOIN response_code_participant_wise_master AS rcpwm ");
			sqlQuery.append("ON rcdm.resp_code = rcpwm.linked_resp_code ");
		 
			System.out.println(sqlQuery);
			List<ResponseCodeDescrptionMaster> Responsecodemaster  = jdbcTemplate.query(sqlQuery.toString(),
			new BeanPropertyRowMapper<ResponseCodeDescrptionMaster>(ResponseCodeDescrptionMaster.class), 
			new Object[] 
			{ 
			});
			return Responsecodemaster;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public List<AccountTranMaster> viewResponseTxnReport(AccountTranMaster accountTranMaster) {
		try 
		{
			StringBuilder sqlQuery = new StringBuilder("SELECT DATE(atm.switch_txn_date) AS txn_date,TIME(atm.switch_txn_date) AS txn_Time, ");
			sqlQuery.append(" atm.txn_id AS strTxn_id, atm.tran_type AS strTran_type,atm.transaction_amount AS strTransaction_amount,");
			sqlQuery.append(" atm.response_code AS strResponseCode, atm.account_no AS strAccountNumber, atm.from_account_number AS strFrom_account_number,");
			sqlQuery.append(" atm.to_account_number AS strTo_account_number ");
			sqlQuery.append(" FROM account_tran_master AS atm ");
			sqlQuery.append(" Where atm.response_code= "+accountTranMaster.getStrResponseCode()+" AND  atm.switch_txn_date BETWEEN '"+accountTranMaster.getFromDate()+"' AND '"+accountTranMaster.getToDate()+"' ");
			
			List<AccountTranMaster> AccountTranMasterData  = jdbcTemplate.query(sqlQuery.toString(),
			new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), 
			new Object[] { });
			return AccountTranMasterData;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<ResponseCodeDescrptionMaster> viewAllResponseLinkedCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster) 
	{
		try 
		{
			StringBuilder sqlQuery = new StringBuilder("SELECT rcdm.resp_code AS strRespCode, rcdm.resp_descr AS strRespDescr ");
			sqlQuery.append(" FROM response_code_descrption_master AS rcdm ");
			sqlQuery.append(" LEFT JOIN response_code_participant_wise_master AS rcpwm ON rcdm.resp_code = rcpwm.linked_resp_code ");
			sqlQuery.append(" WHERE rcpwm.linked_resp_code IS NULL "); 
			
			System.out.println(sqlQuery);
			List<ResponseCodeDescrptionMaster> ResponseLinkedcodemaster  = jdbcTemplate.query(sqlQuery.toString(),
			new BeanPropertyRowMapper<ResponseCodeDescrptionMaster>(ResponseCodeDescrptionMaster.class), 
			new Object[] { });
			return ResponseLinkedcodemaster;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public ProcessWebResponse viewResponseCodeSearch(String keyword, String pageno, int rwcount) 
	{	
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM  account_tran_master AS atm ");
			sqlQuery.append("WHERE atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.from_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.to_account_number LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			sqlQuery.append("DATE(atm.switch_txn_date) AS txn_date,TIME(atm.switch_txn_date) AS txn_Time, ");
			sqlQuery.append("atm.txn_id AS strTxn_id, atm.tran_type AS strTran_type,");
			sqlQuery.append("atm.transaction_amount AS strTransaction_amount,atm.response_code AS strResponseCode,");
			sqlQuery.append("atm.from_account_number AS strFrom_account_number,atm.to_account_number AS strTo_account_number ");
			sqlQuery.append("FROM account_tran_master atm  ");
			sqlQuery.append("WHERE atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.from_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.to_account_number LIKE '%").append(keyword).append("%' ");	
			sqlQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		  
			System.out.println(sqlQuery.toString());
		    List<AccountTranMaster>  responseCodeDecrpSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class),
			new Object[] {});
		    if (responseCodeDecrpSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setResponseCodeDecrpSearchlist(responseCodeDecrpSearchlist);
					processResponse.setTotalElementsSize(responseCodeDecrpSearchlist.get(0).getStrTotalCount());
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
	public ProcessWebResponse getresponseTxnReportPagination(AccountTranMaster accountTranMaster, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM account_tran_master atm ");
			sqlQuery.append("WHERE atm.switch_txn_date BETWEEN '"+accountTranMaster.getFromDate()+"' AND '"+accountTranMaster.getToDate()+"' )AS strTotalCount,  ");
			sqlQuery.append("atm.txn_id AS strTxn_id, atm.tran_type AS strTran_type,atm.transaction_amount AS strTransaction_amount,  ");
			sqlQuery.append("atm.response_code AS strResponseCode, atm.account_no AS strAccountNumber, atm.from_account_number AS strFrom_account_number, ");
			sqlQuery.append("atm.to_account_number AS strTo_account_number ");
			sqlQuery.append("FROM account_tran_master AS atm ");
			sqlQuery.append("Where atm.response_code= "+accountTranMaster.getStrResponseCode()+" AND  atm.switch_txn_date BETWEEN '"+accountTranMaster.getFromDate()+"' AND '"+accountTranMaster.getToDate()+"'  ");
			sqlQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<AccountTranMaster> txnResportSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class),
			new Object[] {});
		    if (txnResportSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setAccountTranMaster(txnResportSearchlist);
					processResponse.setTotalElementsSize(txnResportSearchlist.get(0).getStrTotalCount());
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
