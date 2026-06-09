package ams.cms.dao;

import java.util.List;

import ams.cms.model.Channels;
import ams.cms.util.ProcessWebResponse;

public interface ChannelsDao extends GenericDao<Channels>
{
	List<Channels> getChannelsList(Channels channels);

	Boolean isAlreadyExists(Channels channels);

	ProcessWebResponse getChannelSearchList(String keyword, String pageno, int offset);

//	boolean IsGLAccTypeAlreadyExistOnchnnel(Channels channels);
}
