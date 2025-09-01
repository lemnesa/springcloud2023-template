package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.FlowinstanceQuery;
import com.gec.zhs.entity.po.Flowinstance;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 工作流流程实例表 业务接口
 */
public interface FlowinstanceService {

	/**
	 * 根据条件查询列表
	 */
	List<Flowinstance> findListByParam(FlowinstanceQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(FlowinstanceQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Flowinstance> findListByPage(FlowinstanceQuery param);

	/**
	 * 新增
	 */
	Integer add(Flowinstance bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Flowinstance> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Flowinstance> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Flowinstance bean,FlowinstanceQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(FlowinstanceQuery param);

	/**
	 * 根据Id查询对象
	 */
	Flowinstance getFlowinstanceById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateFlowinstanceById(Flowinstance bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteFlowinstanceById(String id);

}