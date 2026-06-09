package ams.cms.api.request;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

import ams.cms.api.response.MerchantTransactionToAccount;
import ams.cms.api.response.MerchantTxnPGReqRes;

//created by 'ankit'
public class MerchantTransactionMasterDTO implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private List<MerchantTxnPGReqRes> merchantTxnPGReqRes = new ArrayList<>();
	
	private List<MerchantTransactionToAccount> merchantTransactionAccounts = new ArrayList<>();

	public List<MerchantTransactionToAccount> getMerchantTransactionAccounts() {
		return merchantTransactionAccounts;
	}

	public void setMerchantTransactionAccounts(List<MerchantTransactionToAccount> merchantTransactionAccounts) {
		this.merchantTransactionAccounts = merchantTransactionAccounts;
	}

	public List<MerchantTxnPGReqRes> getMerchantTxnPGReqRes() {
		return merchantTxnPGReqRes;
	}

	public void setMerchantTxnPGReqRes(List<MerchantTxnPGReqRes> merchantTxnPGReqRes) {
		this.merchantTxnPGReqRes = merchantTxnPGReqRes;
	}	
}
