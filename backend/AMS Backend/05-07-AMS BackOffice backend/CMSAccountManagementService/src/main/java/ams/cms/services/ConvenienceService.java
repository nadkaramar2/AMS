package ams.cms.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ams.cms.model.ConvenienceFeeMaster;

@Service
public interface ConvenienceService {

	public ConvenienceFeeMaster addConvenienceFeeData(ConvenienceFeeMaster convenienceFeeMaster);
	
	public List<ConvenienceFeeMaster> getConvenienceFeeTypeList();

	
}
