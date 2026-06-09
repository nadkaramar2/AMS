package ams.cms.services;

import java.util.List;

import ams.cms.model.Channels;
import ams.cms.util.ProcessWebResponse;

public interface ChannelsService 
{
	public List<Channels> getChannelsList(Channels channels) throws Exception;

	public Boolean isAlreadyExists(Channels channels);

	public Channels addChannel(Channels channels);

	public ProcessWebResponse getChannelSearchList(String keyword, String pageno, String rwcount);
	
//	public boolean IsGLAccTypeAlreadyExistOnchnnel(Channels channels);
}
