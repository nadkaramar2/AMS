package ams.cms.api.response;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class DashboardResponse implements Serializable
{

	private static final long serialVersionUID = 1L;
	
	private String code;
	public String totalTxnKeywordCount;
	private String status;
	private String message;
	private String count;
	
	private String totalCreditTxnCount;
	private String totalCreditTxnAmount;
	private String totalDebitTxnAmount;
	private String totalDebitTxnCount;
	private String totalSuccessTxnCount;
	private String totalSuccessTxnEntries;
	
	private DashboardInternalDTO transactionDataRefrence;
	
	List<DashboardTransactionTypeResponse> transactionTypeResponse = new ArrayList<>();
	
	//@Transient
	//DashboardTransactionTypeResponse transactionType  = new DashboardTransactionTypeResponse();
	
	@Transient
	private DashboardTransactionTypeResponse transactionType;
	
	private DashboardTallyResponse dashboardTallyResponse;
	
	public DashboardTallyResponse getDashboardTallyResponse() {
		return dashboardTallyResponse;
	}

	public void setDashboardTallyResponse(DashboardTallyResponse dashboardTallyResponse) {
		this.dashboardTallyResponse = dashboardTallyResponse;
	}

	public DashboardTransactionTypeResponse getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(DashboardTransactionTypeResponse transactionType) {
		this.transactionType = transactionType;
	}

	public String getTotalTxnKeywordCount() {
		return totalTxnKeywordCount;
	}

	public void setTotalTxnKeywordCount(String totalTxnKeywordCount) {
		this.totalTxnKeywordCount = totalTxnKeywordCount;
	}
	
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}
	Map<String, Object> data = new HashMap<>();	
	public Map<String, Object> getData() {
		return data;
	}

	public void setData(Map<String, Object> data) {
		this.data = data;
	}
	
	
	Map<String, Object> map = new HashMap<>();	
	public Map<String, Object> getMap() {
		return map;
	}
	public void setMap(Map<String, Object> map) {
		this.map = map;
	}

	
	List<Map<String,Object>> dataList = new ArrayList<>();
	
	public List<Map<String, Object>> getDataList() {
		return dataList;
	}

	public void setDataList(List<Map<String, Object>> dataList) {
		this.dataList = dataList;
	}

	public String getTotalCreditTxnCount() {
		return totalCreditTxnCount;
	}

	public void setTotalCreditTxnCount(String totalCreditTxnCount) {
		this.totalCreditTxnCount = totalCreditTxnCount;
	}

	public String getTotalCreditTxnAmount() {
		return totalCreditTxnAmount;
	}

	public void setTotalCreditTxnAmount(String totalCreditTxnAmount) {
		this.totalCreditTxnAmount = totalCreditTxnAmount;
	}

	public String getTotalDebitTxnAmount() {
		return totalDebitTxnAmount;
	}

	public void setTotalDebitTxnAmount(String totalDebitTxnAmount) {
		this.totalDebitTxnAmount = totalDebitTxnAmount;
	}

	public String getTotalDebitTxnCount() {
		return totalDebitTxnCount;
	}

	public void setTotalDebitTxnCount(String totalDebitTxnCount) {
		this.totalDebitTxnCount = totalDebitTxnCount;
	}

	public String getTotalSuccessTxnCount() {
		return totalSuccessTxnCount;
	}

	public void setTotalSuccessTxnCount(String totalSuccessTxnCount) {
		this.totalSuccessTxnCount = totalSuccessTxnCount;
	}

	public DashboardInternalDTO getTransactionDataRefrence() {
		return transactionDataRefrence;
	}

	public void setTransactionDataRefrence(DashboardInternalDTO transactionDataRefrence) {
		this.transactionDataRefrence = transactionDataRefrence;
	}

	public List<DashboardTransactionTypeResponse> getTransactionTypeResponse() {
		return transactionTypeResponse;
	}

	public void setTransactionTypeResponse(List<DashboardTransactionTypeResponse> transactionTypeResponse) {
		this.transactionTypeResponse = transactionTypeResponse;
	}

	public String getTotalSuccessTxnEntries() {
		return totalSuccessTxnEntries;
	}

	public void setTotalSuccessTxnEntries(String totalSuccessTxnEntries) {
		this.totalSuccessTxnEntries = totalSuccessTxnEntries;
	}
	

}
