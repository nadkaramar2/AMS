package ams.cms.dao;

import ams.cms.model.BeneficiaryTxnMaster;

public interface BeneficiaryTxnMasterDao extends GenericDao<BeneficiaryTxnMaster>  
{
	public BeneficiaryTxnMaster getInfoByTxnID(BeneficiaryTxnMaster beneficiaryTxnMaster);
}
