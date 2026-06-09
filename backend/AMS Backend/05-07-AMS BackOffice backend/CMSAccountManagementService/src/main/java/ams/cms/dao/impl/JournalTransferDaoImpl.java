package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.JournalTransferDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.JournalTransfer;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@Repository
public class JournalTransferDaoImpl extends AbstractGenericDao<JournalTransfer> implements JournalTransferDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<JournalTransfer> getAccountVeriflylist(JournalTransfer journalTransfer) 
	{
		try 
		{
			StringBuilder sqlQuery = new StringBuilder("SELECT  jt.txn_id AS strTxnId,jt.txn_date AS strTxnDate,jt.txn_time AS strTxnTime, " 
					+ "jt.amout_to_transfer AS strAmoutToTransfer ,jt.maker_Id AS strMakerId, jt.txn_journal_transfer_type AS txnJournalTransferType "
					+ "from journal_transfer AS jt  WHERE jt.txn_status='pending' AND jt.maker_Id <> '"+journalTransfer.getLoginUserCode()+"' ");
			List<JournalTransfer> viewAccountAuthlist = this.jdbcTemplate.query(sqlQuery.toString(),
					new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class),
					new Object[] 
					{
							//journalTransfer.getStrTxnStatus()	
					});
			return viewAccountAuthlist;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public List<JournalTransfer> getTxnIdApprovalInfo(JournalTransfer journalTransfer) 
	{ 
		try 
		{
			StringBuilder sqlQuery = new StringBuilder("SELECT jt.txn_id AS strTxnId, jt.from_account_type AS strFromAccountType, jt.from_account_number AS strFromAccountNumber, ");
			sqlQuery.append("IFNULL(jt.from_account_name,'-') AS strFromAccountName ,jt.to_account_type AS strToAccountType, ");
			sqlQuery.append("jt.to_account_number AS strToAccountNumber, IFNULL(jt.to_account_name,'-') AS strToAccountName, ");
			sqlQuery.append("jt.amout_to_transfer AS strAmoutToTransfer, jt.narration AS strNarration, jt.txn_journal_transfer_type AS txnJournalTransferType  ");   
			sqlQuery.append("from journal_transfer AS jt WHERE jt.txn_id = ? ");

			List<JournalTransfer> viewAccountAuthlist = this.jdbcTemplate.query(sqlQuery.toString(),
					new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class),
					new Object[] 
					{
							journalTransfer.getStrTxnId()	
					});
			return viewAccountAuthlist;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@SuppressWarnings("unused")
	@Override
	public int getUpdateReasonlist(JournalTransfer journalTransfer)
	{
		try 
		{
			String updateReason = "UPDATE journal_transfer as jt SET  jt.txn_status  =?, jt.reject_reason=? "
					+ "WHERE jt.txn_id=? ";
			int chedckUpdate = this.jdbcTemplate.update(updateReason, new Object[] { journalTransfer.getStrTxnId(),
					journalTransfer.getStrRejectReason(), journalTransfer.getStrTxnStatus()

			});
			return chedckUpdate;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;	
	}


	@Override
	public int updateJournalTransferTxnStatus(JournalTransfer journalTransfer) 
	{
		try 
		{//from_account_number to_account_number
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE journal_transfer as jt SET ");
			
			if (journalTransfer.getStrTxnStatus() != null && journalTransfer.getStrTxnStatus().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append(" jt.txn_status = ").append("?");
				objectList.add(journalTransfer.getStrTxnStatus());
			}
			if (journalTransfer.getStrRejectReason() != null && journalTransfer.getStrRejectReason().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("jt.reject_reason = ").append("?");
				objectList.add(journalTransfer.getStrRejectReason());
			}
			if (journalTransfer.getStrCheckerId() != null && journalTransfer.getStrCheckerId().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("jt.checker_id = ").append("?");
				objectList.add(journalTransfer.getStrCheckerId());
			}
			queryBuilder.append(" WHERE jt.txn_id = ").append("?");			
			objectList.add(journalTransfer.getStrTxnId());			
			
			queryBuilder.append(" AND  jt.from_account_number = ").append("?");
			objectList.add(journalTransfer.getStrFromAccountNumber());
			
			queryBuilder.append(" AND  jt.to_account_number = ").append("?");
			objectList.add(journalTransfer.getStrToAccountNumber());
			
			Object[] object = objectList.toArray();
			
			int count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return 0;	
	}
	
	@Override
	public List<JournalTransfer> getTxnJournalReport(JournalTransfer journalTransfer) 
	{
		try 
		{
			StringBuilder sqlQuery = new StringBuilder("select jt.txn_date AS strTxnDte ,jt.txn_time AS strTxnTime,jt.txn_id AS strTxnId, ");
			sqlQuery.append("from_account_type AS strFromAccountType, from_account_number AS strFromAccountNumber, ");
			sqlQuery.append("jt.from_account_name AS strFromAccountName,jt.to_account_type AS strToAccountType,  ");
			sqlQuery.append("jt.to_account_number AS strToAccountNumber,jt.to_account_name AS strToAccountName, ");
			sqlQuery.append("jt.amout_to_transfer AS strAmoutToTransfer,jt.narration AS strNarration, ");   
			sqlQuery.append("jt.txn_status AS strTxnStatus,jt.maker_Id AS strMakerId, ");
			sqlQuery.append("jt.checker_Id AS strCheckerId FROM journal_transfer AS jt  ");
			sqlQuery.append("WHERE txn_date BETWEEN '"+journalTransfer.getFromDate()+" 00:00:00' AND '"+journalTransfer.getToDate()+" 23:59:59' ORDER BY txn_date DESC, txn_time DESC "); 
			
			List<JournalTransfer> viewJournallist = this.jdbcTemplate.query(sqlQuery.toString(),
					new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class),
					new Object[] 
					{
					});
			return viewJournallist;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}	
	
	@Override
	public ResponseEntity<?> createInstanceAccountPaginationData(JournalTransfer journalTransfer, long pageno,
			long rwcount) {
		
				ProcessResponse processResponse = new ProcessResponse();
				try 
				{	
					long pagn = 1;
					if (rwcount == 0) {
						rwcount = 10;
					}	
				//	pagn = (pageno * rwcount) - rwcount;
					StringBuilder sqlQuery = new StringBuilder("SELECT  jt.txn_id AS strTxnId,jt.txn_date AS strTxnDate,jt.txn_time AS strTxnTime, "); 
					sqlQuery.append("jt.amout_to_transfer AS strAmoutToTransfer ,jt.maker_Id AS strMakerId, jt.txn_journal_transfer_type AS txnJournalTransferType "); 
					sqlQuery.append("from journal_transfer AS jt  WHERE jt.txn_status='pending' AND jt.maker_Id <> '"+journalTransfer.getLoginUserCode()+"' order by id desc LIMIT "+pageno+" OFFSET "+rwcount+"");
							
					
					List<JournalTransfer> journalTransferData = this.jdbcTemplate.query(sqlQuery.toString(), (RowMapper<JournalTransfer>) new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class), 
							new Object[] {}
					);
					if (journalTransferData.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						return ResponseEntity.status(HttpStatus.NOT_FOUND).body(processResponse);
					}
					else {
						return ResponseEntity.status(HttpStatus.OK).body(journalTransferData);
					}
				}
				catch (Exception e) 
				{
					processResponse.setMessage("Internal Server Error");
					e.printStackTrace();
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(processResponse);
				}
			}
	@Override
	public ResponseEntity<?> getTxnIdApprovalInfoPaginationData(JournalTransfer journalTransfer, long pageno,
			long rwcount) {
		
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{	
			long pagn = 1;
			if (rwcount == 0) {
				
				
				rwcount = 10;
			}	
	//		pagn = (pageno * rwcount) - rwcount;
			StringBuilder sqlQuery = new StringBuilder("SELECT jt.txn_id AS strTxnId, jt.from_account_type AS strFromAccountType, jt.from_account_number AS strFromAccountNumber, ");
			sqlQuery.append("IFNULL(jt.from_account_name,'-') AS strFromAccountName ,jt.to_account_type AS strToAccountType, ");
			sqlQuery.append("jt.to_account_number AS strToAccountNumber, IFNULL(jt.to_account_name,'-') AS strToAccountName, ");
			sqlQuery.append("jt.amout_to_transfer AS strAmoutToTransfer, jt.narration AS strNarration, jt.txn_journal_transfer_type AS txnJournalTransferType  ");   
			sqlQuery.append("from journal_transfer AS jt WHERE jt.txn_id = ? order by id desc LIMIT "+pageno+" OFFSET "+rwcount+"");
			
			List<JournalTransfer> JournalTransfer = this.jdbcTemplate.query(sqlQuery.toString(), (RowMapper<JournalTransfer>) new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class), 
					new Object[] {
							journalTransfer.getStrTxnId()	
							
					}
			);
			if (JournalTransfer.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(processResponse);
			}
			else {
				return ResponseEntity.status(HttpStatus.OK).body(JournalTransfer);
			}
		}
		catch (Exception e) 
		{
			processResponse.setMessage("Internal Server Error");
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(processResponse);
		}
	}
	
	@Override
	public ProcessWebResponse  getTxnJournalReportPagination(JournalTransfer journalTransfer, String pageno,int rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			 StringBuilder sqlQuery=new StringBuilder(" SELECT (SELECT COUNT(*) from journal_transfer ");
			 sqlQuery.append("WHERE txn_date BETWEEN '"+journalTransfer.getFromDate()+" 00:00:00' AND '"+journalTransfer.getToDate()+" 23:59:59' "); 
			 sqlQuery.append(") AS strTotalCount,");
		    sqlQuery.append("jt.txn_date AS strTxnDte ,jt.txn_time AS strTxnTime,jt.txn_id AS strTxnId, ");
			sqlQuery.append("from_account_type AS strFromAccountType, from_account_number AS strFromAccountNumber, ");
			sqlQuery.append("jt.from_account_name AS strFromAccountName,jt.to_account_type AS strToAccountType,  ");
			sqlQuery.append("jt.to_account_number AS strToAccountNumber,jt.to_account_name AS strToAccountName, ");
			sqlQuery.append("jt.amout_to_transfer AS strAmoutToTransfer,jt.narration AS strNarration, ");   
			sqlQuery.append("jt.txn_status AS strTxnStatus,jt.maker_Id AS strMakerId, ");
			sqlQuery.append("jt.checker_Id AS strCheckerId FROM journal_transfer AS jt  ");
			sqlQuery.append("WHERE txn_date BETWEEN '"+journalTransfer.getFromDate()+" 00:00:00' AND '"+journalTransfer.getToDate()+" 23:59:59' ORDER BY txn_date DESC, txn_time DESC  LIMIT "+pageno+" OFFSET "+rwcount+" "); 
			
			System.out.println(".........."+sqlQuery);
			List<JournalTransfer> viewJournallist = this.jdbcTemplate.query(sqlQuery.toString(),
					new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class),
					new Object[] {});
			System.out.println(".........."+viewJournallist.size());
			if (viewJournallist.isEmpty() && viewJournallist.size() == 0) 
			{
				   processResponse.setMessage("Data Not Found");
				   processResponse.setStatus("Failed");
				   processResponse.setCode("E0000"); 
					System.out.println(".........."+viewJournallist.size());
				}
				else {
					processResponse.setCode("S0000");
					System.out.println(".........."+viewJournallist.size());
					processResponse.setViewJournallist(viewJournallist);
					processResponse.setTotalElementsSize(viewJournallist.get(0).getStrTotalCount());
					return processResponse;
				}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return processResponse;
	}

	


	@Override
	public ProcessWebResponse getauthJournalTranSearchList(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			   StringBuilder sqlQuery = new StringBuilder();
			    sqlQuery.append("SELECT ");
		        sqlQuery.append("(SELECT COUNT(*) FROM journal_transfer AS jt ");
		        sqlQuery.append("WHERE jt.txn_id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.amout_to_transfer LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.maker_Id LIKE '%").append(keyword).append("%') AS strTotalCount, ");
		        sqlQuery.append("jt.txn_id AS strTxnId,jt.txn_date AS strTxnDate,jt.txn_time AS strTxnTime, ");
		        sqlQuery.append("jt.amout_to_transfer AS strAmoutToTransfer ,jt.maker_Id AS strMakerId, jt.txn_journal_transfer_type AS txnJournalTransferType  ");
		        sqlQuery.append("from journal_transfer AS jt where jt.txn_id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.txn_id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.amout_to_transfer LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.maker_Id LIKE '%").append(keyword).append("%' ");
			    sqlQuery.append("order by jt.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			System.out.println("Check Query Dispaly::"+sqlQuery);
			List<JournalTransfer> authJournalTransferSearch = this.jdbcTemplate.query(sqlQuery.toString(),
			new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class),new Object[] {});
		    if (authJournalTransferSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
				    processResponse.setAuthJournalTransferSearch(authJournalTransferSearch);
					processResponse.setTotalElementsSize(authJournalTransferSearch.get(0).getStrTotalCount());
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
	public ProcessWebResponse getJournalTxnSearchList(String keyword, String fromDate, String toDate, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			    StringBuilder sqlQuery = new StringBuilder();
		        sqlQuery.append("SELECT ");
		        sqlQuery.append("(SELECT COUNT(*) FROM journal_transfer AS jt ");
		        sqlQuery.append("WHERE jt.txn_id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.from_account_number LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.from_account_type LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.from_account_name LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.to_account_number LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.to_account_type LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.to_account_name LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.amout_to_transfer LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.narration LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.txn_status LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.maker_Id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.checker_Id LIKE '%").append(keyword).append("%' AND jt.txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
		        sqlQuery.append("jt.txn_id AS strTxnId, jt.from_account_number AS strFromAccountNumber,");
		        sqlQuery.append("jt.from_account_type AS strFromAccountType, jt.from_account_name AS strFromAccountName,");
		        sqlQuery.append("jt.to_account_number AS strToAccountNumber, jt.to_account_type AS strToAccountType,");
		        sqlQuery.append("jt.to_account_name AS strToAccountName, jt.amout_to_transfer AS strAmoutToTransfer,");
		        sqlQuery.append("jt.narration AS strNarration, jt.txn_status AS strTxnStatus,jt.txn_date AS strTxnDte ,jt.txn_time AS strTxnTime,");
		        sqlQuery.append("jt.maker_Id AS strMakerId, jt.checker_Id AS strCheckerId ");
		        sqlQuery.append("FROM journal_transfer AS jt ");
		        sqlQuery.append("WHERE jt.txn_id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.from_account_number LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.from_account_type LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.from_account_name LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.to_account_number LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.to_account_type LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.to_account_name LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.amout_to_transfer LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.narration LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.txn_status LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.maker_Id LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR jt.checker_Id LIKE '%").append(keyword).append("%' AND jt.txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			    sqlQuery.append("order by jt.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    System.out.println(sqlQuery.toString());
		    List<JournalTransfer> journalTxnResportSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<JournalTransfer>(JournalTransfer.class),
			new Object[] {});
		    if (journalTxnResportSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setJournalTxnResportSearchlist(journalTxnResportSearchlist);
					processResponse.setTotalElementsSize(journalTxnResportSearchlist.get(0).getStrTotalCount());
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
