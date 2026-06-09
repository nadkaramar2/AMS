package ams.cms.dao.impl;


import java.util.List
;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.model.ParticipantMaster;
import ams.cms.dao.MenuMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.MenuListResponse;
import ams.cms.model.MenuMaster;

@Repository
public class MenuMasterDaoImpl extends AbstractGenericDao<MenuMaster> implements MenuMasterDao {

	private AMSLogger amsLogger = AMSLogger.getInstance(AccountMasterDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<MenuListResponse> listOfMenuMasterByParticipantId(ParticipantMaster participantMaster) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT  aum.participant_id as strParticipantId , aum.role_id as strRoleId  , arm.role_name as strRoleName , aum.user_id as strUserId , aum.user_name as strUserName , ");
			queryBuilder.append("arm.menu_config_id as strMenuConfigId , ausm.menu_name as strMenuName, ausm.parent_menu_id AS strParentMenuId, psm.menu_name as strParentMenuName ");
			queryBuilder.append("FROM user_master as aum INNER JOIN role_master as arm ON aum.role_id = arm.role_name ");
			queryBuilder.append("INNER JOIN user_access_menu as ausm ON arm.menu_config_id = ausm.menu_role_id INNER JOIN parent_menu_master as psm ON  ausm.parent_menu_id = psm.parentmenu_id WHERE aum.user_id = '"+participantMaster.getStrUserId()+"' ");
			queryBuilder.append("AND aum.participant_id= '"+participantMaster.getStrParticipantID()+"' AND ausm.user_id = '"+participantMaster.getStrUserId()+"' ");
			
			System.out.println(queryBuilder.toString());
			List<MenuListResponse> menuMastersList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<MenuListResponse>(MenuListResponse.class),
			     new Object[]  {
			    	
			     });
			System.out.println(queryBuilder.toString());
			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				return menuMastersList;
			}	
		}
		catch (Exception e) {
			System.out.println(e.getMessage().toString());
		}
		return null;
	}

	@Override
	public List<MenuMaster> getAccessedMenuList(ParticipantMaster participantMaster) {
		try 
		{
			
			StringBuilder queryBuilder = new StringBuilder("SELECT  aum.participant_id as strParticipantId , aum.role_id as strRoleId  , arm.role_name as strRoleName , aum.user_id as strUserId , aum.user_name as strUserName , ");
			queryBuilder.append("arm.menu_config_id as strMenuConfigId , ausm.menu_name as strMenuName, ausm.parent_menu_id AS strParentMenuId, psm.menu_name as strMenuName ");
			queryBuilder.append("FROM user_master as aum INNER JOIN role_master as arm ON aum.role_id = arm.role_id  ");
			queryBuilder.append("INNER JOIN user_access_menu as ausm ON arm.menu_config_id = ausm.menu_role_id INNER JOIN parent_menu_master as psm ON  ausm.parent_menu_id = psm.parentmenu_id WHERE aum.user_id = '"+participantMaster.getStrUserId()+"' ");
			queryBuilder.append("AND aum.participant_id= '"+participantMaster.getStrParticipantID()+"' AND ausm.user_id = '"+participantMaster.getStrUserId()+"' ");
			
			System.out.println(queryBuilder.toString());
			List<MenuMaster> menuMastersList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<MenuMaster>(MenuMaster.class),
			     new Object[]  {
			    	
			    		 
			    		 
			     });
			System.out.println(queryBuilder.toString());
			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				return menuMastersList;
			}	
		}
		catch (Exception e) {
			System.out.println(e.getMessage().toString());
		}
		return null;
	}

	@Override
	public List<MenuMaster> getallUnAssignedMenuList(MenuMaster menuMaster) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT distinct mm.menu_id AS strMenuId, mm.menu_name AS strMenuName, mm.parent_menu_id AS strParentMenuId FROM menu_master mm INNER JOIN user_access_menu uam on ");
			queryBuilder.append("mm.menu_name = uam.menu_name WHERE uam.menu_role_id != ? ");
			
			System.out.println(queryBuilder.toString());
			List<MenuMaster> menuMastersList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<MenuMaster>(MenuMaster.class),
			     new Object[]  {
			    		 menuMaster.getStrRoleName()
			     });
			System.out.println(queryBuilder.toString());
			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				return menuMastersList;
			}	
		}
		catch (Exception e) {
			System.out.println(e.getMessage().toString());
		}
		return null;
	}
}
