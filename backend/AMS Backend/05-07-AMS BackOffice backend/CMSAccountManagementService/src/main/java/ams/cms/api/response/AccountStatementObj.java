package ams.cms.api.response;

import java.io.Serializable;
import java.util.ArrayList;

public class AccountStatementObj implements Serializable 
{

	private static final long serialVersionUID = 1L;
	 
	private ArrayList<TallyAccountStatementDTO> accountStatement = new ArrayList<TallyAccountStatementDTO>();
    private ArrayList<TallyGLAccountStatementDTO> glAccountStatement = new ArrayList<TallyGLAccountStatementDTO>();
	public ArrayList<TallyAccountStatementDTO> getAccountStatement() {
		return accountStatement;
	}
	public void setAccountStatement(ArrayList<TallyAccountStatementDTO> accountStatement) {
		this.accountStatement = accountStatement;
	}
	public ArrayList<TallyGLAccountStatementDTO> getGlAccountStatement() {
		return glAccountStatement;
	}
	public void setGlAccountStatement(ArrayList<TallyGLAccountStatementDTO> glAccountStatement) {
		this.glAccountStatement = glAccountStatement;
	}	
}



