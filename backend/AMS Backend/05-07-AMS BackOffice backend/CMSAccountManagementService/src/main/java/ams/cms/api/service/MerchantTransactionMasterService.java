package ams.cms.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.request.MerchantTransactionMasterDTO;
import ams.cms.api.response.MerchantTxnPGReqRes;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@Service
public interface MerchantTransactionMasterService
{
	ProcessResponse saveMerchantTxnMasterData(MerchantTransactionMaster merchantTxnMastger);
	
	ProcessResponse getMerchantTxmMasterDataByAccountNumber(MerchantTransactionMaster merchantTxnMastger);

	List<MerchantTransactionMaster> updateMerchantTxnSettled(MerchantTransactionMaster merchantTxnMastger);

	ProcessResponse verifyMerchantTransactions(MerchantTransactionMasterDTO merchantTransactionMasterDto);

	ProcessResponse verifyMerchantTransactionsNew(MerchantTransactionMasterDTO merchantTransactionMasterDto);
	
	ProcessResponse CreateMerchantTransactionCollectedPaginationResponse(MerchantTransactionMaster merchantTxnMaster);
	
	ProcessResponse CreateMerchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTxnMaster);
	
	ProcessResponse processMerchantTransactionBulkData(List<MerchantTxnPGReqRes> merchantTxnPGReqResList);
	
	
	ProcessResponse getMerchantTxnMasterByTillAccountNumber(MerchantTransactionMaster merchantTransactionMaster);
		
	ProcessResponse getAllMerchantTxnMasterByTillAccountNumber(MerchantTransactionMaster merchantTransactionMaster);
	
	ProcessWebResponse getMerchantTxnSearch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);

	ProcessWebResponse getMerchantTxnPaginationData(MerchantTransactionMaster merchantTransactionMaster, String pageno,
			String rwcount);

	ProcessWebResponse getTillManagerTxnSearch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);

	ProcessWebResponse merchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTransactionMaster,
			String pageno, String rwcount);
}
