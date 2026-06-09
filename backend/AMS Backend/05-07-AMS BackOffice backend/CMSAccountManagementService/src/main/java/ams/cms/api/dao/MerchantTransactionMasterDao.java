package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.response.CustomerByAccountResponse;
import ams.cms.util.ProcessWebResponse;

public interface MerchantTransactionMasterDao 
{
	int updateMerchantTxnData(MerchantTransactionMaster merchantTxnMastger);

	List<MerchantTransactionMaster> findAllByAccountNumber(MerchantTransactionMaster merchantTxnMaster);

	List<MerchantTransactionMaster> findByPGTransactionId(MerchantTransactionMaster merchantTransactionMaster);

	boolean isPGTransactionExists(String pgTransactionId);

	List<CustomerByAccountResponse> getAllDataRelatedToTransaction(String strPGTransactionId);

	int[] batchUpdateEntryOfMerchantTransactionsListData(List<MerchantTransactionMaster> updateMerchantTransactionMasterList);
	
	List<MerchantTransactionMaster> findAllCollectedTransactionsByAccountNumber(MerchantTransactionMaster merchantTxnMaster,String offset);
	
	List<MerchantTransactionMaster> findAllSettledTransactionsByAccountNumber(MerchantTransactionMaster merchantTxnMaster,String offset);
	
	int updateMerchantTxnMode(MerchantTransactionMaster merchantTxnMastger);
	
	
	List<MerchantTransactionMaster> findAllCollectedTransactionsByTillAccountNumber(
			MerchantTransactionMaster merchantTransactionMaster, String offset);
		

	List<MerchantTransactionMaster> findAllTransactionsByTillAccountNumber(MerchantTransactionMaster merchantTxnMaster,
			String offset);

	ProcessWebResponse getMerchantTxnSearch(String keyword, String fromDate, String toDate, String pageno, int offset);

	ProcessWebResponse getMerchantTxnPaginationData(MerchantTransactionMaster merchantTransactionMaster, String pageno,
			int offset);

	ProcessWebResponse getTillManagerTxnSearch(String keyword, String fromDate, String toDate, String pageno,
			int offset);

	ProcessWebResponse merchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTransactionMaster,
			String pageno, int offset);
}
