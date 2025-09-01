package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.FlowschemeQuery;
import com.gec.zhs.entity.po.Flowscheme;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 工作流模板信息表 业务接口
 */
public interface FlowschemeService {

	/**
	 * 根据条件查询列表
	 */
	List<Flowscheme> findListByParam(FlowschemeQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(FlowschemeQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Flowscheme> findListByPage(FlowschemeQuery param);

	/**
	 * 新增
	 */
	Integer add(Flowscheme bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Flowscheme> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Flowscheme> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Flowscheme bean,FlowschemeQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(FlowschemeQuery param);

	/**
	 * 根据Id查询对象
	 */
	Flowscheme getFlowschemeById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateFlowschemeById(Flowscheme bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteFlowschemeById(String id);

}