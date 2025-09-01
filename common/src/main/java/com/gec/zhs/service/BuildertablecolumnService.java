package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.BuildertablecolumnQuery;
import com.gec.zhs.entity.po.Buildertablecolumn;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 代码生成器的字段信息 业务接口
 */
public interface BuildertablecolumnService {

	/**
	 * 根据条件查询列表
	 */
	List<Buildertablecolumn> findListByParam(BuildertablecolumnQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(BuildertablecolumnQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Buildertablecolumn> findListByPage(BuildertablecolumnQuery param);

	/**
	 * 新增
	 */
	Integer add(Buildertablecolumn bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Buildertablecolumn> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Buildertablecolumn> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Buildertablecolumn bean,BuildertablecolumnQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(BuildertablecolumnQuery param);

	/**
	 * 根据Id查询对象
	 */
	Buildertablecolumn getBuildertablecolumnById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateBuildertablecolumnById(Buildertablecolumn bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteBuildertablecolumnById(String id);

}