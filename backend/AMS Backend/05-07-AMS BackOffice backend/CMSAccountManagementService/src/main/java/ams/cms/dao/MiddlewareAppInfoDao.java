package ams.cms.dao;

import java.util.List;

import ams.cms.model.MiddlewareAppInfo;

public interface MiddlewareAppInfoDao extends GenericDao<MiddlewareAppInfo> {

	int isAlreasyExists(MiddlewareAppInfo middlewareAppInfo);

	List<MiddlewareAppInfo> getAllMiddleWareList();

}
