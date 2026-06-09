package ams.cms.dao;

import java.util.List;

import ams.cms.model.ChargeTypeMaster;

public interface ChargeTypeMasterDao extends GenericDao<ChargeTypeMaster> 
{

	boolean isChargeTypeAlready(ChargeTypeMaster chargeTypeMaster);

	boolean IsGLAccTypeAlreadyExistOnChargeType(ChargeTypeMaster chargeTypeMaster);
	
	List<ChargeTypeMaster> getchargeType();

}
