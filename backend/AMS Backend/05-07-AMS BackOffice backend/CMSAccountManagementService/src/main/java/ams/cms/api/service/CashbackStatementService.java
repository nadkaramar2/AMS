package ams.cms.api.service;

import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.api.model.CashbackAccountStatementResponse;

public interface CashbackStatementService  {

	CashbackAccountStatementResponse getCashbackStatement(CashbackAccountStatement cashbackAccountStatement);

}
