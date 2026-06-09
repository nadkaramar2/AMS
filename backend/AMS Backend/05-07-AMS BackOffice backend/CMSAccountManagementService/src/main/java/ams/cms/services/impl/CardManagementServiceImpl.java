package ams.cms.services.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import ams.cms.api.model.CardDetails;
import ams.cms.model.CardAccountLinkage;
import ams.cms.model.CardTypeModel;
import ams.cms.services.CardManagementService;
import ams.cms.util.RestAPIUri;

@Service
public class CardManagementServiceImpl implements CardManagementService
{
	@Autowired
	RestTemplate restTemplate;

	@Override
	public List<CardTypeModel> getCardTypeInfo(CardTypeModel cardTypeModel) 
	{
		String serverUrl = RestAPIUri.getCardTypeInfo();
		CardTypeModel[] postForEntity = restTemplate.postForObject(serverUrl, cardTypeModel, CardTypeModel[].class);
		List<CardTypeModel> cardTypeModels = Arrays.asList(postForEntity);
		return cardTypeModels;
		
	}

	@Override
	public Boolean isCardAlreadyLinked(String strTokenCard) 
	{
		String serverUrl = RestAPIUri.isCardAlreadyLinked();
		Boolean responseEntity = this.restTemplate.postForObject(serverUrl , strTokenCard, Boolean.class);
		return responseEntity.booleanValue();
	}

	@Override
	public String getNetworkType(CardAccountLinkage cardAccountLinkageObject) 
	{
	   try 
	   {
	       String serverUrl = RestAPIUri.getNetworkType();
	       CardAccountLinkage responseEntity = this.restTemplate.postForObject(serverUrl, cardAccountLinkageObject, CardAccountLinkage.class);
	       if(responseEntity != null) 
	       {
	           return responseEntity.getStrNetworkType();
	       } 
	       else 
	       {
	           throw new Exception("Response entity is null");
	       }
	   } 
	   catch (Exception e) 
	   {
	       System.err.println("Error occurred while getting network type: " + e.getMessage());
	       
	   }
	return null;
	}

	@Override
	public String getCardHolderName(CardAccountLinkage cardAccountLinkageObject) 
	{
		try 
		{
			String serverUrl = RestAPIUri.getCardHolderName();
			CardAccountLinkage responseEntity = this.restTemplate.postForObject(serverUrl, cardAccountLinkageObject, CardAccountLinkage.class);
			return responseEntity.getStrCardHolderName();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int addCardAccountLinkageCMS(CardAccountLinkage cardAccountLinkageObject) 
	{
		try 
		{
			String serverUrl = RestAPIUri.addCardAccountLinkageCMS();
			Integer resultCount	= this.restTemplate.postForObject(serverUrl, cardAccountLinkageObject, Integer.class);
			return resultCount.intValue();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public int updateIssueCardToCustomer(CardDetails cardDetails) 
	{
		try 
		{
			String serverUrl = RestAPIUri.updateIssueCardToCustomer();
			Integer resultCount	= this.restTemplate.postForObject(serverUrl, cardDetails, Integer.class);
			return resultCount.intValue();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public List<CardTypeModel> getCardTypedataForLinkage(CardTypeModel cardTypeModel)
	{
		String serverUrl = RestAPIUri.getCardTypedataForLinkage();
		CardTypeModel[] responseEntity = this.restTemplate.postForObject(serverUrl , cardTypeModel, CardTypeModel[].class);
		List<CardTypeModel> cardTypeModels = Arrays.asList(responseEntity);
		return cardTypeModels;
	}
	
}
