package ams.cms.dao;

import java.util.List;

import ams.cms.model.GstTypeMaster;

public interface GstTypeMasterDao extends GenericDao<GstTypeMaster>
{
	GstTypeMaster getGstTypeMasterByGstType(GstTypeMaster gstTypeMaster);

	boolean isGLAccTypeAlreadyExistOnGstType(GstTypeMaster gstTypeMaster);

	boolean isGstTypeAlreadyExist(GstTypeMaster gstTypeMaster);

	List<GstTypeMaster> getGstTypeList();

}
