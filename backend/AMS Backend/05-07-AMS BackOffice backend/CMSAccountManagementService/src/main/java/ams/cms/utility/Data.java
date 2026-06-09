package ams.cms.utility;

import java.io.Serializable;
import java.util.List;

import ams.cms.model.BankDetailsInfo;

public class Data implements Serializable
{
	private static final long serialVersionUID = 1L;

	private List<BankDetailsInfo> banks;
	private String status;

	public List<BankDetailsInfo> getBanks() {
		return banks;
	}

	public void setBanks(List<BankDetailsInfo> banks) {
		this.banks = banks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Data [banks=" + banks + ", status=" + status + "]";
	}
}
