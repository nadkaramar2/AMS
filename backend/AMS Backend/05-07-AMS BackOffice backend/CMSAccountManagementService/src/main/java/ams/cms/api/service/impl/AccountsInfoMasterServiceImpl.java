package ams.cms.api.service.impl;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.AccountsInfoMasterDao;
import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.api.service.AccountsInfoMasterService;
import ams.cms.api.utitlity.Utils;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;


@Service
public class AccountsInfoMasterServiceImpl implements AccountsInfoMasterService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountsInfoMasterServiceImpl.class);
	
	@Autowired
	private AccountsInfoMasterDao accountsInfoMasterDao;
	
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public AccountsInfoMaster addAccountsInfoMaster(AccountsInfoMaster accountsInfoMaster) 
	{
		try 
		{
			accountsInfoMaster.setCreatedDate(Utils.getCurrentDate());
			accountsInfoMasterDao.save(accountsInfoMaster);
			return accountsInfoMaster;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountsInfoMaster;
	}
	
	@Override
	public int updateAccountsInfoMaster(String accountNum, String transactionAmount, String transactionMode, String transactionType, Date txnDate) 
	{
		int count = 0;
		try 
		{
			amsLogger.writeInfoLog("Inside updateAccountsInfoMaster tranMode=["+transactionMode+"] tranType=["+transactionType+"] txnAmount=["+transactionAmount+"]");
			
			AccountsInfoMaster accountsInfoMaster = new AccountsInfoMaster();
			accountsInfoMaster.setAccountNumber(accountNum);
			accountsInfoMaster.setTranMode(transactionMode);
			accountsInfoMaster.setTranType(transactionType);
			accountsInfoMaster.setTxnAmount(transactionAmount);
			
			AccountsInfoMaster oldAccountsInfoMaster = accountsInfoMasterDao.getAccountsInfoMasterInstanceBasedOnAccountNumber(accountsInfoMaster);			
			if (oldAccountsInfoMaster != null && oldAccountsInfoMaster.getAccountNumber() != null && oldAccountsInfoMaster.getAccountNumber().trim().length() > 0) 
			{
				BigDecimal txnAmount = Utils.stringToBigDecimal(transactionAmount);		
				
				AccountsInfoMaster updationAccountsInfoMaster = oldAccountsInfoMaster;
				updationAccountsInfoMaster.setTranType(accountsInfoMaster.getTranType());
				
				BigDecimal oldClosingBalance = oldAccountsInfoMaster.getClosingBalance();				
				if ("Credit".equalsIgnoreCase(transactionMode)) 
				{
					BigDecimal oldFirstCreditAmount = oldAccountsInfoMaster.getFirstCreditAmount();
					if (oldClosingBalance.compareTo(BigDecimal.ZERO) == 0 && oldFirstCreditAmount.compareTo(BigDecimal.ZERO) == 0) 
					{
						updationAccountsInfoMaster.setFirstCreditDate(txnDate);
						updationAccountsInfoMaster.setFirstCreditAmount(txnAmount);
						updationAccountsInfoMaster.setFirstCreditTranType(transactionType);
					}
					
					//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. START
					updationAccountsInfoMaster.setLastCreditTranType(transactionType); 
					// Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. END

					updationAccountsInfoMaster = getCreditUpdatebleFields(updationAccountsInfoMaster, txnDate, txnAmount);
				}
				else 
				{
					BigDecimal oldFirstDebitAmount = oldAccountsInfoMaster.getFirstDebitAmount();
					if (oldClosingBalance.compareTo(BigDecimal.ZERO) > 0d && oldFirstDebitAmount.compareTo(BigDecimal.ZERO) == 0) 
					{
						updationAccountsInfoMaster.setFirstDebitDate(txnDate);
						updationAccountsInfoMaster.setFirstDebitAmount(txnAmount);
						updationAccountsInfoMaster.setFirstDebitTranType(transactionType);
					}
					
					//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. START
					updationAccountsInfoMaster.setLastDebitTranType(transactionType); 
					//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. END
					updationAccountsInfoMaster = getDebitUpdatebleFields(updationAccountsInfoMaster, txnDate, txnAmount);
				}				
				
				count = accountsInfoMasterDao.updateAccountsInfoMaster(updationAccountsInfoMaster);
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}
	
	private AccountsInfoMaster getCreditUpdatebleFields(AccountsInfoMaster accountsInfoMaster, Date currentDate, BigDecimal txnAmount) 
	{
		try 
		{
			BigDecimal updatedClosingBalance = Utils.additionValueResult(accountsInfoMaster.getClosingBalance(), txnAmount);			
			BigDecimal totalCreditTxnAmounts = Utils.additionValueResult(accountsInfoMaster.getTotalCreditTxnAmounts(), txnAmount);
			//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. Start
			BigDecimal totalTxnAmount = Utils.additionValueResult(accountsInfoMaster.getTotalTxnBalance(), txnAmount);
			//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. End
			
			int totalCreditTxnCounts = accountsInfoMaster.getTotalCreditTxnCounts() + 1;
			
			accountsInfoMaster.setTotalCreditTxnAmounts(totalCreditTxnAmounts);
			accountsInfoMaster.setTotalCreditTxnCounts(totalCreditTxnCounts);
			
			accountsInfoMaster.setLastCreditAmount(txnAmount);
			accountsInfoMaster.setLastCreditDate(currentDate);
			
			//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. Start
			accountsInfoMaster.setTotalTxnBalance(totalTxnAmount);
			//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024. End
			
			accountsInfoMaster.setClosingBalance(updatedClosingBalance);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountsInfoMaster;
	}
	
	private AccountsInfoMaster getDebitUpdatebleFields(AccountsInfoMaster accountsInfoMaster, Date currentDate, BigDecimal txnAmount) 
	{
		try 
		{
			BigDecimal updatedClosingBalance = Utils.subtractValueResult(accountsInfoMaster.getClosingBalance(), txnAmount);			
			BigDecimal totalDebitTxnAmounts = Utils.additionValueResult(accountsInfoMaster.getTotalDebitTxnAmounts(), txnAmount);
			BigDecimal totalTxnAmount = Utils.subtractValueResult(accountsInfoMaster.getTotalTxnBalance(), txnAmount); // Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024.
			
			int totalDebitTxnCounts = accountsInfoMaster.getTotalCreditTxnCounts() + 1;
			
			accountsInfoMaster.setTotalDebitTxnAmounts(totalDebitTxnAmounts);
			accountsInfoMaster.setTotalDebitTxnCounts(totalDebitTxnCounts);
			
			accountsInfoMaster.setLastDebitAmount(txnAmount);
			accountsInfoMaster.setLastDebitDate(currentDate);
			
			//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024 Start
			accountsInfoMaster.setTotalTxnBalance(totalTxnAmount);
			//Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024 End
			
			accountsInfoMaster.setClosingBalance(updatedClosingBalance);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountsInfoMaster;
	}
	//added by ankit [start]
	@Override
	public List<AccountsInfoMaster> getMerchantAccountsInfoMasterForSettlement(AccountsInfoMaster accountsInfoMaster) 
	{
		List<AccountsInfoMaster> merchantAccountsInfoMasterForSettlement = new ArrayList<>();
		try 
		{
			merchantAccountsInfoMasterForSettlement = accountsInfoMasterDao.getMerchantAccountsInfoForSettlementByAccountNumber(accountsInfoMaster);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return merchantAccountsInfoMasterForSettlement;
	}

	@Override
	public int updateSettledDataByAccountNumber(AccountsInfoMaster accountsInfoMaster) 
	{
		try 
		{
			AccountsInfoMaster existingAccountsInfoMaster = accountsInfoMasterDao.getAccountsInfoMasterInstanceBasedOnAccountNumber(accountsInfoMaster);
			if (existingAccountsInfoMaster != null)
			{
				Integer totalSettledTxnCount = existingAccountsInfoMaster.getTotalSettledTxnCount();
				Integer newTotalTxnCount = totalSettledTxnCount + 1;
				
				BigDecimal totalSettledAmount = existingAccountsInfoMaster.getTotalSettledAmount();				
				BigDecimal currentTransactionHoldAmount = Utils.stringToBigDecimal(accountsInfoMaster.getTxnAmount()); 
				
				BigDecimal updatedSettledAmount = totalSettledAmount.add(currentTransactionHoldAmount);
				
				accountsInfoMaster.setTotalSettledAmount(updatedSettledAmount);
				accountsInfoMaster.setTotalSettledTxnCount(newTotalTxnCount);
				return accountsInfoMasterDao.updateSettledDataByAccountNumber(accountsInfoMaster);
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}	
	//added by ankit [end]
	
	@Override
	public void createTableEntryForMonth() 
	{
		try 
		{
			YearMonth yearMonth = YearMonth.now();
			String year = String.valueOf(yearMonth.getYear());
			String monthd = String.valueOf(yearMonth.getMonth());
			
			String newTableName = "accounts_info_master_" + monthd.toLowerCase() + year;
			
			// Create a new table structure based on the existing one
			String createTableQuery = "CREATE TABLE " + newTableName + " LIKE accounts_info_master";
			entityManager.createNativeQuery(createTableQuery).executeUpdate();			
			amsLogger.writeInfoLog("---------create table for ACCOUNT INFOR MASTER");
			
			// Copy data from the existing table to the new one
			String insertDataQuery = "INSERT INTO " + newTableName + " SELECT * FROM accounts_info_master";
			entityManager.createNativeQuery(insertDataQuery).executeUpdate();
			
			amsLogger.writeInfoLog("TABLE INSERTED SUCCESSFULLY");
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
    }
	
	// Added by Pramod S [To update total collected balance for merchant txns] on 02-02-2024 -START.
	@Override
	public int updateCollectedBalanceByAccountNumber(AccountsInfoMaster accountsInfoMaster , double txnAmount ) 
	{
		try 
		{
			AccountsInfoMaster existingAccountsInfoMaster = accountsInfoMasterDao.getAccountsInfoMasterInstanceBasedOnAccountNumber(accountsInfoMaster);
			if (existingAccountsInfoMaster != null)
			{
				
				BigDecimal totalCollectedAmount = Utils.additionValueResult(existingAccountsInfoMaster.getTotalCollectedBalance(), BigDecimal.valueOf(txnAmount) );
				accountsInfoMaster.setTotalCollectedBalance(totalCollectedAmount);
				
				return accountsInfoMasterDao.updateCollectedBalanceByAccountNumber(accountsInfoMaster);
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured updateCollectedBalanceByAccountNumber::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	// Added by Pramod S [To update total collected balance for merchant txns] on 02-02-2024 -START.
	
	@Override
	public ProcessWebResponse getAccountsInfoData(AccountsInfoMaster accountsInfoMaster, String pageNo, String rowCount) 
	{
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try 
		{
			int offset = Utils.getOffsetValue(pageNo,rowCount);
			processWebResponse = accountsInfoMasterDao.getAccountsInfoData(accountsInfoMaster, pageNo, offset);
			
			double pageNoVal = Double.parseDouble(pageNo);
			double pageCount = processWebResponse.getTotalElementsSize() / pageNoVal;
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
			return processWebResponse;
	    }
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	
	}

	@Override
	public AccountsInfoMaster getAccountsInfoDataByAccNumber(AccountsInfoMaster accountsInfoMaster) throws Exception {
		return accountsInfoMasterDao.getAccountsInfoDataByAccNumber(accountsInfoMaster);
	}

	@Override
	public ProcessWebResponse getAccountInfoStatementSearch(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = accountsInfoMasterDao.getAccountInfoStatementSearch(keyword ,fromDate,toDate, pageno , rwcount);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
		
	}
		
}
