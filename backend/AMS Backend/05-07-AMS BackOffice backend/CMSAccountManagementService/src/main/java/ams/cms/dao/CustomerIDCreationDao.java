package ams.cms.dao;

import java.util.List;

import ams.cms.api.response.PreviousTierLimitResponse;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdTable;
import ams.cms.util.ProcessWebResponse;

public interface CustomerIDCreationDao extends GenericDao<CustomerIdCreation>
{
	CustomerIdCreation getSingleAccountKycDetail(CustomerIdCreation accountKycDetails);
	
	String getCustomerId();
	
	String getCustid(String year, String julianDate);
	
	int updateCustid(CustomerIdCreation customerIdCreation) ;
	
	int updateCustIdTable(CustomerIdTable customerIdTable);

	List<CustomerIdCreation>  getcustomerdetailsbyId(CustomerIdCreation customerIdCreation);
	 
	CustomerIdCreation getCustomerIdInfo(CustomerIdCreation customerIdCreation);
	
	CustomerIdCreation getCustomerIdInfoByMobile(String mobileNumber);
	
	List<CustomerIdCreation> getCustomerAccountInfo(CustomerIdCreation customerIdCreation);	
	
	List<CustomerIdCreation> getCustomerAccountDetailsBasedOnCustId(CustomerIdCreation customerIdCreation);

	int updateCustomerAccountDetails(CustomerIdCreation customerIdCreation);

	String getActiveTier(String strMobileNo);
	
	int updateCustomerAccountDetailsBasedOnParameter(CustomerIdCreation customerIdCreation);

	ProcessWebResponse getCustomerAccountInfoPaginationData(CustomerIdCreation customerIdCreation, long pageno,long rwcount);

	List<CustomerIdCreation> getCustomerAccountDetailsBasedAccountNo(CustomerIdCreation customerIdCreation);

	List<CustomerIdCreation> getViewPreviousTierLimits(CustomerIdCreation customerIdCreation);
}
