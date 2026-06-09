package ams.cms.services;

import java.text.ParseException;

import ams.cms.model.ControlAccountTallyDetails;
import ams.cms.model.SummaryModel;
import ams.cms.util.ProcessResponse;

public interface TallySystemService {

	ProcessResponse getSummaryDetailsBasedOnDate(SummaryModel summaryModel);

	ProcessResponse getTallyUntallyDetailsBasedOnTxn(SummaryModel summaryModel);

	ProcessResponse getTallyControlAccount();

	ProcessResponse getControlAccountTallyDetails(ControlAccountTallyDetails controlAccountTallyDetails) throws ParseException;

	ProcessResponse generateTallyReport(String test);

}
