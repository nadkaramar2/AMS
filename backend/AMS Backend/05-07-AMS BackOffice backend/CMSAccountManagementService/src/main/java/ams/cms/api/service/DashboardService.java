package ams.cms.api.service;

import java.util.List;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardResponse;

public interface DashboardService
{

	DashboardResponse getTransactionDashboardData(DashboardRequest dashboardRequest);

	DashboardResponse getTransactingTransactionTypesV2(DashboardRequest dashboardRequest);

	DashboardResponse getNonTransactingTransactiontypesV2(DashboardRequest dashboardRequest);

	DashboardResponse getDeclinedTransactionsByResponseCodeV2(DashboardRequest dashboardRequest);

	DashboardResponse getTransactingTransactionTypesV3(DashboardRequest dashboardRequest);

	
	DashboardResponse getTransactingTransactionTypesV4(DashboardRequest dashboardRequest);

	DashboardResponse getTranferInAndOutData(DashboardRequest dashboardRequest);

	//added new by ankit
	DashboardResponse getTransactionDashboardDataV3(DashboardRequest dashboardRequest);

	//added by ankit for tally
	DashboardResponse getTallyStatusByData(DashboardRequest dashboardRequest);

	List<DashboardResponse> getTallyStatusByDateForGraph(DashboardRequest dashboardRequest);
	//added by ankit for tally
}
