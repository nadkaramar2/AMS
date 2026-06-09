package ams.cms.dao.impl;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import ams.cms.model.ParticipantMaster;
import ams.cms.dao.UserAccessMenuMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.UserAccessMenuMaster;

@Service
public class UserAccessMenuMasterDaoImpl extends AbstractGenericDao<UserAccessMenuMaster> implements UserAccessMenuMasterDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Override
	public List<UserAccessMenuMaster> getAccessedMenuList(ParticipantMaster participantMaster) {
		try 
		{
			
			StringBuilder queryBuilder = new StringBuilder("SELECT  menu_id as strMenuId , menu_name as strMenuName  , user_id as strUserId , menu_role_id as strMenuRoleId ");
			queryBuilder.append(" FROM user_access_menu   ");
			queryBuilder.append(" WHERE user_id = '"+participantMaster.getStrUserId()+"' ");
			
			System.out.println(queryBuilder.toString());
			List<UserAccessMenuMaster> menuMastersList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<UserAccessMenuMaster>(UserAccessMenuMaster.class),
			     new Object[]  {
			     });
			System.out.println(queryBuilder.toString());
			if (menuMastersList != null && menuMastersList.size() > 0) 
			{
				return menuMastersList;
			}	
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage().toString());
		}
		return null;
	}
	
	@Override
	public int checkAlreadyMenuAccess(UserAccessMenuMaster userAccessMenuMaster) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(*) FROM user_access_menu ");
			queryBuilder.append("WHERE menu_role_id = ? AND menu_id = ? ");
			
			System.out.println(queryBuilder.toString());
			int count = jdbcTemplate.queryForObject(queryBuilder.toString(), Integer.class, new Object[] {
					userAccessMenuMaster.getStrMenuRoleId(),
					userAccessMenuMaster.getStrMenuId()
					});
			System.out.println(count);
			return count;
		}
		catch (Exception e) {
			System.out.println(e.getMessage().toString());
		}
		return 0;
	}

	@Override
	public List<UserAccessMenuMaster> menuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception {
		try 
		{
			
			StringBuilder queryBuilder = new StringBuilder("SELECT uam.menu_id AS strMenuId,uam.menu_name AS strMenuName,uam.parent_menu_id AS strParentMenuId, ");
			queryBuilder.append("pmm.menu_name AS strParentMenu, uam.menu_name AS strMenuName, mm.menu_description as strMenuDescription FROM user_access_menu uam INNER JOIN menu_master mm ON mm.menu_id = uam.menu_id INNER JOIN parent_menu_master pmm ");
			queryBuilder.append("ON uam.parent_menu_id = pmm.parentmenu_id WHERE uam.menu_role_id = '"+userAccessMenuMaster.getStrMenuRoleId()+"' ");
			
//			StringBuilder queryBuilder = new StringBuilder("SELECT uam.menu_id AS strMenuId,uam.menu_name AS strMenuName,uam.parent_menu_id AS strParentMenuId, ");
//			queryBuilder.append("pmm.menu_name AS strParentMenu, uam.menu_name AS strMenuName FROM user_access_menu uam INNER JOIN parent_menu_master pmm ");
//			queryBuilder.append("ON uam.parent_menu_id = pmm.parentmenu_id WHERE uam.menu_role_id = '"+userAccessMenuMaster.getStrMenuRoleId()+"' ");
			
			System.out.println(queryBuilder.toString());
			List<UserAccessMenuMaster> menuMastersList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<UserAccessMenuMaster>(UserAccessMenuMaster.class),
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
	public List<UserAccessMenuMaster> parentmenuByRole(UserAccessMenuMaster userAccessMenuMaster) throws Exception {
		try 
		{
			
			StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT uam.parent_menu_id AS strParentMenuId, ");
			queryBuilder.append("pmm.menu_name as strParentMenu FROM user_access_menu AS uam ");
			queryBuilder.append("INNER JOIN parent_menu_master AS pmm ON uam.parent_menu_id = pmm.parentmenu_id ");
			queryBuilder.append("WHERE menu_role_id = '"+userAccessMenuMaster.getStrMenuRoleId()+"' ");
			
			System.out.println(queryBuilder.toString());
			List<UserAccessMenuMaster> menuMastersList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<UserAccessMenuMaster>(UserAccessMenuMaster.class),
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
}
