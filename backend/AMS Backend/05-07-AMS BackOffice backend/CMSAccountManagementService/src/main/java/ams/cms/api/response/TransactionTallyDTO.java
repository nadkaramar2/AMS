package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;



public class TransactionTallyDTO implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	    private String tableName;
	    private String accountType;
	    private String accountNumber;
	    private BigDecimal txnAmount;
	    private String txnMode;
	    
		public String getTableName() {
			return tableName;
		}
		public void setTableName(String tableName) {
			this.tableName = tableName;
		}
		public String getAccountType() {
			return accountType;
		}
		public void setAccountType(String accountType) {
			this.accountType = accountType;
		}
		public String getAccountNumber() {
			return accountNumber;
		}
		public void setAccountNumber(String accountNumber) {
			this.accountNumber = accountNumber;
		}
		public BigDecimal getTxnAmount() {
			return txnAmount;
		}
		public void setTxnAmount(BigDecimal txnAmount) {
			this.txnAmount = txnAmount;
		}
		public String getTxnMode() {
			return txnMode;
		}
		public void setTxnMode(String txnMode) {
			this.txnMode = txnMode;
		}
	    
    
}
