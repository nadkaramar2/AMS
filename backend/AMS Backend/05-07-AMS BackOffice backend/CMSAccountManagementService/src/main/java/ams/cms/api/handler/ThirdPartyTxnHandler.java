package ams.cms.api.handler;

import ams.cms.config.TransactionConfig;
import ams.cms.util.ProcessResponse;

public interface ThirdPartyTxnHandler 
{

	ProcessResponse getThirdPartyBankList(TransactionConfig transactionConfig);
	
	ProcessResponse getThirdPartyAccountName(TransactionConfig transactionConfig);

}
