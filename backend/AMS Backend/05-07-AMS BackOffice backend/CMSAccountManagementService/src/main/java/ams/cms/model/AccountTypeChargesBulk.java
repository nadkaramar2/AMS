package ams.cms.model;

import java.util.ArrayList;
import java.util.List;

public class AccountTypeChargesBulk 
{
	private static final long serialVersionUID = 1L;
	public int id;
	public List<AccountTypeCharges> AccountTypeChargesBulkData = new ArrayList<>();
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public List<AccountTypeCharges> getAccountTypeChargesBulkData() {
		return AccountTypeChargesBulkData;
	}
	public void setAccountTypeChargesBulkData(List<AccountTypeCharges> accountTypeChargesBulkData) {
		AccountTypeChargesBulkData = accountTypeChargesBulkData;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
