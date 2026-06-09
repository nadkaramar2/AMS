package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.dao.generic.GenericDao;

public interface CashbackStatementDao  extends GenericDao<CashbackAccountStatement>{
	
	List<CashbackAccountStatement> getCashbackStatement(CashbackAccountStatement cashbackAccountStatement, int offset);


}
