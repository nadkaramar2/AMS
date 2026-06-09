package ams.cms.dao;

import java.util.List;

import ams.cms.model.AccountTypeCharges;
import ams.cms.model.ChargeMaster;
import ams.cms.util.ProcessWebResponse;

public interface ChargeMasterDao extends GenericDao<ChargeMaster> {
	
	int[] batchEntryforChargingConfigData(List<AccountTypeCharges> accountTypeCharges);
	
	List<AccountTypeCharges> getSelectedChargesAccountTypeWise(AccountTypeCharges accountTypeCharges);

	List<ChargeMaster> getChargeMasterList(ChargeMaster chargeMaster);

	List<ChargeMaster> getTransactionChargeList(ChargeMaster chargeMaster) throws Exception;

	List<ChargeMaster> getFuelChargeList(ChargeMaster chargeMaster) throws Exception;
	
	String getChargeDescriptionBasedOnChargeType(String strChargeType);
	
	Boolean validateChargeType(ChargeMaster chargeMaster) throws Exception;

	ProcessWebResponse getChargeMasterListPaginationData(ChargeMaster chargeMaster, long pageno, long rwcount);

	ProcessWebResponse getTransactionChargeListPaginationData(ChargeMaster chargeMaster, long pageno, long rwcount);

	ProcessWebResponse getFuelChargListPaginationData(ChargeMaster chargeMaster, long pageno, long rwcount);	
}
