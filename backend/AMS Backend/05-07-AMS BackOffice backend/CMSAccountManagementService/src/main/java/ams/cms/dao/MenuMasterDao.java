package ams.cms.dao;


import java.util.List
;

import ams.cms.model.ParticipantMaster;
import ams.cms.model.MenuListResponse;
import ams.cms.model.MenuMaster;

public interface MenuMasterDao extends GenericDao<MenuMaster>{
	
	//List<> listOfMenuMasterByParticipantId(MenuMaster master);
	
	List<MenuListResponse> listOfMenuMasterByParticipantId(ParticipantMaster participantMaster);

	List<MenuMaster> getAccessedMenuList(ParticipantMaster participantMaster);

	List<MenuMaster> getallUnAssignedMenuList(MenuMaster menuMaster);
	
}
