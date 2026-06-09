package ams.cms.services;

public interface RevolvingCreditCardMasterService 
{
	String getGracePeriod(String accountType);
	
	//String getRemainingGracePeriodInDays(RevolvingCreditCardTxnMaster revolvingCreditCardTxnMaster);
}
