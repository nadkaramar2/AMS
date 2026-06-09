package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.BeneficiaryTxnMasterDao;
import ams.cms.model.BeneficiaryTxnMaster;
import ams.cms.services.BeneficiaryTxnMasterService;

@Service
public class BeneficiaryTxnMasterServiceImpl implements BeneficiaryTxnMasterService
{
	@Autowired
	BeneficiaryTxnMasterDao beneficiaryTxnMasterDao;

	@Override
	public BeneficiaryTxnMaster saveBeneficiaryTxnMasterRecords(BeneficiaryTxnMaster beneficiaryTxnMaster) throws Exception 
	{
		beneficiaryTxnMasterDao.save(beneficiaryTxnMaster);
		return beneficiaryTxnMaster;
	}

	@Override
	public BeneficiaryTxnMaster getInfoByTxnID(BeneficiaryTxnMaster beneficiaryTxnMaster) {
		beneficiaryTxnMaster = beneficiaryTxnMasterDao.getInfoByTxnID(beneficiaryTxnMaster);
		return beneficiaryTxnMaster;
	}
	
	
}
