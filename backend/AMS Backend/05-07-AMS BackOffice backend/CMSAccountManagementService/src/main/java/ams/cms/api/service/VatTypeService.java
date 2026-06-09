package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.VatTypeMaster;
import ams.cms.util.ProcessWebResponse;

public interface VatTypeService {

	public List<VatTypeMaster> getVatCollectedBalance(VatTypeMaster vatTypeMaster);

	public List<VatTypeMaster> getVatTypeList(VatTypeMaster vatTypeMaster);

	public VatTypeMaster saveVatTypeMappingData(VatTypeMaster vatTypeMaster);

	public Boolean validateVatType(VatTypeMaster vatTypeMaster);
	
	ProcessWebResponse getVatCollectedBalancePagination(VatTypeMaster vatTypeMaster, String pageNo, String rwCount);

	public ProcessWebResponse getVatCollectedSearch(String keyword, String pageno, String rwcount);
	
}
