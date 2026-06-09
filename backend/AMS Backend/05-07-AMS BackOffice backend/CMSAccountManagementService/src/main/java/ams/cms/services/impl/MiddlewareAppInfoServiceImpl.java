package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MiddlewareAppInfoDao;
import ams.cms.model.MiddlewareAppInfo;
import ams.cms.services.MiddlewareAppInfoService;
import ams.cms.utility.Utils;

@Service
public class MiddlewareAppInfoServiceImpl implements MiddlewareAppInfoService {
	
	@Autowired
	MiddlewareAppInfoDao appInfoDao;
	
	@Override
	public MiddlewareAppInfo addMiddlewareAppInfo(MiddlewareAppInfo middlewareAppInfo) {
		middlewareAppInfo.setStrYear(Utils.getJulianYear());
		middlewareAppInfo.setStrJulianDate(Utils.getJulianDate());
		middlewareAppInfo.setStrLastAuditNo("000001");
		String auditId = middlewareAppInfo.getStrInitialValue().toUpperCase()+Utils.getJulianYear()+Utils.getJulianDate()+middlewareAppInfo.getStrLastAuditNo();
		middlewareAppInfo.setStrAuditId(auditId);
		middlewareAppInfo.setStrCreatedDate(Utils.getCurrentDate());
		appInfoDao.save(middlewareAppInfo);
		return middlewareAppInfo;
	}

	@Override
	public int isAlreasyExists(MiddlewareAppInfo middlewareAppInfo) {
		return appInfoDao.isAlreasyExists(middlewareAppInfo);
	}

	@Override
	public List<MiddlewareAppInfo> getAllMiddleWareList(MiddlewareAppInfo getAllMiddleWareList) {
		// TODO Auto-generated method stub
		return appInfoDao.getAllMiddleWareList();
	}

}
