package ams.cms.txn.handler;

import ams.cms.config.TransactionConfig;

public interface AccountValidator
{
		TransactionConfig validateAccountStatus(TransactionConfig transactionConfig);
}
