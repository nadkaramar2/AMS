package ams.cms.dao;

import java.util.List;

import ams.cms.model.ConvenienceVatTypeMaster;

public interface ConvenienceVatDao {
	

	public ConvenienceVatTypeMaster saveConvenienceVatTypeList(ConvenienceVatTypeMaster convenienceVatTypeMaster);
	
	public List<ConvenienceVatTypeMaster> getConvenienceVatTypeList();


}
