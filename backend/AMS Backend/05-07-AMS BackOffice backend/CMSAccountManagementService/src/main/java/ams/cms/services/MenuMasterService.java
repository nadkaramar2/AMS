package ams.cms.services;

import java.util.List
;



import ams.cms.model.ParticipantMaster;
import ams.cms.model.MenuListResponse;
import ams.cms.model.MenuMaster;


public interface MenuMasterService {
	
	List<MenuListResponse> getMenuMasterListByParticipantId(ParticipantMaster participantMaster);

	List<MenuMaster> getallMeneuList();

	List<MenuMaster> getallUnAccessedMenuList(ParticipantMaster participantMaster);

	List<MenuMaster> getallUnAssignedMenuList(MenuMaster menuMaster);
}
