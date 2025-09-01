package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.ModuleQuery;
import com.gec.zhs.entity.po.Module;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 功能模块表 业务接口
 */
public interface ModuleService {

	/**
	 * 根据条件查询列表
	 */
	List<Module> findListByParam(ModuleQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(ModuleQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Module> findListByPage(ModuleQuery param);

	/**
	 * 新增
	 */
	Integer add(Module bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Module> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Module> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Module bean,ModuleQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(ModuleQuery param);

	/**
	 * 根据Id查询对象
	 */
	Module getModuleById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateModuleById(Module bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteModuleById(String id);

}