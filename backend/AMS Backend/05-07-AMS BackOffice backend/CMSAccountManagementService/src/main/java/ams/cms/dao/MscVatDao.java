package ams.cms.dao;

import java.util.List;

import ams.cms.model.MscVatTypeMaster;

public interface MscVatDao extends GenericDao<MscVatTypeMaster>  {
	

	public MscVatTypeMaster saveMscVatTypeList(MscVatTypeMaster mscVatTypeMaster);
	
	public List<MscVatTypeMaster> getMscVatTypeList();

}
