package ams.cms.services;

import java.util.List;

import ams.cms.model.CardTypeResponse;

public interface CardTypeService 
{

	List<CardTypeResponse> geCardTypeBasedOnParticipantId(CardTypeResponse cardTypeModel);
}
