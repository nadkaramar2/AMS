package ams.cms.services;

import java.util.List;

import ams.cms.model.BankDetails;

public interface BankDetailsService 
{
	List<BankDetails> getAllBankNameList() throws Exception;
	
	BankDetails getBankDetailsInstanceBasedOnParam(BankDetails bankDetails) throws Exception;
}
