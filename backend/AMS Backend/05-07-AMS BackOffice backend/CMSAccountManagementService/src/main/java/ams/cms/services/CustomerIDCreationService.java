package ams.cms.services;

import java.util.List;

import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdTable;
import ams.cms.util.ProcessWebResponse;

public interface CustomerIDCreationService 
{
	CustomerIdCreation saveAccountInformation(CustomerIdCreation customerIdCreation) throws Exception;

	String getCustomerId() throws Exception;
	
	String getCustId(String year, String julianDate);
	
	int updateCustid(CustomerIdCreation customerIdCreation);
	
	int updateCustIdTable(CustomerIdTable customerIdTable);
	
	int insertCustId(CustomerIdCreation customerIdCreation) ;

	List<CustomerIdCreation> getcustomerdetailsbyId(CustomerIdCreation customerIdCreation);

	CustomerIdCreation getCustomerIdInfo(CustomerIdCreation customerIdCreation) throws Exception;
	
	CustomerIdCreation getCustomerIdInfoByMobile(String mobileNumber) throws Exception;
	
	List<CustomerIdCreation> getCustomerAccountInfo(CustomerIdCreation customerIdCreation);

	List<CustomerIdCreation> getCustomerAccountDetailsBasedOnCustId(CustomerIdCreation customerIdCreation);

	int updateCustomerAccountDetails(CustomerIdCreation customerIdCreation);

	String getActiveTier(String strMobileNo);
	
	CustomerIdCreation getCustomerInformationByCustId(CustomerIdCreation customerIdCreation);
	
	int updateCustomerAccountDetailsBasedOnParameter(CustomerIdCreation customerIdCreation);
	
	ProcessWebResponse saveCustomerMasterAndPreAccountMaster(CustomerIdCreation customerIdCreation) throws Exception;

	ProcessWebResponse getCustomerAccountInfoPaginationData(CustomerIdCreation customerIdCreation, long pageno,long rwcount);
	
	CustomerIdCreation getCustomerInformation(CustomerIdCreation customerIdCreation);
	
	List<CustomerIdCreation> getCustomerAccountDetailsBasedAccountNo(CustomerIdCreation customerIdCreation);

	List<CustomerIdCreation> getViewPreviousTierLimits(CustomerIdCreation customerIdCreation);
}
