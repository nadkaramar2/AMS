package ams.cms.api.response;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import ams.cms.model.APIDataRecord;
import ams.cms.model.AccountTranMaster;

public class TallySinglePageResponse implements Serializable
{

	private static final long serialVersionUID = 1L;
    
	private String code;
	private String status;
	private String message;
	private AccountStatementObj accountStatementObj;
	private List<AccountTranMaster> accountTranMaster = new ArrayList<AccountTranMaster>();
	private APIDataRecord apiDataRecord;
	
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
	public AccountStatementObj getAccountStatementObj() {
		return accountStatementObj;
	}
	public void setAccountStatementObj(AccountStatementObj accountStatementObj) {
		this.accountStatementObj = accountStatementObj;
	}
	public APIDataRecord getApiDataRecord() {
		return apiDataRecord;
	}
	public void setApiDataRecord(APIDataRecord apiDataRecord) {
		this.apiDataRecord = apiDataRecord;
	}
	public List<AccountTranMaster> getAccountTranMaster() {
		return accountTranMaster;
	}
	public void setAccountTranMaster(List<AccountTranMaster> accountTranMaster) {
		this.accountTranMaster = accountTranMaster;
	}
	
}
