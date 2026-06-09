package ams.cms.services;

import ams.cms.model.BeneficiaryTxnMaster;

public interface BeneficiaryTxnMasterService 
{
	BeneficiaryTxnMaster saveBeneficiaryTxnMasterRecords(BeneficiaryTxnMaster beneficiaryTxnMaster) throws Exception;
	
	public BeneficiaryTxnMaster getInfoByTxnID(BeneficiaryTxnMaster beneficiaryTxnMaster);
}
