package ams.cms.services;

import java.util.List;

import ams.cms.model.ChargeTypeMaster;

public interface ChargeTypeMasterService {

	ChargeTypeMaster addChargeTypeMaster(ChargeTypeMaster chargeTypeMaster);

	boolean isChargeTypeAlready(ChargeTypeMaster chargeTypeMaster);

	boolean IsGLAccTypeAlreadyExistOnChargeType(ChargeTypeMaster chargeTypeMaster);
	
	List<String> getchargetype();

}
