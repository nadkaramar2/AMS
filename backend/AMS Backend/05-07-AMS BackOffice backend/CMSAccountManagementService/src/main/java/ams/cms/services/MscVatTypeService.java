package ams.cms.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ams.cms.model.MscVatTypeMaster;

@Service
public interface MscVatTypeService {
	
	//public List<String> getAllMscTypeMaster();

	public MscVatTypeMaster saveMscVatTypeList(MscVatTypeMaster mscVatTypeMaster);
	
	public List<MscVatTypeMaster> getMscVatTypeList();

}
