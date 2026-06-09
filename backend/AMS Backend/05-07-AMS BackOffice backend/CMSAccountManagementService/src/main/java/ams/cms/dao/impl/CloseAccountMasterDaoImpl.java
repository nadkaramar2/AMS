package ams.cms.dao.impl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.model.AccountMaster;
import ams.cms.dao.CloseAccountMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.AccountCreditCardTransactionModel;
import ams.cms.model.AccountCreditLimitCategory;
import ams.cms.model.CloseAccountMaster;

@Repository
public class CloseAccountMasterDaoImpl extends AbstractGenericDao<CloseAccountMaster> implements CloseAccountMasterDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public int updateCloseAccountMaster(CloseAccountMaster CloseAccountMaster) {
		try {
			StringBuilder updateQuerySb = new StringBuilder(
					"UPDATE account_close_master SET cheker_user_id = ? , request_status = ? , ");
			updateQuerySb.append(" account_closed_date = ?, account_closed_time = ? , transaction_id = ? , ");
			updateQuerySb.append(
					" reason_for_rejection = ?, account_closure_rejected_date = ? , account_closure_rejected_time = ?  ");
			updateQuerySb.append("WHERE account_no = ? AND cust_id = ?  AND account_type = ? ");

			int count = this.jdbcTemplate.update(updateQuerySb.toString(),
					new Object[] { CloseAccountMaster.getChekerUserId(), CloseAccountMaster.getRequestStatus(),
							CloseAccountMaster.getAccountClosedDate(), CloseAccountMaster.getAccountClosedTime(),
							CloseAccountMaster.getTransactionId(), CloseAccountMaster.getReasonForRejection(),
							CloseAccountMaster.getAccountClosureRejectedDate(),
							CloseAccountMaster.getAccountClosureRejectedTime(), CloseAccountMaster.getStrAccountNumber(),
							CloseAccountMaster.getStrCustId(), CloseAccountMaster.getStrAccountType()

					});
			System.out.println(updateQuerySb.toString());
			return count;
		} catch (Exception e) {
			System.out.println(e.getMessage().toString());
		}
		return 0;
	}

	@Override
	public int updateCloseAccountMasterForRejection(CloseAccountMaster CloseAccountMaster) {
		try {
			StringBuilder updateQuerySb = new StringBuilder(
					"UPDATE account_close_master SET cheker_user_id = ? , request_status = ? , ");
			updateQuerySb.append(
					" reason_for_rejection = ?, account_closure_rejected_date = ? , account_closure_rejected_time = ?  ");
			updateQuerySb.append("WHERE account_no = ? AND cust_id = ?  AND account_type = ? ");

			int count = this.jdbcTemplate.update(updateQuerySb.toString(),
					new Object[] { CloseAccountMaster.getChekerUserId(), CloseAccountMaster.getRequestStatus(),
							CloseAccountMaster.getReasonForRejection(),
							CloseAccountMaster.getAccountClosureRejectedDate(),
							CloseAccountMaster.getAccountClosureRejectedTime(), CloseAccountMaster.getStrAccountNumber(),
							CloseAccountMaster.getStrCustId(), CloseAccountMaster.getStrAccountType()

					});
			System.out.println(updateQuerySb.toString());
			return count;
		} catch (Exception e) {
			System.out.println(e.getMessage().toString());
		}
		return 0;
	}

	@Override
	public List<CloseAccountMaster> getListOfAccountClouserMaster(CloseAccountMaster CloseAccountMaster) {
		try {
			StringBuilder queryBuilder = new StringBuilder("SELECT closure_req_date as strClouserReqDate, closure_req_time as strClouserReqTime, ");
			queryBuilder.append("account_type AS strAccountType,account_no AS StrAccountNumber, account_holder_name as accountHolderName, ");
			queryBuilder.append("cust_id as strCustId,maker_user_id AS makerUserId ");
			queryBuilder.append("from account_close_master ");
			queryBuilder.append("WHERE request_status='Pending' ");
			

			System.out.println(queryBuilder.toString());
			List<CloseAccountMaster> listOfClouseAccountMaster = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<CloseAccountMaster>(CloseAccountMaster.class), new Object[] {

					});

			if (listOfClouseAccountMaster != null && listOfClouseAccountMaster.size() > 0) {
				return listOfClouseAccountMaster;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public CloseAccountMaster getDataOfAccountClouserMaster(CloseAccountMaster closeAccountMaster) {
		
		try {
			StringBuilder queryBuilder = new StringBuilder("SELECT acm.account_no as strAccountNo, acm.account_type as strAccountType, acm.account_holder_name as accountHolderName, ");
			queryBuilder.append("acm.cust_id as strCustId,acm.maker_user_id as makerUserId ,acm.current_account_balance AS currentAccountBalance, ");
			queryBuilder.append("acm.current_account_tier AS currentAccountTier, acm.closure_reason as closureReason ,acm.transfer_amount AS transferAmount, ");
			queryBuilder.append("kd.address_proof_document_type AS strAddressProofDocumentId, kd.address_proof_document_name AS strAddressProofDocumentValue, ");
			queryBuilder.append("kd.address_proof_document_value AS strAddressProofImage, kd.identity_proof_document_type AS strIdentityProofDocumentId, kd.identity_proof_document_name AS strIdentityProofDocumentValue, ");
			queryBuilder.append("kd.identity_proof_document_value AS strIdentityProofImage, ");
			queryBuilder.append("kd.bvn_no AS strBvnNumber, kd.tier1_passport_photograph AS strTier1PassportPhotograph , kd.tier2_passport_photograph AS strTier2PassportPhotograph ");
			queryBuilder.append("from account_close_master acm INNER JOIN kyc_details kd ");
			queryBuilder.append("ON acm.cust_id = kd.cust_id ");
			queryBuilder.append("WHERE acm.account_no = ? AND acm.cust_id = ? ");
					
			System.out.println(queryBuilder.toString());
			List<CloseAccountMaster> listOfClouseAccountMaster = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<CloseAccountMaster>(CloseAccountMaster.class), new Object[] {
							closeAccountMaster.getStrAccountNumber(),
							closeAccountMaster.getStrCustId()
					});

			if (listOfClouseAccountMaster != null && listOfClouseAccountMaster.size() > 0) {
				return listOfClouseAccountMaster.get(0);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public CloseAccountMaster getCloseAccountMasterDetails(CloseAccountMaster closeAccountMaster) {
		try 
		{
			Criteria criteria = createEntityCriteria();
			if(closeAccountMaster.getStrAccountNumber() != null && closeAccountMaster.getStrAccountNumber().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strAccountNumber",closeAccountMaster.getStrAccountNumber()));
			}
			
			List<CloseAccountMaster> closeAccountMasterList = (List<CloseAccountMaster>) criteria.list();
			if (closeAccountMasterList !=null && closeAccountMasterList.size() > 0) 
			{
				return closeAccountMasterList.get(0);
			}
		}
		catch (Exception e) 
		{
			System.out.println("CloseAccountMasterDaoImpl.getCloseAccountMasterDetails()"+e);
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public CloseAccountMaster getCloseAccountMasterByAccountNumber(CloseAccountMaster closeAccountMaster) {
		try {
			StringBuilder queryBuilder = new StringBuilder("SELECT closure_req_date as strClouserReqDate, closure_req_time as strClouserReqTime, ");
			queryBuilder.append("account_type AS strAccountType,account_no AS StrAccountNumber, account_holder_name as accountHolderName, ");
			queryBuilder.append("cust_id as strCustId,maker_user_id AS makerUserId ");
			queryBuilder.append("from account_close_master ");
			queryBuilder.append("WHERE account_no= ? ");
			

			System.out.println(queryBuilder.toString());
			List<CloseAccountMaster> listOfClouseAccountMaster = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<CloseAccountMaster>(CloseAccountMaster.class), new Object[] {
							closeAccountMaster.getStrAccountNumber(),
					});

			if (listOfClouseAccountMaster != null && listOfClouseAccountMaster.size() > 0) {
				return listOfClouseAccountMaster.get(0);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<AccountMaster> getLinkAccountList(AccountMaster accountMaster) {
			try {
				StringBuilder queryBuilder = new StringBuilder("SELECT am.account_type As strAccountType ,am.account_number AS strAccountNumber,am.status AS strStatus,am.closing_balance AS strClosingBalance FROM  account_master AS am WHERE am.cust_id='"+accountMaster.getStrCustId()+"'");
			
				List<AccountMaster> listOfAccountType = jdbcTemplate.query(queryBuilder.toString(),
						new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class), new Object[] {
							
						});

				if (listOfAccountType != null && listOfAccountType.size() > 0) {
					
					return listOfAccountType;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return null;
		}
	}


