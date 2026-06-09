package ams.cms.services.impl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.model.ParticipantMaster;
import ams.cms.dao.MenuMasterDao;
import ams.cms.dao.UserAccessMenuMasterDao;
import ams.cms.model.MenuListResponse;
import ams.cms.model.MenuMaster;
import ams.cms.model.UserAccessMenuMaster;
import ams.cms.services.MenuMasterService;


@Service
public class MenuMasterServiceImpl implements MenuMasterService {

	@Autowired
	MenuMasterDao menuMasterDao;

	@Autowired
	UserAccessMenuMasterDao userAccessMenuMasterDao;

	@Override
	public List<MenuListResponse> getMenuMasterListByParticipantId(ParticipantMaster participantMaster) {
		return menuMasterDao.listOfMenuMasterByParticipantId(participantMaster);

	}

	@Override
	public List<MenuMaster> getallMeneuList() {

		return menuMasterDao.findAll();
	}


	@Override
	public List<MenuMaster> getallUnAccessedMenuList(ParticipantMaster participantMaster) {
		// get all accessed menu list
	
		List<UserAccessMenuMaster> userAccessMenuMasters = userAccessMenuMasterDao.getAccessedMenuList(participantMaster);
		List<MenuMaster> menuMasters = getallMeneuList();
		if(userAccessMenuMasters.size()>0) {
			//get all menu master 
			  for(UserAccessMenuMaster userAccessMenuMaster : userAccessMenuMasters) {
			  menuMasters.removeIf(r->
			  r.getStrMenuName().equalsIgnoreCase(userAccessMenuMaster.getStrMenuName()));
			  }
		}
		return menuMasters;
	}

	@Override
	public List<MenuMaster> getallUnAssignedMenuList(MenuMaster menuMaster) {
		// TODO Auto-generated method stub
		return menuMasterDao.getallUnAssignedMenuList(menuMaster);
	}
}
