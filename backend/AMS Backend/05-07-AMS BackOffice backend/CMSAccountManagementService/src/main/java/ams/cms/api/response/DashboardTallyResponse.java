package ams.cms.api.response;

public class DashboardTallyResponse 
{

	private String transactionCount;
	private String talliedCount;
	private String untalliedCount;
	private String untalliedACount;
	private String untalliedTCount;
	private String successCount;
	private String declinedCount;
	
	
	public String getTransactionCount() {
		return transactionCount;
	}
	public void setTransactionCount(String transactionCount) {
		this.transactionCount = transactionCount;
	}
	public String getTalliedCount() {
		return talliedCount;
	}
	public void setTalliedCount(String talliedCount) {
		this.talliedCount = talliedCount;
	}
	public String getUntalliedCount() {
		return untalliedCount;
	}
	public void setUntalliedCount(String untalliedCount) {
		this.untalliedCount = untalliedCount;
	}
	public String getUntalliedACount() {
		return untalliedACount;
	}
	public void setUntalliedACount(String untalliedACount) {
		this.untalliedACount = untalliedACount;
	}
	public String getUntalliedTCount() {
		return untalliedTCount;
	}
	public void setUntalliedTCount(String untalliedTCount) {
		this.untalliedTCount = untalliedTCount;
	}
	public String getSuccessCount() {
		return successCount;
	}
	public void setSuccessCount(String successCount) {
		this.successCount = successCount;
	}
	public String getDeclinedCount() {
		return declinedCount;
	}
	public void setDeclinedCount(String declinedCount) {
		this.declinedCount = declinedCount;
	}
	
	
}
