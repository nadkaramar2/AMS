package ams.cms.services;

import java.util.List;

import ams.cms.model.MiddlewareAppInfo;

public interface MiddlewareAppInfoService {
	
	MiddlewareAppInfo addMiddlewareAppInfo(MiddlewareAppInfo middlewareAppInfo);

	public int isAlreasyExists(MiddlewareAppInfo middlewareAppInfo);

	List<MiddlewareAppInfo> getAllMiddleWareList(MiddlewareAppInfo middlewareAppInfo);

}
