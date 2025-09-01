package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.BuildertableQuery;
import com.gec.zhs.entity.po.Buildertable;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 代码生成器的表信息 业务接口
 */
public interface BuildertableService {

	/**
	 * 根据条件查询列表
	 */
	List<Buildertable> findListByParam(BuildertableQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(BuildertableQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Buildertable> findListByPage(BuildertableQuery param);

	/**
	 * 新增
	 */
	Integer add(Buildertable bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Buildertable> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Buildertable> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Buildertable bean,BuildertableQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(BuildertableQuery param);

	/**
	 * 根据Id查询对象
	 */
	Buildertable getBuildertableById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateBuildertableById(Buildertable bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteBuildertableById(String id);

}