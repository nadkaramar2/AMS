package ams.cms.config;
  
import ams.cms.model.AccountCreation;
import ams.cms.model.TxnData;
import ams.cms.model.TxnReqRes;
  
public interface TransactionHandler 
{
	void getTransactionData(AccountCreation accountCreation ) throws Exception;
  
	void addTranMasterRequestEntry(TxnReqRes txnReqRes);
	
	void addTranMasterResponseEntry(TxnReqRes txnReqRes);
	
	TxnReqRes processTransaction(TxnReqRes txnReqRes); 
	
	TxnReqRes validationProcess(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes validateTxnLimits(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes validateBalance(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes validateCreditLimits(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes updatesAccountMaster(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes updatesTxnLimits(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes updatesCreditLimits(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes addProcess(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes addCreditCardTxns(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes updateAccountBalance(TxnReqRes txnReqRes, AccountCreation accountCreation);
	
	TxnReqRes addAccountStatmentEntry(TxnReqRes txnReqRes, AccountCreation accountCreation);

	TxnReqRes viewAccountMasterDetails(TxnData txnData); 
}
 