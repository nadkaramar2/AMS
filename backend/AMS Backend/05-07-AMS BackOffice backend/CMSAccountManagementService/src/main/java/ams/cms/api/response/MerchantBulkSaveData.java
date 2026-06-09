package ams.cms.api.response;

import java.io.Serializable;

import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TierAccountMaster;

public class MerchantBulkSaveData implements Serializable 
{
	private static final long serialVersionUID = 1L;

	AccountCreation toAccountCreation = new AccountCreation();
	AccountStatement toAccountStatement = new AccountStatement();
	AccountTranMaster accountTranMaster = new AccountTranMaster();
	TierAccountMaster tierAccountMaster = new TierAccountMaster();
	GLAccountStatement toGLAccountStatement = new GLAccountStatement();
	GLAccountStatement fromGLAccountStatement = new GLAccountStatement();
	GLAccountTypeMaster toGLAccountTypeMaster = new GLAccountTypeMaster();
	GLAccountTypeMaster fromGLAccountTypeMaster = new GLAccountTypeMaster();
	MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();	
	
	public GLAccountTypeMaster getFromGLAccountTypeMaster() {
		return fromGLAccountTypeMaster;
	}
	public void setFromGLAccountTypeMaster(GLAccountTypeMaster fromGLAccountTypeMaster) {
		this.fromGLAccountTypeMaster = fromGLAccountTypeMaster;
	}
	public GLAccountTypeMaster getToGLAccountTypeMaster() {
		return toGLAccountTypeMaster;
	}
	public void setToGLAccountTypeMaster(GLAccountTypeMaster toGLAccountTypeMaster) {
		this.toGLAccountTypeMaster = toGLAccountTypeMaster;
	}
	public AccountCreation getToAccountCreation() {
		return toAccountCreation;
	}
	public void setToAccountCreation(AccountCreation toAccountCreation) {
		this.toAccountCreation = toAccountCreation;
	}
	public GLAccountStatement getFromGLAccountStatement() {
		return fromGLAccountStatement;
	}
	public void setFromGLAccountStatement(GLAccountStatement fromGLAccountStatement) {
		this.fromGLAccountStatement = fromGLAccountStatement;
	}
	public AccountStatement getToAccountStatement() {
		return toAccountStatement;
	}
	public void setToAccountStatement(AccountStatement toAccountStatement) {
		this.toAccountStatement = toAccountStatement;
	}
	public GLAccountStatement getToGLAccountStatement() {
		return toGLAccountStatement;
	}
	public void setToGLAccountStatement(GLAccountStatement toGLAccountStatement) {
		this.toGLAccountStatement = toGLAccountStatement;
	}
	public AccountTranMaster getAccountTranMaster() {
		return accountTranMaster;
	}
	public void setAccountTranMaster(AccountTranMaster accountTranMaster) {
		this.accountTranMaster = accountTranMaster;
	}
	public TierAccountMaster getTierAccountMaster() {
		return tierAccountMaster;
	}
	public void setTierAccountMaster(TierAccountMaster tierAccountMaster) {
		this.tierAccountMaster = tierAccountMaster;
	}
	public MerchantTransactionMaster getMerchantTransactionMaster() {
		return merchantTransactionMaster;
	}
	public void setMerchantTransactionMaster(MerchantTransactionMaster merchantTransactionMaster) {
		this.merchantTransactionMaster = merchantTransactionMaster;
	}
}
