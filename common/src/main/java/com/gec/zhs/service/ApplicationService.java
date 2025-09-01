package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.ApplicationQuery;
import com.gec.zhs.entity.po.Application;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 应用 业务接口
 */
public interface ApplicationService {

	/**
	 * 根据条件查询列表
	 */
	List<Application> findListByParam(ApplicationQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(ApplicationQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Application> findListByPage(ApplicationQuery param);

	/**
	 * 新增
	 */
	Integer add(Application bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Application> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Application> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Application bean,ApplicationQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(ApplicationQuery param);

	/**
	 * 根据Appid查询对象
	 */
	Application getApplicationByAppid(String appid);


	/**
	 * 根据Appid修改
	 */
	Integer updateApplicationByAppid(Application bean,String appid);


	/**
	 * 根据Appid删除
	 */
	Integer deleteApplicationByAppid(String appid);

}