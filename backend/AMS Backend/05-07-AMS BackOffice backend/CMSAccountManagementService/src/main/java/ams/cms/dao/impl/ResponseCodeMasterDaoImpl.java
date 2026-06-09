package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ResponseCodeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.Categorytype;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.model.ResponseCodeMaster;
import ams.cms.model.TransactionIdTable;

@Repository
public class ResponseCodeMasterDaoImpl extends AbstractGenericDao<ResponseCodeMaster> implements ResponseCodeMasterDao{
	
	@Autowired
	@Qualifier("jdbcTemplate")
	JdbcTemplate jdbcTemplate;
	
	@Override
	public int isAlreadyExists(ResponseCodeMaster codeDescrptionMaster) {
		try
		{
			String sql = "SELECT count(*) FROM response_code_participant_wise_master ct WHERE ct.resp_code = ? and ct.participant_id = ?";
			System.out.println(sql);
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] { codeDescrptionMaster.getStrRespCode() });
			if(count > 0)
			{
				return count;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public List<ResponseCodeMaster> viewAllCodes(ResponseCodeMaster responseCodeMaster) {

		try {
			List<ResponseCodeMaster> responseCodeMasterList = this.jdbcTemplate.query("SELECT * FROM response_code_participant_wise_master ",
			(RowMapper) new BeanPropertyRowMapper(ResponseCodeMaster.class),new Object[] {});
			System.out.println("ConfigurationDaoImpl.getCountry()" + responseCodeMasterList);
			
			return responseCodeMasterList;
		} 
		catch (Exception e)
		{
		e.printStackTrace();	
		}
	return null;
	}



	@Override
	public List<ResponseCodeMaster> getResponseData() 
	{
		try 
		{
			StringBuilder selectSb = new StringBuilder(" SELECT CONCAT(rcpwm.resp_code,'-',rcdm.resp_descr) AS strRespCode ");
			selectSb.append("FROM response_code_participant_wise_master AS rcpwm ");
			selectSb.append("INNER JOIN response_code_descrption_master AS rcdm ");
			selectSb.append("ON rcdm.resp_code = rcpwm.linked_resp_code ");
			
			List<ResponseCodeMaster> getresponseData = jdbcTemplate.query(selectSb.toString(),
					new BeanPropertyRowMapper<ResponseCodeMaster>(ResponseCodeMaster.class),
					new Object[] 
					{});
			System.out.println(selectSb);
	        return getresponseData;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
		
	}

	
}
