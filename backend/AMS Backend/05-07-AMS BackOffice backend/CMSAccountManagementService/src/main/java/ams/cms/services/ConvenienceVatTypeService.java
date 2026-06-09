package ams.cms.services;

import java.util.List;

import ams.cms.model.ConvenienceVatTypeMaster;

public interface ConvenienceVatTypeService {

    public ConvenienceVatTypeMaster saveConvenienceVatTypeList(ConvenienceVatTypeMaster convenienceVatTypeMaster);
	
	public List<ConvenienceVatTypeMaster> getConvenienceVatTypeList();

}
