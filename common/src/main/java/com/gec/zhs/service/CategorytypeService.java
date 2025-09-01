package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.CategorytypeQuery;
import com.gec.zhs.entity.po.Categorytype;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 分类类型 业务接口
 */
public interface CategorytypeService {

	/**
	 * 根据条件查询列表
	 */
	List<Categorytype> findListByParam(CategorytypeQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(CategorytypeQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Categorytype> findListByPage(CategorytypeQuery param);

	/**
	 * 新增
	 */
	Integer add(Categorytype bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Categorytype> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Categorytype> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Categorytype bean,CategorytypeQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(CategorytypeQuery param);

	/**
	 * 根据Id查询对象
	 */
	Categorytype getCategorytypeById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateCategorytypeById(Categorytype bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteCategorytypeById(String id);

}