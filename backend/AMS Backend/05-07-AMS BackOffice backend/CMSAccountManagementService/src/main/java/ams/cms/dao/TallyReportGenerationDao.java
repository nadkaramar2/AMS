package ams.cms.dao;

import ams.cms.model.SummaryModel;
import ams.cms.model.TallyReportGeneration;

public interface TallyReportGenerationDao extends GenericDao<TallyReportGeneration> {
	
	TallyReportGeneration tallyReportGeneration(TallyReportGeneration summaryModel);

}
