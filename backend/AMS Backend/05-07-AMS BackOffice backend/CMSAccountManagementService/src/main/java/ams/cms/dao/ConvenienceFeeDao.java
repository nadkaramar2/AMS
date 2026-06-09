package ams.cms.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import ams.cms.model.ConvenienceFeeMaster;

@Repository
public interface ConvenienceFeeDao {
	
	public List<ConvenienceFeeMaster> getConvenienceFeeTypeList();

}
