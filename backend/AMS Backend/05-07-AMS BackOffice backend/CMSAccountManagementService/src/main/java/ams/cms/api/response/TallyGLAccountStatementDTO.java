package ams.cms.api.response;

import java.io.Serializable;
import java.util.ArrayList;

public class TallyGLAccountStatementDTO implements Serializable 
{

	private static final long serialVersionUID = 1L;
	
	private ArrayList<DebitIns> debitArr = new ArrayList<DebitIns>();
	private ArrayList<CreditIns> creditArr = new ArrayList<CreditIns>();
	
	public ArrayList<DebitIns> getDebitArr() {
		return debitArr;
	}
	public void setDebitArr(ArrayList<DebitIns> debitArr) {
		this.debitArr = debitArr;
	}
	public ArrayList<CreditIns> getCreditArr() {
		return creditArr;
	}
	public void setCreditArr(ArrayList<CreditIns> creditArr) {
		this.creditArr = creditArr;
	}	
}
