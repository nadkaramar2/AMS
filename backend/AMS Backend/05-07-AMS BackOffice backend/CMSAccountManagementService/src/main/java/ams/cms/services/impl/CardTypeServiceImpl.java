package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.CardTypeDao;
import ams.cms.model.CardTypeResponse;
import ams.cms.services.CardTypeService;

@Service
public class CardTypeServiceImpl implements CardTypeService 
{

	@Autowired
	CardTypeDao cardTypeDao;

	@Override
	public List<CardTypeResponse> geCardTypeBasedOnParticipantId(CardTypeResponse cardTypeModel) 
	{		
		return cardTypeDao.geCardTypeBasedOnParticipantId(cardTypeModel);
	}
	
	
}
