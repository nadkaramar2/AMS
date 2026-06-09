package ams.cms.handler;

import ams.cms.util.ProcessResponse;
import ams.cms.utility.ThirdPartyRequestParam;

public interface ThirdPartyBankHandler 
{
	ProcessResponse getBankAccountBalance(ThirdPartyRequestParam thirdPartyRequestParam, ProcessResponse processResponse);
}
