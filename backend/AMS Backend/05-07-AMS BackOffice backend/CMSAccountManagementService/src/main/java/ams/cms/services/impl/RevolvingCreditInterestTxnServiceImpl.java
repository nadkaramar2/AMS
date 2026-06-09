package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.RevolvingCreditInterestTxnDao;
import ams.cms.model.RevolvingCreditInterestTxn;
import ams.cms.services.RevolvingCreditInterestTxnService;

@Service
public class RevolvingCreditInterestTxnServiceImpl implements RevolvingCreditInterestTxnService{
	
	@Autowired
	RevolvingCreditInterestTxnDao revolvingCreditInterestTxnDao;
	
	@Override
	public RevolvingCreditInterestTxn addAccountTransactionData(
			RevolvingCreditInterestTxn revolvingCreditInterestTxn) {
		revolvingCreditInterestTxnDao.save(revolvingCreditInterestTxn);
		return null;
	}

	
	

}
