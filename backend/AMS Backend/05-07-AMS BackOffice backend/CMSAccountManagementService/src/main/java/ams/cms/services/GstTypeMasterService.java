package ams.cms.services;

import java.util.List;

import ams.cms.model.GstTypeMaster;

public interface GstTypeMasterService {

	GstTypeMaster getGstTypeMasterByGstType(GstTypeMaster gstTypeMaster);

	GstTypeMaster getAddGstTypelist(GstTypeMaster gstTypeMaster);

	boolean isGLAccTypeAlreadyExistOnGstType(GstTypeMaster gstTypeMaster);

	boolean isGstTypeAlreadyExist(GstTypeMaster gstTypeMaster);

	List<String> getGstTypeList();

}
