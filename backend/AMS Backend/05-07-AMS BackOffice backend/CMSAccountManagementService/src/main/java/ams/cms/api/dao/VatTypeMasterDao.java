package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.VatTypeMaster;
import ams.cms.dao.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface VatTypeMasterDao extends GenericDao<VatTypeMaster> {

	List<VatTypeMaster> getVatCollectedBalance(VatTypeMaster vatTypeMaster);

	List<VatTypeMaster> getVatTypeList(VatTypeMaster vatTypeMaster);

	Boolean validateVatType(VatTypeMaster vatTypeMaster);

	ProcessWebResponse getVatCollectedBalancePagination(VatTypeMaster vatTypeMaster,String pageNo, int offSet);

	ProcessWebResponse getVatCollectedSearch(String keyword, String pageno, int offset);

}
