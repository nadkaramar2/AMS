package ams.cms.handler;

import ams.cms.model.TxnReqRes;

public interface LoadMasterHandler 
{
	TxnReqRes processTransactionToLoadBalance(TxnReqRes txnReqRes) throws Exception ;

}
