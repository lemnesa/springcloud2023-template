package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.ModuleelementQuery;
import com.gec.zhs.entity.po.Moduleelement;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 模块元素表(需要权限控制的按钮) 业务接口
 */
public interface ModuleelementService {

	/**
	 * 根据条件查询列表
	 */
	List<Moduleelement> findListByParam(ModuleelementQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(ModuleelementQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Moduleelement> findListByPage(ModuleelementQuery param);

	/**
	 * 新增
	 */
	Integer add(Moduleelement bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Moduleelement> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Moduleelement> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Moduleelement bean,ModuleelementQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(ModuleelementQuery param);

	/**
	 * 根据Id查询对象
	 */
	Moduleelement getModuleelementById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateModuleelementById(Moduleelement bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteModuleelementById(String id);

}