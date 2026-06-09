package ams.cms.services;

import java.util.List;

import ams.cms.api.model.CardDetails;
import ams.cms.model.CardAccountLinkage;
import ams.cms.model.CardTypeModel;

public interface CardManagementService {

	List<CardTypeModel> getCardTypeInfo(CardTypeModel cardTypeModel);

	Boolean isCardAlreadyLinked(String strTokenCard);

	String getNetworkType(CardAccountLinkage cardAccountLinkageObject);

	String getCardHolderName(CardAccountLinkage cardAccountLinkageObject);

	int addCardAccountLinkageCMS(CardAccountLinkage cardAccountLinkageObject);

	int updateIssueCardToCustomer(CardDetails cardDetails);

	List<CardTypeModel> getCardTypedataForLinkage(CardTypeModel cardTypeModel);

}
