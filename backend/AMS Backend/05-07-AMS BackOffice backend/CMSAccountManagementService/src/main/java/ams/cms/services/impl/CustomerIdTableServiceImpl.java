package ams.cms.services.impl;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.CustomerIdTableDao;
import ams.cms.model.CustomerIdTable;
import ams.cms.services.CustomerIdTableService;

@Service
public class CustomerIdTableServiceImpl implements CustomerIdTableService
{
	@Autowired
	CustomerIdTableDao customerIdTableDao;
	
	@Override
	public int updateCustIdTable(CustomerIdTable customerIdTable)
	{
		System.out.println("customerIdTable.getStrAction()::::"+customerIdTable.getStrAction());
		int resultCount = 0;
		try 
		{
			customerIdTable.setStrCreatedDate(new Date());			
			if(customerIdTable.getStrAction().equals("A"))
			{
				customerIdTableDao.save(customerIdTable);
				resultCount = Integer.parseInt(customerIdTable.getStrID());
			}
			else if(customerIdTable.getStrAction().equals("U"))
			{
				resultCount = customerIdTableDao.updateCustidtbl(customerIdTable);
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return resultCount;
	}

}
