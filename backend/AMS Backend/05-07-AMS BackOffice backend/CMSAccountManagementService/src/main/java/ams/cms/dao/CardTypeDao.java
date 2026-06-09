package ams.cms.dao;

import java.util.List;

import ams.cms.model.CardTypeModel;
import ams.cms.model.CardTypeResponse;

public interface CardTypeDao  extends GenericDao<CardTypeResponse> 
{

	List<CardTypeResponse> geCardTypeBasedOnParticipantId(CardTypeResponse cardTypeModel);
}
