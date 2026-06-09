package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ChargeTypeMasterDao;
import ams.cms.model.ChargeTypeMaster;
import ams.cms.services.ChargeTypeMasterService;

@Service
public class ChargeTypeMasterServiceImpl implements ChargeTypeMasterService {
	
	@Autowired
	private ChargeTypeMasterDao chargeTypeMasterDao;

	@Override
	public ChargeTypeMaster addChargeTypeMaster(ChargeTypeMaster chargeTypeMaster) {
		chargeTypeMasterDao.save(chargeTypeMaster);
		return chargeTypeMaster;
	}

	@Override
	public boolean isChargeTypeAlready(ChargeTypeMaster chargeTypeMaster) {
		
		return chargeTypeMasterDao.isChargeTypeAlready(chargeTypeMaster);
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnChargeType(ChargeTypeMaster chargeTypeMaster) {
		
		return chargeTypeMasterDao.IsGLAccTypeAlreadyExistOnChargeType(chargeTypeMaster);
	}
	
	@Override
	public List<String> getchargetype() {
		List<String> chargeTypeList = new ArrayList<>();
		List<ChargeTypeMaster> chargeTypeMasterList = chargeTypeMasterDao.getchargeType();
		if(chargeTypeMasterList.size()>0) {
			 chargeTypeList = chargeTypeMasterList.stream().map(ChargeTypeMaster::getChargeType).collect(Collectors.toList());
		}
		return chargeTypeList;
	}

}
