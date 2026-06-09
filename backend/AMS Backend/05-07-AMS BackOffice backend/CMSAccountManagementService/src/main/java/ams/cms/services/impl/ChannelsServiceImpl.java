package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ChannelsDao;
import ams.cms.model.Channels;
import ams.cms.services.ChannelsService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class ChannelsServiceImpl implements ChannelsService
{
	@Autowired
	ChannelsDao channelsDao;
	
	@Override
	public List<Channels> getChannelsList(Channels channels) throws Exception 
	{
		return channelsDao.getChannelsList(channels);
	}
	
	@Override
	public Boolean isAlreadyExists(Channels channels) 
	{
		Boolean isAlreadyExists = channelsDao.isAlreadyExists(channels);
		return isAlreadyExists;
	}

	@Override
	public Channels addChannel(Channels channels) {
		 channelsDao.save(channels);
		 return channels;
	}
/*	
	@Override
	public boolean IsGLAccTypeAlreadyExistOnchnnel(Channels channels) {
		
		return channelsDao.IsGLAccTypeAlreadyExistOnchnnel(channels);
	}
*/

	@Override
	public ProcessWebResponse getChannelSearchList(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = channelsDao.getChannelSearchList(keyword,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}
}
