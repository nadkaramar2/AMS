package ams.cms.dao.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardTransactionTypeResponse;
import ams.cms.dao.TransactionTypeDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessWebResponse;

@Repository
public class TransactionTypeDaoImpl extends AbstractGenericDao<TransactionTypeModel> implements TransactionTypeDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(TransactionTypeDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings("unchecked")
	@Override
	public TransactionTypeModel getTransactionTypeMaster(TransactionTypeModel transactionTypeModel)
	{
		try
		{
			Criteria criteria = createEntityCriteria();
			if (transactionTypeModel.getStrTxnTypeKeyWord()!=null && transactionTypeModel.getStrTxnTypeKeyWord().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strTxnTypeKeyWord", transactionTypeModel.getStrTxnTypeKeyWord()));
			}
			if (transactionTypeModel.getStrProcessingCode()!=null && transactionTypeModel.getStrProcessingCode().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strProcessingCode", transactionTypeModel.getStrProcessingCode()));
			}
			if (transactionTypeModel.getStrTxnTypeId()!=null && transactionTypeModel.getStrTxnTypeId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strTxnTypeId", transactionTypeModel.getStrProcessingCode()));
			}
			
			List<TransactionTypeModel> transactionTypeModels = (List<TransactionTypeModel>) criteria.list();
			if (transactionTypeModels !=null && transactionTypeModels.size() > 0) 
			{
				return transactionTypeModels.get(0);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@SuppressWarnings("deprecation")
	@Override
	public String getTranTypeByProcessinCode(String proceessingCode) {
		try 
		{
			String txnType = this.jdbcTemplate.queryForObject("select txn_type_keyword from transaction_type_master where processing_code = ?",
					new Object[] { proceessingCode }, String.class);
			System.out.println("txnType::" + txnType);
			return txnType;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
		}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List<TransactionTypeModel> getTransactionTypeData(TransactionTypeModel transactionTypeModel) 
	{
		try 
		{
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT ttm.txn_type_id AS strTxnTypeId,ttm.txn_type_description AS strTxnTypeDescrp, ");
			sqlQuery.append("ttm.txn_type_keyword AS strTxnTypeKeyWord,ttm.processing_code AS strProcessingCode, ");
			sqlQuery.append("CONCAT(ttm.gl_account_type,'-',ttm.gl_account_no) AS strGLAccountType ");
			sqlQuery.append("FROM transaction_type_master ttm ");
			
			List<TransactionTypeModel> transactiontTypeModel = this.jdbcTemplate.query(sqlQuery.toString(),
				(RowMapper) new BeanPropertyRowMapper(TransactionTypeModel.class),
				new Object[] 
				{
				}
			);
			return transactiontTypeModel;
		} 
		catch (Exception e) {
		//	amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public boolean isTransactionTypeAlreadyExist(TransactionTypeModel transactionTypeModel) {
		try
		{
			String sql = "SELECT count(*) AS count FROM transaction_type_master "
					+ "WHERE txn_type_id = ? OR txn_type_keyword = ? OR processing_code = ?  ";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] 
					{ transactionTypeModel.getStrTxnTypeId(),
							transactionTypeModel.getStrTxnTypeKeyWord(),
							transactionTypeModel.getStrProcessingCode(),
							});
			return count > 0;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean isGLAccountTypeExist(TransactionTypeModel transactionTypeModel) 
	{
		try
		{
			String sql = "SELECT count(*) AS count FROM transaction_type_master "
					+ "WHERE  gl_account_type = ? OR gl_account_no = ? ";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] 
					{ 
						transactionTypeModel.getStrGLAccountType(),
						transactionTypeModel.getStrGLAccountNo()});
			return count > 0;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return false;
	}
	
	@Override
	public TransactionTypeModel getGlAccountNoByTxnKeyword(TransactionTypeModel transactionTypeModel)
	{
		TransactionTypeModel respTransactionTypeModel = null;
		try 
		{
			amsLogger.writeInfoLog("In getGlAccountNoByTxnKeyword transactionTypeModel::["+transactionTypeModel+"]");
			if (transactionTypeModel == null)
			{
				return null;
			}
			if(transactionTypeModel.getStrTxnTypeKeyWord() == null) {
				return null;
			}
			String txnType = transactionTypeModel.getStrTxnTypeKeyWord().trim();			
			amsLogger.writeInfoLog("In getGlAccountNoByTxnKeyword txnType::["+txnType+"]");
			
			StringBuilder sql = new StringBuilder("SELECT ttm.txn_type_id AS strTxnTypeId, ttm.txn_type_description AS strTxnTypeDescrp, ");
			sql.append("ttm.gl_account_type AS strGLAccountType, ttm.gl_account_no AS strGLAccountNumber from ");
			sql.append("transaction_type_master AS ");
			sql.append("ttm WHERE ttm.txn_type_keyword LIKE '%"+txnType+"%'");
			
			List<TransactionTypeModel> transactionTypeModelwithGl  = jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<TransactionTypeModel>(TransactionTypeModel.class), new Object[] {});
			if(transactionTypeModelwithGl != null)
			{
				//return transactionTypeModelwithGl.get(0);
				respTransactionTypeModel = transactionTypeModelwithGl.get(0);
			}
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		amsLogger.writeInfoLog("In getGlAccountNoByTxnKeyword respTransactionTypeModel::["+respTransactionTypeModel+"]");
		return respTransactionTypeModel;
	}
	
	// Added by Pramod Shirke to getData.
	@Override
	public TransactionTypeModel getTransactionTypeMasterDetailData(TransactionTypeModel transactionTypeModel) {
		
		TransactionTypeModel respTransactionTypeModel = null;
		
		try
		{
			amsLogger.writeInfoLog("In getGlAccountNoByTxnKeyword transactionTypeModel::["+transactionTypeModel+"]");
			if (transactionTypeModel == null)
			{
				return null;
			}
			if(transactionTypeModel.getStrTxnTypeKeyWord() == null) {
				return null;
			}
			String txnType = transactionTypeModel.getStrTxnTypeKeyWord().trim();			
			amsLogger.writeInfoLog("In getGlAccountNoByTxnKeyword txnType::["+txnType+"]");
			
			StringBuilder sql = new StringBuilder("SELECT txn.participant_id AS strParticipantId ");
			sql.append(",txn.txn_type_id AS strTxnTypeId "); 
			sql.append(",txn.txn_type_description AS strTxnTypeDescrp "); 
			sql.append(",txn.txn_type_keyword AS strTxnTypeKeyWord  "); 
			sql.append(",txn.processing_code AS strProcessingCode  "); 
			sql.append(",txn.gl_account_type AS strGLAccountType "); 
			sql.append(",txn.gl_account_no AS strGLAccountNo "); 
			sql.append(",txn.is_amt_zero AS isZeroAmountAllow "); 
			sql.append(",txn.is_stage2_txn AS isStage2Txn "); 
			sql.append(",txn.is_stage3_txn AS isStage3Txn "); 
			sql.append(",txn.is_processor_applicable AS processorApplicable "); 
			sql.append(",txn.is_txn_batch_required AS isTxnBatchRequired "); 
			sql.append(",txn.is_stage2_control_transfer_in AS isStage2ControlTransferIn "); 
			sql.append(",txn.is_stage3_control_transfer_in AS isStage3ControlTransferIn ");
			sql.append(",txn.is_process_batch_required AS isProcessBatchRequired ");
			sql.append(",txn.is_stage2_txn_posting_at_bank AS isStage2TxnPostingAtBank ");
			sql.append(",txn.is_stage3_txn_posting_at_bank AS isStage3TxnPostingAtBank ");
			sql.append(",txn.is_stage2_txn_posting_at_ams AS isStage2TxnPostingAms ");
			sql.append(",txn.is_stage3_txn_posting_at_ams AS isStage3TxnPostingAms ");
			
			
			
			//-- added by pramod
			sql.append(",txn.is_merchant_txn_allowed AS isMerchantTxnAllowed ");
			sql.append(",txn.is_hold_amount_applicable AS isHoldAmountApplicable ");
			
			sql.append(",txn.is_interest_payable_applicable AS isInterestPayableApplicable ");
			sql.append(",txn.interest_percentage AS interestPercentage ");
			
			
			sql.append(",txn.is_stage2_gl_debit_acc AS isStage2GlDebitAcc ");
			sql.append(",txn.is_stage2_gl_credit_acc AS isStage2GlCreditAcc ");
			//sql.append(",txn.stage2_gl_debit_acc_no AS stage2DebitAccNo ");
			//sql.append(",txn.stage2_gl_credit_acc_no AS stage2CreditAccNo ");
			
			sql.append(",txn.is_stage3_gl_debit_acc AS isStage3GlDebitAcc ");
			sql.append(",txn.is_stage3_gl_credit_acc AS isStage3GlCreditAcc ");
			//sql.append(",txn.stage3_gl_debit_acc_no AS stage3DebitAccNo ");
			//sql.append(",txn.stage3_gl_credit_acc_no AS stage3CreditAccNo ");
			
			sql.append(",txn.stage2_processor_fees_applicable AS stage2ProcessorFeesApplicable ");
			sql.append(",txn.stage2_interest_payable_posting_applicable AS stage2InterestPayablePostingApplicable ");
			sql.append(",txn.is_stage2_release_hold AS stage2HoldRelease ");
			
			sql.append(",txn.stage3_processor_fees_applicable AS stage3ProcessorFeesApplicable ");
			sql.append(",txn.stage3_interest_payable_posting_applicable AS stage3InterestPayablePostingApplicable ");
			sql.append(",txn.is_stage3_release_hold AS stage3HoldRelease ");
			
			sql.append(",txn.is_convenience_applicable AS isConvenienceApplicable ");
			sql.append(",txn.convenience_fee_type AS conveniencefeeType ");
			sql.append(",txn.is_levy_fee_applicable AS isLevyFeeApplicable ");
			sql.append(",txn.levy_fee_type AS levyFeeType ");
			sql.append(",txn.allow_common_montra_id AS allowCommonMontraId " );
			
			// added by pramod 
			
			sql.append(",(	CASE WHEN txn.stage2_bank_debit_gl_account_number = '' THEN '' ");
			sql.append("WHEN txn.stage2_bank_debit_gl_account_number IS NULL THEN '' ");
			sql.append("WHEN txn.stage2_bank_debit_gl_account_number IS NOT NULL ");
			sql.append("THEN ( SELECT CONCAT ( bgatm.account_type ,'-' ,bgatm.account_number ) account_type ");
			sql.append("FROM bank_gl_account_type_master bgatm WHERE account_number = txn.stage2_bank_debit_gl_account_number ) ");
			sql.append("ELSE '' END ) AS stage2BankDebitGlAccountNumber, ");
			
			sql.append("( CASE WHEN txn.stage2_bank_credit_gl_account_number = '' THEN '' ");
			sql.append("WHEN txn.stage2_bank_credit_gl_account_number IS NOT NULL ");
			sql.append("THEN ( SELECT CONCAT ( bgatm.account_type ,'-' ,bgatm.account_number ) account_type FROM bank_gl_account_type_master bgatm ");
			sql.append("WHERE account_number = txn.stage2_bank_credit_gl_account_number ");
			sql.append(") WHEN txn.stage2_bank_credit_gl_account_number IS NULL ");
			sql.append("THEN '' ELSE '' END ) AS stage2BankCredittGlAccountNumber, ");
			
			sql.append("( CASE WHEN txn.stage3_bank_debit_gl_account_number = '' THEN ''  ");
			sql.append("WHEN txn.stage3_bank_debit_gl_account_number IS NULL THEN ''  ");
			sql.append("WHEN txn.stage3_bank_debit_gl_account_number IS NOT NULL ");
			sql.append("THEN ( SELECT CONCAT ( bgatm.account_type ,'-' ,bgatm.account_number) account_type FROM bank_gl_account_type_master bgatm ");
			sql.append("WHERE account_number = txn.stage3_bank_debit_gl_account_number ");
			sql.append(") ELSE '' END ) AS stage3BankDebitGlAccountNumber, ");
			
			sql.append("( CASE WHEN txn.stage3_bank_credit_gl_account_number = '' THEN ''  ");
			sql.append("WHEN txn.stage3_bank_credit_gl_account_number IS NULL THEN '' ");
			sql.append("WHEN txn.stage3_bank_credit_gl_account_number IS NOT NULL ");
			sql.append("THEN ( SELECT CONCAT ( bgatm.account_type ,'-',bgatm.account_number ) account_type ");
			sql.append("FROM bank_gl_account_type_master bgatm WHERE account_number = txn.stage3_bank_credit_gl_account_number ");
			sql.append(") ELSE '' END ) AS stage3BankCreditGlAccountNumber, ");
			
			sql.append("( CASE WHEN txn.stage2_wallet_debit_gl_account_number = '' THEN '' ");
			sql.append("WHEN txn.stage2_wallet_debit_gl_account_number IS NULL THEN '' ");
			sql.append("WHEN txn.stage2_wallet_debit_gl_account_number IS NOT NULL ");
			sql.append("THEN ( SELECT CONCAT ( bgatm.account_type ,'-' ,bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage2_wallet_debit_gl_account_number ) ");
			sql.append("ELSE '' END ) AS stage2WalletDebitGlAccountNumber, ");
			
			sql.append("( CASE WHEN txn.stage2_wallet_credit_gl_account_number = '' THEN ''	 ");
			sql.append("WHEN txn.stage2_wallet_credit_gl_account_number IS NULL THEN '' ");
			sql.append("WHEN txn.stage2_wallet_credit_gl_account_number IS NOT NULL THEN ( SELECT CONCAT ( ");
			sql.append("bgatm.account_type,'-',bgatm.account_number ) account_type FROM gl_account_type_master bgatm ");
			sql.append("WHERE account_number = txn.stage2_wallet_credit_gl_account_number ) ");
			sql.append("ELSE '' END ) AS stage2WalletCreditGlAccountNumber, ");
		   
			sql.append("( CASE WHEN txn.stage3_wallet_debit_gl_account_number = '' THEN '' ");
			sql.append("WHEN txn.stage3_wallet_debit_gl_account_number IS NULL THEN '' ");
			sql.append("WHEN txn.stage3_wallet_debit_gl_account_number IS NOT NULL THEN ( ");
			sql.append("SELECT CONCAT ( bgatm.account_type ,'-' ,bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage3_wallet_debit_gl_account_number) ");
			sql.append("ELSE '' END ) AS stage3WalletDebitGlAccountNumber, ");
			
			sql.append("( CASE WHEN txn.stage3_wallet_credit_gl_account_number = '' THEN '' ");
			sql.append("WHEN txn.stage3_wallet_credit_gl_account_number IS NULL THEN '' ");
			sql.append(" WHEN txn.stage3_wallet_credit_gl_account_number IS NOT NULL THEN ( ");
			sql.append("SELECT CONCAT ( bgatm.account_type ,'-' ,bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage3_wallet_credit_gl_account_number ) ");
			sql.append("ELSE '' END ) AS stage3WalletCreditGlAccountNumber,  ");
			
			sql.append(" ( CASE WHEN txn.stage2_debit_acc_no = '' THEN '' WHEN txn.stage2_debit_acc_no IS NULL THEN '' ");
			sql.append("WHEN txn.is_stage2_gl_debit_acc = 'Y' THEN ( SELECT CONCAT ( bgatm.account_type,'-',bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage2_debit_acc_no ) ");
			sql.append("WHEN (txn.is_stage2_gl_debit_acc = 'N'  ) 	THEN ( txn.stage2_debit_acc_no )	ELSE '' ");
			sql.append("END ) AS stage2DebitAccNo, ");
			
			sql.append(" ( CASE WHEN txn.stage2_credit_acc_no = '' THEN '' WHEN txn.stage2_credit_acc_no IS NULL THEN '' ");
			sql.append("WHEN txn.is_stage2_gl_credit_acc = 'Y' THEN ( SELECT CONCAT ( bgatm.account_type,'-',bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage2_credit_acc_no ) ");
			sql.append("WHEN (txn.is_stage2_gl_credit_acc = 'N'  ) THEN ( txn.stage2_credit_acc_no ) ELSE '' ");
			sql.append("END ) AS stage2CreditAccNo, ");
			
			sql.append(" ( CASE WHEN txn.stage3_debit_acc_no = '' THEN '' WHEN txn.stage3_debit_acc_no IS NULL THEN '' ");
			sql.append("WHEN txn.is_stage3_gl_debit_acc = 'Y' THEN ( SELECT CONCAT ( bgatm.account_type,'-',bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage3_debit_acc_no ) ");
			sql.append("WHEN (txn.is_stage3_gl_debit_acc = 'N'  ) 	THEN ( txn.stage3_debit_acc_no )	ELSE '' ");
			sql.append("END ) AS stage3DebitAccNo, ");
			
			sql.append(" ( CASE WHEN txn.stage3_credit_acc_no = '' THEN '' WHEN txn.stage3_credit_acc_no IS NULL THEN '' ");
			sql.append("WHEN txn.is_stage3_gl_credit_acc = 'Y' THEN ( SELECT CONCAT ( bgatm.account_type,'-',bgatm.account_number ) account_type ");
			sql.append("FROM gl_account_type_master bgatm WHERE account_number = txn.stage3_credit_acc_no ) ");
			sql.append("WHEN (txn.is_stage3_gl_credit_acc = 'N'  ) THEN ( txn.stage3_credit_acc_no ) ELSE '' ");
			sql.append("END ) AS stage3CreditAccNo ");
		
			
			sql.append(",txn.is_control_transfer_in AS isControlTransferIn ");
			sql.append(",txn.is_msc_applicable AS isMscApplicable ,txn.msc_type AS mscType ");
			
			sql.append("FROM ( SELECT participant_id ,txn_type_id ,txn_type_description ,txn_type_keyword ");
			sql.append(",processing_code,gl_account_type,gl_account_no,is_amt_zero,is_stage2_txn ");
			sql.append(",is_stage3_txn,is_processor_applicable,is_txn_batch_required,is_stage2_control_transfer_in ");
			sql.append(",is_stage3_control_transfer_in,is_process_batch_required,is_stage2_txn_posting_at_bank ");
			sql.append(",is_stage3_txn_posting_at_bank,is_stage2_txn_posting_at_ams,is_stage3_txn_posting_at_ams ");
			sql.append(",stage2_bank_debit_gl_account_number,stage2_bank_credit_gl_account_number,stage3_bank_debit_gl_account_number ");
			sql.append(",stage3_bank_credit_gl_account_number,stage2_wallet_debit_gl_account_number,stage2_wallet_credit_gl_account_number ");
			sql.append(",stage3_wallet_debit_gl_account_number,stage3_wallet_credit_gl_account_number,is_control_transfer_in ");
			sql.append(",is_msc_applicable,msc_type,is_merchant_txn_allowed,is_hold_amount_applicable ");
			
			sql.append(",is_stage2_gl_debit_acc,is_stage2_gl_credit_acc,stage2_debit_acc_no,stage2_credit_acc_no ");
			sql.append(",is_stage3_gl_debit_acc,is_stage3_gl_credit_acc,stage3_debit_acc_no,stage3_credit_acc_no ");
			sql.append(",stage2_processor_fees_applicable,stage2_interest_payable_posting_applicable,is_stage2_release_hold ");
			sql.append(",stage3_processor_fees_applicable,stage3_interest_payable_posting_applicable,is_stage3_release_hold ");
			
			sql.append(",is_interest_payable_applicable , interest_percentage , is_convenience_applicable , convenience_fee_type ");
			sql.append(",is_levy_fee_applicable , levy_fee_type , allow_common_montra_id ");
			
			///-------- PRAMOD 
			sql.append(" FROM transaction_type_master WHERE txn_type_keyword ='"+txnType+"' ) txn ");	
			
			List<TransactionTypeModel> transactionTypeModelwithGl  = jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<TransactionTypeModel>(TransactionTypeModel.class), new Object[] {});
			if(transactionTypeModelwithGl != null)
			{
				//return transactionTypeModelwithGl.get(0);
				respTransactionTypeModel = transactionTypeModelwithGl.get(0);
			}
		}
		catch(Exception ex)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(ex));
		}
		// TODO Auto-generated method stub
		return respTransactionTypeModel;
	}
	//

	@SuppressWarnings("unchecked")
	@Override
	public ProcessWebResponse getTxnTypeCreationDataPagination(TransactionTypeModel transactionTypeModel, String pageno,
			int rwcount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try {
			StringBuilder sqlQuery=new StringBuilder(" SELECT (SELECT COUNT(*) from transaction_type_master ) AS strTotalCount,");
			sqlQuery.append(" ttm.txn_type_id AS strTxnTypeId,ttm.txn_type_description AS strTxnTypeDescrp, ");
			sqlQuery.append("ttm.txn_type_keyword AS strTxnTypeKeyWord,ttm.processing_code AS strProcessingCode, ");
			sqlQuery.append("CONCAT(ttm.gl_account_type,'-',ttm.gl_account_no) AS strGLAccountType ");
			sqlQuery.append("FROM transaction_type_master ttm ");
			sqlQuery.append("order by ttm.id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			System.out.println(sqlQuery);
			
			List<TransactionTypeModel> transactiontTypeModel = this.jdbcTemplate.query(sqlQuery.toString(),
					(RowMapper) new BeanPropertyRowMapper(TransactionTypeModel.class),
					new Object[] { });
			if (transactiontTypeModel.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setStatus("Failed");
				processResponse.setCode("E0000");
			}
		  else {
			     processResponse.setCode("S0000");
			    processResponse.setTransactionTypeModel(transactiontTypeModel);
				processResponse.setTotalElementsSize(transactiontTypeModel.get(0).getStrTotalCount());
				return processResponse;
			}
		 
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

	@Override
	public boolean isProcessCodeAlreadyExist(TransactionTypeModel transactionTypeModel)
	{
		try 
		{
		    String sql = "SELECT COUNT(*) FROM transaction_type_master AS ttym WHERE ttym.processing_code = '" + transactionTypeModel.getStrProcessingCode() + "'";
		    long count = jdbcTemplate.queryForObject(sql, Long.class, new Object[] { });

		    return count > 0;
		} catch (Exception e) 
		{
		    e.printStackTrace();
		}
		return false;
	}
	
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - Start
	
		@Override
		public int updateTranMasterFields(TransactionTypeModel transactionTypeModel) 
		{
			int count = 0;
			try
			{
				List<Object> objectList = new ArrayList<Object>();
				
				StringBuilder queryBuilder = new StringBuilder("UPDATE transaction_type_master SET ");
				
				if (transactionTypeModel.getStrGLAccountType() != null && transactionTypeModel.getStrGLAccountType().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("gl_account_type = ").append("?");
					
					transactionTypeModel.setStrGLAccountNo(transactionTypeModel.getStrGLAccountType().split("-")[1]);
					transactionTypeModel.setStrGLAccountType(transactionTypeModel.getStrGLAccountType().split("-")[0]);
					
					objectList.add(transactionTypeModel.getStrGLAccountType());
				}
				else 
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("gl_account_type = ").append("?");
					transactionTypeModel.setStrGLAccountType("");
					objectList.add(transactionTypeModel.getStrGLAccountType());
				}
				
				if (transactionTypeModel.getStrGLAccountNo() != null && transactionTypeModel.getStrGLAccountNo().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("gl_account_no = ").append("?");
					objectList.add(transactionTypeModel.getStrGLAccountNo());
				}
				else 
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("gl_account_no = ").append("?");
					transactionTypeModel.setStrGLAccountNo("");
					objectList.add(transactionTypeModel.getStrGLAccountNo());
				}
				
				
				if (transactionTypeModel.getIsZeroAmountAllow() != null && transactionTypeModel.getIsZeroAmountAllow().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_amt_zero = ").append("?");
					objectList.add(transactionTypeModel.getIsZeroAmountAllow());
				}
				if (transactionTypeModel.getIsMscApplicable() != null && transactionTypeModel.getIsMscApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_msc_applicable = ").append("?");
					objectList.add(transactionTypeModel.getIsMscApplicable());
				}
				
				if(transactionTypeModel.getMscType() !=null && transactionTypeModel.getMscType().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("msc_type = ").append("?");
					objectList.add(transactionTypeModel.getMscType());
				}
				else {	
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("msc_type = ").append("?");
					transactionTypeModel.setMscType("");
					objectList.add(transactionTypeModel.getMscType());
				}
				
				if(transactionTypeModel.getIsStage2Txn() != null && transactionTypeModel.getIsStage2Txn().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_txn = ").append("?");
					objectList.add(transactionTypeModel.getIsStage2Txn());
				}
				if (transactionTypeModel.getIsStage3Txn() != null && transactionTypeModel.getIsStage3Txn().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_txn = ").append("?");
					objectList.add(transactionTypeModel.getIsStage3Txn());
				}
				
				if (transactionTypeModel.getIsTxnBatchRequired() != null && transactionTypeModel.getIsTxnBatchRequired().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_txn_batch_required = ").append("?");
					objectList.add(transactionTypeModel.getIsTxnBatchRequired());
				}
				
				if(transactionTypeModel.getIsStage2ControlTransferIn() != null )
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_control_transfer_in = ").append("?");
					objectList.add(transactionTypeModel.getIsStage2ControlTransferIn());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_control_transfer_in = ").append("?");
					transactionTypeModel.setIsStage2ControlTransferIn("");
					objectList.add(transactionTypeModel.getIsStage2ControlTransferIn());
				}
				
				if (transactionTypeModel.getIsStage3ControlTransferIn() != null && transactionTypeModel.getIsStage3ControlTransferIn().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_control_transfer_in = ").append("?");
					objectList.add(transactionTypeModel.getIsStage3ControlTransferIn());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_control_transfer_in = ").append("?");
					transactionTypeModel.setIsStage3ControlTransferIn("");
					objectList.add(transactionTypeModel.getIsStage3ControlTransferIn());
				}
				
				if (transactionTypeModel.getIsProcessBatchRequired() !=null && transactionTypeModel.getIsProcessBatchRequired().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_process_batch_required = ").append("?");
					objectList.add(transactionTypeModel.getIsProcessBatchRequired());
				}
				if (transactionTypeModel.getIsStage2TxnPostingAtBank() !=null && transactionTypeModel.getIsStage2TxnPostingAtBank().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_txn_posting_at_bank = ").append("?");
					objectList.add(transactionTypeModel.getIsStage2TxnPostingAtBank());
				}
				if (transactionTypeModel.getIsStage3TxnPostingAtBank() !=null && transactionTypeModel.getIsStage3TxnPostingAtBank() .trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_txn_posting_at_bank = ").append("?");
					objectList.add(transactionTypeModel.getIsStage3TxnPostingAtBank());
				}
				if (transactionTypeModel.getIsStage2TxnPostingAms() !=null && transactionTypeModel.getIsStage2TxnPostingAms().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_txn_posting_at_ams = ").append("?");
					objectList.add(transactionTypeModel.getIsStage2TxnPostingAms());
				}
				if (transactionTypeModel.getIsStage3TxnPostingAms() !=null && transactionTypeModel.getIsStage3TxnPostingAms().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_txn_posting_at_ams = ").append("?");
					objectList.add(transactionTypeModel.getIsStage3TxnPostingAms());
				}
				
				// Stage2bank
				if (transactionTypeModel.getStage2BankDebitGlAccountNumber() !=null && transactionTypeModel.getStage2BankDebitGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_bank_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2BankDebitGlAccountNumber(transactionTypeModel.getStage2BankDebitGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage2BankDebitGlAccountNumber());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_bank_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2BankDebitGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage2BankDebitGlAccountNumber());
				}
				
				if (transactionTypeModel.getStage2BankCredittGlAccountNumber() !=null && transactionTypeModel.getStage2BankCredittGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_bank_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2BankCredittGlAccountNumber(transactionTypeModel.getStage2BankCredittGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage2BankCredittGlAccountNumber());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_bank_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2BankCredittGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage2BankCredittGlAccountNumber());
				}
				
				if (transactionTypeModel.getStage2WalletDebitGlAccountNumber() !=null && transactionTypeModel.getStage2WalletDebitGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_wallet_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2WalletDebitGlAccountNumber(transactionTypeModel.getStage2WalletDebitGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage2WalletDebitGlAccountNumber());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_wallet_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2WalletDebitGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage2WalletDebitGlAccountNumber());
				}
				
				if (transactionTypeModel.getStage2WalletCreditGlAccountNumber() !=null && transactionTypeModel.getStage2WalletCreditGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_wallet_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2WalletCreditGlAccountNumber(transactionTypeModel.getStage2WalletCreditGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage2WalletCreditGlAccountNumber());
				}
				else {
					
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_wallet_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage2WalletCreditGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage2WalletCreditGlAccountNumber());
				}
				
				// Stage2bank
				// Stage3bank
				if (transactionTypeModel.getStage3BankDebitGlAccountNumber() !=null && transactionTypeModel.getStage3BankDebitGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_bank_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3BankDebitGlAccountNumber(transactionTypeModel.getStage3BankDebitGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage3BankDebitGlAccountNumber());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_bank_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3BankDebitGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage3BankDebitGlAccountNumber());
				}
				
				if (transactionTypeModel.getStage3BankCreditGlAccountNumber() !=null && transactionTypeModel.getStage3BankCreditGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_bank_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3BankCreditGlAccountNumber(transactionTypeModel.getStage3BankCreditGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage3BankCreditGlAccountNumber());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_bank_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3BankCreditGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage3BankCreditGlAccountNumber());
				}
				
				if (transactionTypeModel.getStage3WalletDebitGlAccountNumber() !=null && transactionTypeModel.getStage3WalletDebitGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_wallet_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3WalletDebitGlAccountNumber(transactionTypeModel.getStage3WalletDebitGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage3WalletDebitGlAccountNumber());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_wallet_debit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3WalletDebitGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage3WalletDebitGlAccountNumber());
				}
				
				if (transactionTypeModel.getStage3WalletCreditGlAccountNumber() !=null && transactionTypeModel.getStage3WalletCreditGlAccountNumber().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_wallet_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3WalletCreditGlAccountNumber(transactionTypeModel.getStage3WalletCreditGlAccountNumber().split("-")[1]);
					objectList.add(transactionTypeModel.getStage3WalletCreditGlAccountNumber());
				}else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_wallet_credit_gl_account_number = ").append("?");
					transactionTypeModel.setStage3WalletCreditGlAccountNumber("");
					objectList.add(transactionTypeModel.getStage3WalletCreditGlAccountNumber());
				}
				//---
				if(transactionTypeModel.getProcessorApplicable() !=null && transactionTypeModel.getProcessorApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_processor_applicable = ").append("?");
					objectList.add(transactionTypeModel.getProcessorApplicable());
				}
				//--
				if(transactionTypeModel.getIsMerchantTxnAllowed() !=null && transactionTypeModel.getIsMerchantTxnAllowed().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_merchant_txn_allowed = ").append("?");
					objectList.add(transactionTypeModel.getIsMerchantTxnAllowed());
				}

				if(transactionTypeModel.getIsHoldAmountApplicable() !=null && transactionTypeModel.getIsHoldAmountApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_hold_amount_applicable = ").append("?");
					objectList.add(transactionTypeModel.getIsHoldAmountApplicable());
				}
				
				//-- Added by Pramod 2024
				if(transactionTypeModel.getIsStage2GlCreditAcc() !=null && transactionTypeModel.getIsStage2GlCreditAcc().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_gl_credit_acc = ").append("?");
					objectList.add(transactionTypeModel.getIsStage2GlCreditAcc());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_gl_credit_acc = ").append("?");
					transactionTypeModel.setIsStage2GlCreditAcc("");
					objectList.add(transactionTypeModel.getIsStage2GlCreditAcc());
				}
				
				if(transactionTypeModel.getStage2CreditAccNo() !=null && transactionTypeModel.getStage2CreditAccNo().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_credit_acc_no = ").append("?");
					if(transactionTypeModel.getStage2CreditAccNo().trim().indexOf("-") != -1 )
					{
						transactionTypeModel.setStage2CreditAccNo(transactionTypeModel.getStage2CreditAccNo().split("-")[1]);
					}
					objectList.add(transactionTypeModel.getStage2CreditAccNo());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_credit_acc_no = ").append("?");
					transactionTypeModel.setStage2CreditAccNo("");
					objectList.add(transactionTypeModel.getStage2CreditAccNo());
				}
				
				if(transactionTypeModel.getIsStage2GlDebitAcc() !=null && transactionTypeModel.getIsStage2GlDebitAcc().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_gl_debit_acc = ").append("?");
					objectList.add(transactionTypeModel.getIsStage2GlDebitAcc());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_gl_debit_acc = ").append("?");
					transactionTypeModel.setIsStage2GlDebitAcc("");
					objectList.add(transactionTypeModel.getIsStage2GlDebitAcc());
				}
				
				if(transactionTypeModel.getStage2DebitAccNo() !=null && transactionTypeModel.getStage2DebitAccNo().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_debit_acc_no = ").append("?");
					if(transactionTypeModel.getStage2DebitAccNo().trim().indexOf("-") != -1 )
					{
						transactionTypeModel.setStage2DebitAccNo(transactionTypeModel.getStage2DebitAccNo().split("-")[1]);
					}
					objectList.add(transactionTypeModel.getStage2DebitAccNo());
				}else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_debit_acc_no = ").append("?");
					transactionTypeModel.setStage2DebitAccNo("");
					objectList.add(transactionTypeModel.getStage2DebitAccNo());
				}
				///--------Pramod 
				///--------Pramod 
				if(transactionTypeModel.getIsStage3GlCreditAcc() !=null && transactionTypeModel.getIsStage3GlCreditAcc().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_gl_credit_acc = ").append("?");
					objectList.add(transactionTypeModel.getIsStage3GlCreditAcc());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_gl_credit_acc = ").append("?");
					transactionTypeModel.setIsStage3GlCreditAcc("");
					objectList.add(transactionTypeModel.getIsStage3GlCreditAcc());
				}
				
				if(transactionTypeModel.getIsStage3GlDebitAcc() !=null && transactionTypeModel.getIsStage3GlDebitAcc().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_gl_debit_acc = ").append("?");
					objectList.add(transactionTypeModel.getIsStage3GlDebitAcc());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_gl_debit_acc = ").append("?");
					transactionTypeModel.setIsStage3GlDebitAcc("");
					objectList.add(transactionTypeModel.getIsStage3GlDebitAcc());
				}
				
				if(transactionTypeModel.getStage3CreditAccNo() !=null && transactionTypeModel.getStage3CreditAccNo().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_credit_acc_no = ").append("?");
					if(transactionTypeModel.getStage3CreditAccNo().trim().indexOf("-") != -1 )
					{
						transactionTypeModel.setStage3CreditAccNo(transactionTypeModel.getStage3CreditAccNo().split("-")[1]);
					}
					objectList.add(transactionTypeModel.getStage3CreditAccNo());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_credit_acc_no = ").append("?");
					transactionTypeModel.setStage3CreditAccNo("");
					objectList.add(transactionTypeModel.getStage3CreditAccNo());
				}
				
				
				if(transactionTypeModel.getStage3DebitAccNo() !=null && transactionTypeModel.getStage3DebitAccNo().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_debit_acc_no = ").append("?");
					if(transactionTypeModel.getStage3DebitAccNo().trim().indexOf("-") != -1 )
					{
						transactionTypeModel.setStage3DebitAccNo(transactionTypeModel.getStage3DebitAccNo().split("-")[1]);
					}
					objectList.add(transactionTypeModel.getStage3DebitAccNo());
				}
				else {
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_debit_acc_no = ").append("?");
					transactionTypeModel.setStage3DebitAccNo("");
					objectList.add(transactionTypeModel.getStage3DebitAccNo());
				}
				///--------Pramod 
				
				///--------Pramod 
				if(transactionTypeModel.getStage2ProcessorFeesApplicable() !=null && transactionTypeModel.getStage2ProcessorFeesApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_processor_fees_applicable = ").append("?");
					objectList.add(transactionTypeModel.getStage2ProcessorFeesApplicable());
				}
				if(transactionTypeModel.getStage2InterestPayablePostingApplicable() !=null && transactionTypeModel.getStage2InterestPayablePostingApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage2_interest_payable_posting_applicable = ").append("?");
					objectList.add(transactionTypeModel.getStage2InterestPayablePostingApplicable());
				}
				if(transactionTypeModel.getStage2HoldRelease() !=null && transactionTypeModel.getStage2HoldRelease().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage2_release_hold = ").append("?");
					objectList.add(transactionTypeModel.getStage2HoldRelease());
				}
				//----
				if(transactionTypeModel.getStage3ProcessorFeesApplicable() !=null && transactionTypeModel.getStage3ProcessorFeesApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_processor_fees_applicable = ").append("?");
					objectList.add(transactionTypeModel.getStage3ProcessorFeesApplicable());
				}
				if(transactionTypeModel.getStage3InterestPayablePostingApplicable() !=null && transactionTypeModel.getStage3InterestPayablePostingApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("stage3_interest_payable_posting_applicable = ").append("?");
					objectList.add(transactionTypeModel.getStage3InterestPayablePostingApplicable());
				}
				if(transactionTypeModel.getStage3HoldRelease() !=null && transactionTypeModel.getStage3HoldRelease().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_stage3_release_hold = ").append("?");
					objectList.add(transactionTypeModel.getStage3HoldRelease());
				}
				
				if(transactionTypeModel.getIsInterestPayableApplicable() !=null && transactionTypeModel.getIsInterestPayableApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_interest_payable_applicable = ").append("?");
					objectList.add(transactionTypeModel.getIsInterestPayableApplicable());
				}
				/*if(transactionTypeModel.getInterestPercent() != null && transactionTypeModel.getInterestPercent().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("interest_percentage = ").append("?");
					objectList.add(transactionTypeModel.getInterestPercent());
				}*/
				if(transactionTypeModel.getInterestPercentage() != null )
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("interest_percentage = ").append("?");
					objectList.add(transactionTypeModel.getInterestPercentage());
				}
				
				if(transactionTypeModel.getIsConvenienceApplicable() !=null && transactionTypeModel.getIsConvenienceApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_convenience_applicable = ").append("?");
					objectList.add(transactionTypeModel.getIsConvenienceApplicable());
				}
				
				if(transactionTypeModel.getConveniencefeeType() !=null && transactionTypeModel.getConveniencefeeType().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("convenience_fee_type = ").append("?");
					objectList.add(transactionTypeModel.getConveniencefeeType());
				}
				else {
					
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("convenience_fee_type = ").append("?");
					transactionTypeModel.setConveniencefeeType("");
					objectList.add(transactionTypeModel.getConveniencefeeType());
				}
				
				if(transactionTypeModel.getIsLevyFeeApplicable() !=null && transactionTypeModel.getIsLevyFeeApplicable().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("is_levy_fee_applicable = ").append("?");
					objectList.add(transactionTypeModel.getIsLevyFeeApplicable());
				}
				
				if(transactionTypeModel.getLevyFeeType() !=null && transactionTypeModel.getLevyFeeType().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("levy_fee_type = ").append("?");
					objectList.add(transactionTypeModel.getLevyFeeType());
				}
				else {
					
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("levy_fee_type = ").append("?");
					transactionTypeModel.setLevyFeeType("");
					objectList.add(transactionTypeModel.getLevyFeeType());
				}
				
				if(transactionTypeModel.getAllowCommonMontraId() !=null && transactionTypeModel.getAllowCommonMontraId().trim().length() > 0)
				{
					if (queryBuilder.toString().indexOf("?") != -1)
					{
						queryBuilder.append(",");
					}
					queryBuilder.append("allow_common_montra_id = ").append("?");
					objectList.add(transactionTypeModel.getAllowCommonMontraId());
				}
				
				///--------Pramod 
				
				
				queryBuilder.append(" WHERE txn_type_keyword = ").append("?");
							
				objectList.add(transactionTypeModel.getStrTxnTypeKeyWord());
							
				Object[] object = objectList.toArray();
				
				System.out.println(queryBuilder.toString());
				count = this.jdbcTemplate.update(queryBuilder.toString(), object);
				
				return count;
			}
			catch (Exception e) {
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			return count;
		}
		// Added changes in my branch
		// Added by Pramod Shirke to update tran type master data on 29-12-2023 - End.


		//added by ankit for -dashboard-
		@Override
		public List<Map<String,Object>> getTransactingTransactionType(DashboardRequest dashboardRequest)
		{	
			try
			{
				StringBuilder allQuery = new StringBuilder("SELECT ");
				allQuery.append("ttm.txn_type_keyword AS txnTypeKeyword ,");
				allQuery.append("COALESCE(SUM(atm.transaction_amount) ,0) AS totalTransactionAmouont ,");
				allQuery.append("COUNT(atm.tran_type) AS tranTypeCount, ");
				allQuery.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS totalDebitTxnAmount, ");
				allQuery.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS totalCreditTxnAmount "); 
				allQuery.append("FROM transaction_type_master ttm ");
				allQuery.append("INNER JOIN account_tran_master atm ON ttm.txn_type_keyword = atm.tran_type ");
				allQuery.append("INNER JOIN account_statement ast ON atm.tran_type = ast.txn_type ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					allQuery.append("WHERE local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					allQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				allQuery.append("GROUP BY ttm.txn_type_keyword ");
				List<Map<String,Object>> queryForList = jdbcTemplate.queryForList(allQuery.toString());
				return queryForList;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}
		
		@Override
		public List<Map<String, Object>> getNonTransactingTransactionTypes(DashboardRequest dashboardRequest)
		{	
			try
			{
				StringBuilder subQuery = new StringBuilder("(SELECT ");
				subQuery.append("tran_type FROM account_tran_master  ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					subQuery.append("WHERE local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					subQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				subQuery.append(")");
				
				StringBuilder nonTransactingTypeQuery = new StringBuilder("SELECT ");
				nonTransactingTypeQuery.append("txn_type_keyword as txnTypeKeyword FROM transaction_type_master ");
				nonTransactingTypeQuery.append("WHERE txn_type_keyword NOT IN "+subQuery.toString()+" ");
				
				
				List<Map<String,Object>> queryForList = jdbcTemplate.queryForList(nonTransactingTypeQuery.toString());
				return queryForList;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}
		//added by ankit for -dashboard-

		@Override
		public Integer getTotalCountOfTransactionTypeKeyword()
		{
			StringBuilder countQuery = new StringBuilder("SELECT ");
			countQuery.append("COUNT(txn_type_keyword) FROM transaction_type_master");
			Integer queryForObject = jdbcTemplate.queryForObject(countQuery.toString(), Integer.class);
			return queryForObject;
		}

		@Override
		public Map<String, Object> getTransactionTypeForDashboard(DashboardRequest dashboardRequest)
		{
			try
			{
				StringBuilder allQuery = new StringBuilder("SELECT ");
				allQuery.append("ttm.txn_type_keyword AS txnTypeKeyword ,");
				allQuery.append("COALESCE(SUM(atm.transaction_amount) ,0) AS totalTransactionAmouont ,");
				allQuery.append("COUNT(atm.tran_type) AS tranTypeCount, ");
				allQuery.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS totalDebitTxnAmount, ");
				allQuery.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS totalCreditTxnAmount "); 
				allQuery.append("FROM transaction_type_master ttm ");
				allQuery.append("INNER JOIN account_tran_master atm ON ttm.txn_type_keyword = atm.tran_type ");
				allQuery.append("INNER JOIN account_statement ast ON atm.tran_type = ast.txn_type ");
				
				allQuery.append("WHERE ttm.txn_type_keyword = '"+dashboardRequest.getTxnTypeKeyword().trim() +"'");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					allQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					allQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				System.out.println(allQuery.toString());
				Map<String,Object> queryForList = jdbcTemplate.queryForMap(allQuery.toString());
				return queryForList;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}

		@Override
		public List<Map<String,Object>> getControlAndPoolAccountBalance(DashboardRequest dashboardRequest) {
			try
			{
				StringBuilder allQuery = new StringBuilder("SELECT ");
				allQuery.append("cpam.control_account_balance AS controlAccountBalance, ");
				allQuery.append("cpam.pool_account_balance AS poolAccountBalance ");
				allQuery.append("FROM control_pool_account_master cpam ");
				allQuery.append("WHERE cpam.participant_id = '"+dashboardRequest.getParticipantId()+"'");
				allQuery.append("ORDER BY ");
				allQuery.append("cpam.fetching_date DESC, cpam.fetching_time DESC ");
				allQuery.append("LIMIT 1");
				System.out.println(allQuery.toString());
				List<Map<String,Object>> queryForList = jdbcTemplate.queryForList(allQuery.toString());
				return queryForList;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}
		
		@Override
		public Map<String, Object> getSelectedTransactionTypes(DashboardRequest dashboardRequest)
		{
			try
			{
				StringBuilder allQuery = new StringBuilder("SELECT ");
				allQuery.append("ttm.txn_type_keyword AS txnTypeKeyword ,");
				allQuery.append("COALESCE(SUM(atm.transaction_amount) ,0) AS totalTransactionAmouont ,");
				allQuery.append("COUNT(atm.tran_type) AS tranTypeCount, ");
				allQuery.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS totalDebitTxnAmount, ");
				allQuery.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS totalCreditTxnAmount "); 
				allQuery.append("FROM transaction_type_master ttm ");
				allQuery.append("INNER JOIN account_tran_master atm ON ttm.txn_type_keyword = atm.tran_type ");
				allQuery.append("INNER JOIN account_statement ast ON atm.tran_type = ast.txn_type ");
				
				allQuery.append("WHERE ttm.txn_type_keyword = '"+dashboardRequest.getTxnTypeKeyword().trim() +"'");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					allQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					allQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				System.out.println(allQuery.toString());
				Map<String,Object> queryForList = jdbcTemplate.queryForMap(allQuery.toString());
				return queryForList;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}

		@Override
		public DashboardTransactionTypeResponse getSelectedTransactionTypeByTxnKeyword(DashboardRequest dashboardRequest)
		{
			try
			{
				
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("ttm.txn_type_keyword AS txnTypeKeyword ,");
			allQuery.append("CAST(COALESCE(SUM(atm.transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmouont ,");
			allQuery.append("COUNT(atm.tran_type) AS tranTypeCount, ");
			allQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalDebitTxnAmount, ");
			allQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalCreditTxnAmount "); 
			allQuery.append("FROM transaction_type_master ttm ");
			allQuery.append("INNER JOIN account_tran_master atm ON ttm.txn_type_keyword = atm.tran_type ");
			allQuery.append("INNER JOIN account_statement ast ON atm.tran_type = ast.txn_type ");
			allQuery.append("WHERE ttm.txn_type_keyword = '"+dashboardRequest.getTxnTypeKeyword().trim() +"'");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				allQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				allQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			
			List<DashboardTransactionTypeResponse> selectedTransactionType  = jdbcTemplate.query(allQuery.toString(), new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class), new Object[] {});
				if(selectedTransactionType.isEmpty())
				{
					DashboardTransactionTypeResponse dashboardTransactionTypeResponse = new DashboardTransactionTypeResponse();
					return dashboardTransactionTypeResponse;
				}
				else
				{
					return selectedTransactionType.get(0);
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}

		@Override
		public List<DashboardTransactionTypeResponse> getTransactingTransactionTypesV2(DashboardRequest dashboardRequest) {
			try
			{
				StringBuilder allQuery = new StringBuilder("SELECT ");
				allQuery.append("ttm.txn_type_keyword AS txnTypeKeyword ,");
				allQuery.append("CAST(COALESCE(SUM(atm.transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ,");
				allQuery.append("COUNT(atm.tran_type) AS tranTypeCount, ");
				allQuery.append("CAST(COALESCE(SUM(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END), 0) AS DECIMAL(20, 2)) AS totalDebitTxnAmount, ");
				allQuery.append("CAST(COALESCE(SUM(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END), 0) AS DECIMAL(20, 2)) AS totalCreditTxnAmount "); 
				allQuery.append("FROM transaction_type_master ttm ");
				allQuery.append("INNER JOIN account_tran_master atm ON ttm.txn_type_keyword = atm.tran_type ");
				allQuery.append("INNER JOIN account_statement ast ON atm.tran_type = ast.txn_type ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					allQuery.append("WHERE local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					allQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				allQuery.append("GROUP BY ttm.txn_type_keyword ");
				List<DashboardTransactionTypeResponse> selectedTransactionType  = jdbcTemplate.query(allQuery.toString(), new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class), new Object[] {});
				return selectedTransactionType;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}

		@Override
		public List<DashboardTransactionTypeResponse> getNonTransactingTransactionTypesV2(
				DashboardRequest dashboardRequest)
		{
			try
			{
				StringBuilder subQuery = new StringBuilder("(SELECT ");
				subQuery.append("tran_type FROM account_tran_master  ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					subQuery.append("WHERE local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					subQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				subQuery.append("AND tran_type IS NOT NULL ");
				subQuery.append(")");
				
				StringBuilder nonTransactingTypeQuery = new StringBuilder("SELECT ");
				nonTransactingTypeQuery.append("txn_type_keyword as txnTypeKeyword FROM transaction_type_master ");
				nonTransactingTypeQuery.append("WHERE txn_type_keyword NOT IN "+subQuery.toString()+" ");
				
				
				
				List<DashboardTransactionTypeResponse> selectedTransactionType  = jdbcTemplate.query(nonTransactingTypeQuery.toString(), new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class), new Object[] {});
				
				return selectedTransactionType;
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}

		@Override
		public List<DashboardTransactionTypeResponse> getTransactingTransactionTypesV3(
				DashboardRequest dashboardRequest)
		{
			StringBuilder subQuery1 = new StringBuilder("SELECT ");
			subQuery1.append("tran_type AS txnTypeKeyword ,");
			subQuery1.append("COUNT(tran_type) AS tranTypeCount, ");
			subQuery1.append("CAST(COALESCE(SUM(transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ");
			subQuery1.append("FROM account_tran_master ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery1.append("WHERE local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				subQuery1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			subQuery1.append("GROUP BY tran_type ");
			
			StringBuilder subQuery2 = new StringBuilder("SELECT ");
			subQuery2.append("txn_type AS stmtTxnTypeKeyword,");
			subQuery2.append("COUNT(txn_type) AS stmtTxnTypeKeywordCount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'DEBIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalDebitTxnAmount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'CREDIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalCreditTxnAmount ");
			subQuery2.append("FROM account_statement ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery2.append("WHERE transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				subQuery2.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			subQuery2.append("GROUP BY txn_type ");
			
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("atm.txnTypeKeyword ,");
			allQuery.append("atm.tranTypeCount, ");
			allQuery.append("atm.totalTransactionAmount, ");
			allQuery.append("stmt.stmtTxnTypeKeyword, ");
			allQuery.append("stmt.stmtTxnTypeKeywordCount, ");
			allQuery.append("stmt.totalDebitTxnAmount, ");
			allQuery.append("stmt.totalCreditTxnAmount ");
			allQuery.append("FROM ("+subQuery1.toString()+"");
			allQuery.append(") atm ");
			allQuery.append("JOIN ("+subQuery2.toString()+" ");    
			allQuery.append(") stmt ");
			allQuery.append("ON ");
			allQuery.append("atm.txnTypeKeyword = stmt.stmtTxnTypeKeyword ");
			List<DashboardTransactionTypeResponse> selectedTransactionType = jdbcTemplate.query
					(allQuery.toString(),
					 new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class),
					 new Object[] {} );
			return selectedTransactionType;
		}

		@Override
		public DashboardTransactionTypeResponse getSelectedTransactionTypeByTxnKeywordV3(
				DashboardRequest dashboardRequest) 
		{
			StringBuilder subQuery1 = new StringBuilder("SELECT ");
			subQuery1.append("tran_type AS txnTypeKeyword ,");
			subQuery1.append("COUNT(tran_type) AS tranTypeCount, ");
			subQuery1.append("CAST(COALESCE(SUM(transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ");
			subQuery1.append("FROM account_tran_master ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery1.append("WHERE local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				subQuery1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			subQuery1.append("GROUP BY tran_type ");
			
			StringBuilder subQuery2 = new StringBuilder("SELECT ");
			subQuery2.append("txn_type AS stmtTxnTypeKeyword,");
			subQuery2.append("COUNT(txn_type) AS stmtTxnTypeKeywordCount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'DEBIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalDebitTxnAmount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'CREDIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalCreditTxnAmount ");
			subQuery2.append("FROM account_statement ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery2.append("WHERE transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				subQuery2.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			subQuery2.append("GROUP BY txn_type ");
			
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("atm.txnTypeKeyword ,");
			allQuery.append("atm.tranTypeCount, ");
			allQuery.append("atm.totalTransactionAmount, ");
			allQuery.append("stmt.stmtTxnTypeKeyword, ");
			allQuery.append("stmt.stmtTxnTypeKeywordCount, ");
			allQuery.append("stmt.totalDebitTxnAmount, ");
			allQuery.append("stmt.totalCreditTxnAmount ");
			allQuery.append("FROM ("+subQuery1.toString()+"");
			allQuery.append(") atm ");
			allQuery.append("JOIN ("+subQuery2.toString()+" ");    
			allQuery.append(") stmt ");
			allQuery.append("ON ");
			allQuery.append("atm.txnTypeKeyword = stmt.stmtTxnTypeKeyword ");
			allQuery.append("WHERE atm.txnTypeKeyword = '"+dashboardRequest.getTxnTypeKeyword()+"' ");
			List<DashboardTransactionTypeResponse> selectedTransactionType = jdbcTemplate.query
					( allQuery.toString(),
					  new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class),
					  new Object[] {}
					);
			if(selectedTransactionType.isEmpty())
			{
				DashboardTransactionTypeResponse dashboardTransactionTypeResponse = new DashboardTransactionTypeResponse();
				return dashboardTransactionTypeResponse;
			}
			else
			{
				return selectedTransactionType.get(0);
			}
		}
		
		
		//added by ankit 
		@Override
		public List<DashboardTransactionTypeResponse> getGLTransactingTransactionTypeByTxnKeywordV4(DashboardRequest dashboardRequest) 
		{
			List<DashboardTransactionTypeResponse> selectedTransactionType = new ArrayList<>();
			try
			{
			StringBuilder subQuery1 = new StringBuilder("SELECT ");
			subQuery1.append("tran_type AS txnTypeKeyword ,");
			subQuery1.append("COUNT(tran_type) AS tranTypeCount, ");
			subQuery1.append("CAST(COALESCE(SUM(transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ");
			subQuery1.append("FROM account_tran_master ");
			subQuery1.append("WHERE response_code = '00' ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery1.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				subQuery1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			subQuery1.append("GROUP BY tran_type ");
			
			StringBuilder subQuery2 = new StringBuilder("SELECT ");
			subQuery2.append("gas.tran_type AS glStmtTxnTypeKeyword,");
			subQuery2.append("COUNT(gas.tran_type) AS glStmtTxnTypeKeywordCount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'DEBIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLStmtDebitTxnAmount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'CREDIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLStmtCreditTxnAmount ");
			subQuery2.append("FROM gl_account_statement gas ");
			subQuery2.append("LEFT JOIN account_type_master atm ON gas.account_number= atm.gl_account_no ");
			subQuery2.append("WHERE atm.gl_account_no IS NULL ");
			subQuery2.append("AND gas.tran_type NOT IN ('TIN','TOT') ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery2.append("AND transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				subQuery2.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			subQuery2.append(" GROUP BY tran_type ");
			
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("atm.txnTypeKeyword ,");
			allQuery.append("atm.tranTypeCount, ");
			allQuery.append("atm.totalTransactionAmount, ");
			allQuery.append("stmt.glStmtTxnTypeKeyword, ");
			allQuery.append("stmt.glStmtTxnTypeKeywordCount, ");
			allQuery.append("stmt.totalGLStmtDebitTxnAmount, ");
			allQuery.append("stmt.totalGLStmtCreditTxnAmount ");
			allQuery.append("FROM ("+subQuery1.toString()+"");
			allQuery.append(") atm ");
			allQuery.append("JOIN ("+subQuery2.toString()+" ");    
			allQuery.append(") stmt ");
			allQuery.append("ON ");
			allQuery.append("atm.txnTypeKeyword = stmt.glStmtTxnTypeKeyword ");
			selectedTransactionType = jdbcTemplate.query
					(allQuery.toString(),
					 new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class),
					 new Object[] {} );
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return selectedTransactionType;
			
		}

		@Override
		public List<DashboardTransactionTypeResponse> getGLSelectedTransactionTypeByTxnKeywordV4(DashboardRequest dashboardRequest) 
		{
			StringBuilder subQuery1 = new StringBuilder("SELECT ");
			subQuery1.append("tran_type AS txnTypeKeyword ,");
			subQuery1.append("COUNT(tran_type) AS tranTypeCount, ");
			subQuery1.append("CAST(COALESCE(SUM(transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ");
			subQuery1.append("FROM account_tran_master ");
			subQuery1.append("WHERE response_code = '00' ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery1.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				subQuery1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			subQuery1.append(" GROUP BY tran_type ");
			
			StringBuilder subQuery2 = new StringBuilder("SELECT ");
			subQuery2.append("gas.tran_type AS glStmtTxnTypeKeyword,");
			subQuery2.append("COUNT(gas.tran_type) AS glStmtTxnTypeKeywordCount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'DEBIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLStmtDebitTxnAmount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'CREDIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLStmtCreditTxnAmount ");
			subQuery2.append("FROM gl_account_statement gas ");
			subQuery2.append("LEFT JOIN account_type_master atm ON gas.account_number = atm.gl_account_no ");
			subQuery2.append("WHERE atm.gl_account_no IS NULL ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery2.append("AND transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				subQuery2.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			subQuery2.append(" GROUP BY tran_type ");
			
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("atm.txnTypeKeyword ,");
			allQuery.append("atm.tranTypeCount, ");
			allQuery.append("atm.totalTransactionAmount, ");
			allQuery.append("stmt.glStmtTxnTypeKeyword, ");
			allQuery.append("stmt.glStmtTxnTypeKeywordCount, ");
			allQuery.append("stmt.totalGLStmtDebitTxnAmount, ");
			allQuery.append("stmt.totalGLStmtCreditTxnAmount ");
			allQuery.append("FROM ("+subQuery1.toString()+"");
			allQuery.append(") atm ");
			allQuery.append("JOIN ("+subQuery2.toString()+" ");    
			allQuery.append(") stmt ");
			allQuery.append("ON ");
			allQuery.append("atm.txnTypeKeyword = stmt.glStmtTxnTypeKeyword ");
			allQuery.append("WHERE atm.txnTypeKeyword = '"+dashboardRequest.getTxnTypeKeyword()+"' ");
			List<DashboardTransactionTypeResponse> selectedTransactionType = jdbcTemplate.query
					( allQuery.toString(),
					  new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class),
					  new Object[] {}
					);
//			if(selectedTransactionType.isEmpty())
//			{
//				DashboardTransactionTypeResponse dashboardTransactionTypeResponse = new DashboardTransactionTypeResponse();
//				return dashboardTransactionTypeResponse;
//			}
//			else
//			{
//				return selectedTransactionType.get(0);
//			}
			return selectedTransactionType;
		}

		@Override
		public List<DashboardTransactionTypeResponse> getTransactingTransactionTypesV4(
				DashboardRequest dashboardRequest) {
			StringBuilder subQuery1 = new StringBuilder("SELECT ");
			subQuery1.append("tran_type AS txnTypeKeyword ,");
			subQuery1.append("COUNT(tran_type) AS tranTypeCount, ");
			subQuery1.append("CAST(COALESCE(SUM(transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ");
			subQuery1.append("FROM account_tran_master ");
			subQuery1.append("WHERE response_code = '00' ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery1.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				subQuery1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			subQuery1.append(" GROUP BY tran_type ");
			
			StringBuilder subQuery2 = new StringBuilder("SELECT ");
			subQuery2.append("txn_type AS accStmtTxnTypeKeyword,");
			subQuery2.append("COUNT(txn_type) AS accStmtTxnTypeKeywordCount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'DEBIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccStmtDebitTxnAmount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'CREDIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccStmtCreditTxnAmount ");
			subQuery2.append("FROM account_statement ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery2.append("WHERE transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				subQuery2.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			subQuery2.append(" GROUP BY txn_type ");
			
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("atm.txnTypeKeyword ,");
			allQuery.append("atm.tranTypeCount, ");
			allQuery.append("atm.totalTransactionAmount, ");
			allQuery.append("stmt.accStmtTxnTypeKeyword, ");
			allQuery.append("stmt.accStmtTxnTypeKeywordCount, ");
			allQuery.append("stmt.totalAccStmtDebitTxnAmount, ");
			allQuery.append("stmt.totalAccStmtCreditTxnAmount ");
			allQuery.append("FROM ("+subQuery1.toString()+"");
			allQuery.append(") atm ");
			allQuery.append("JOIN ("+subQuery2.toString()+" ");    
			allQuery.append(") stmt ");
			allQuery.append("ON ");
			allQuery.append("atm.txnTypeKeyword = stmt.accStmtTxnTypeKeyword ");
			List<DashboardTransactionTypeResponse> selectedTransactionType = jdbcTemplate.query
					(allQuery.toString(),
					 new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class),
					 new Object[] {} );
			return selectedTransactionType;
		}

		@Override
		public List<DashboardTransactionTypeResponse> getSelectedTransactionTypeByTxnKeywordV4(
				DashboardRequest dashboardRequest)
		{
			StringBuilder subQuery1 = new StringBuilder("SELECT ");
			subQuery1.append("tran_type AS txnTypeKeyword ,");
			subQuery1.append("COUNT(tran_type) AS tranTypeCount, ");
			subQuery1.append("CAST(COALESCE(SUM(transaction_amount) ,0) AS DECIMAL(20, 2)) AS totalTransactionAmount ");
			subQuery1.append("FROM account_tran_master ");
			subQuery1.append("WHERE response_code = '00' ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery1.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
				subQuery1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
			}
			subQuery1.append(" GROUP BY tran_type ");
			
			StringBuilder subQuery2 = new StringBuilder("SELECT ");
			subQuery2.append("txn_type AS accStmtTxnTypeKeyword,");
			subQuery2.append("COUNT(txn_type) AS accStmtTxnTypeKeywordCount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'DEBIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccStmtDebitTxnAmount, ");
			subQuery2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN txn_mode = 'CREDIT' THEN transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccStmtCreditTxnAmount ");
			subQuery2.append("FROM account_statement ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				subQuery2.append("WHERE transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				subQuery2.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			subQuery2.append(" GROUP BY txn_type ");
			
			StringBuilder allQuery = new StringBuilder("SELECT ");
			allQuery.append("atm.txnTypeKeyword ,");
			allQuery.append("atm.tranTypeCount, ");
			allQuery.append("atm.totalTransactionAmount, ");
			allQuery.append("stmt.accStmtTxnTypeKeyword, ");
			allQuery.append("stmt.accStmtTxnTypeKeywordCount, ");
			allQuery.append("stmt.totalAccStmtDebitTxnAmount, ");
			allQuery.append("stmt.totalAccStmtCreditTxnAmount ");
			allQuery.append("FROM ("+subQuery1.toString()+"");
			allQuery.append(") atm ");
			allQuery.append("JOIN ("+subQuery2.toString()+" ");    
			allQuery.append(") stmt ");
			allQuery.append("ON ");
			allQuery.append("atm.txnTypeKeyword = stmt.accStmtTxnTypeKeyword ");
			allQuery.append("WHERE atm.txnTypeKeyword = '"+dashboardRequest.getTxnTypeKeyword()+"' ");
			List<DashboardTransactionTypeResponse> selectedTransactionType = jdbcTemplate.query
					( allQuery.toString(),
					  new BeanPropertyRowMapper<DashboardTransactionTypeResponse>(DashboardTransactionTypeResponse.class),
					  new Object[] {}
					);
//			if(selectedTransactionType.isEmpty())
//			{
//				DashboardTransactionTypeResponse dashboardTransactionTypeResponse = new DashboardTransactionTypeResponse();
//				return dashboardTransactionTypeResponse;
//			}
//			else
//			{
//				return selectedTransactionType.get(0);
//			}
			return selectedTransactionType;
		}

		@Override
		public ProcessWebResponse getTransactionTypeSearch(String keyword, String pageno, int rwcount) 
		{
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try
			  {
				StringBuilder sqlQuery = new StringBuilder();
				sqlQuery.append("SELECT (SELECT COUNT(*) FROM transaction_type_master ttm  ");
				sqlQuery.append("WHERE ttm.txn_type_id LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.txn_type_description LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.txn_type_keyword LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.processing_code LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.gl_account_type LIKE '%").append(keyword).append("%') AS strTotalCount, ");
				sqlQuery.append("ttm.txn_type_id AS strTxnTypeId,ttm.txn_type_description AS strTxnTypeDescrp,  ");
				sqlQuery.append("ttm.txn_type_keyword AS strTxnTypeKeyWord,ttm.processing_code AS strProcessingCode, ");
				sqlQuery.append("CONCAT(ttm.gl_account_type,'-',ttm.gl_account_no) AS strGLAccountType  ");
				sqlQuery.append("FROM transaction_type_master ttm ");
				sqlQuery.append("WHERE ttm.txn_type_id LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.txn_type_description LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.txn_type_keyword LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.processing_code LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("OR ttm.gl_account_type LIKE '%").append(keyword).append("%' ");
				sqlQuery.append("order by ttm.txn_type_id LIMIT "+pageno+" OFFSET "+rwcount+" ");
				
			    System.out.println(sqlQuery.toString());
			    List<TransactionTypeModel> txnTypeModelSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
			    new BeanPropertyRowMapper<TransactionTypeModel>(TransactionTypeModel.class),
				new Object[] {});
			    if (txnTypeModelSearchlist.isEmpty())
				 {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
				 }
				 else
				 {
						processResponse.setCode("S0000");
						processResponse.setTxnTypeModelSearchlist(txnTypeModelSearchlist);
						processResponse.setTotalElementsSize(txnTypeModelSearchlist.get(0).getStrTotalCount());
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

