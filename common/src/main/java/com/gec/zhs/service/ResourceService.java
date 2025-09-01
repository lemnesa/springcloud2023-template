package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.ResourceQuery;
import com.gec.zhs.entity.po.Resource;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 资源表 业务接口
 */
public interface ResourceService {

	/**
	 * 根据条件查询列表
	 */
	List<Resource> findListByParam(ResourceQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(ResourceQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Resource> findListByPage(ResourceQuery param);

	/**
	 * 新增
	 */
	Integer add(Resource bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Resource> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Resource> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Resource bean,ResourceQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(ResourceQuery param);

	/**
	 * 根据Id查询对象
	 */
	Resource getResourceById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateResourceById(Resource bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteResourceById(String id);

}