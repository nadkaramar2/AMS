package ams.cms.dao;


import java.util.List;

import ams.cms.model.ControlAccountTallyDetails;

public interface ControlAccountTallyDetailsDao extends GenericDao<ControlAccountTallyDetails> {

	List<ControlAccountTallyDetails> controlAccountTallyDetailsList(ControlAccountTallyDetails controlAccountTallyDetails);
}
