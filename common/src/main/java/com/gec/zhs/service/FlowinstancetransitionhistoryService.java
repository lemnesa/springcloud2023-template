package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.FlowinstancetransitionhistoryQuery;
import com.gec.zhs.entity.po.Flowinstancetransitionhistory;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 工作流实例流转历史记录 业务接口
 */
public interface FlowinstancetransitionhistoryService {

	/**
	 * 根据条件查询列表
	 */
	List<Flowinstancetransitionhistory> findListByParam(FlowinstancetransitionhistoryQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(FlowinstancetransitionhistoryQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Flowinstancetransitionhistory> findListByPage(FlowinstancetransitionhistoryQuery param);

	/**
	 * 新增
	 */
	Integer add(Flowinstancetransitionhistory bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Flowinstancetransitionhistory> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Flowinstancetransitionhistory> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Flowinstancetransitionhistory bean,FlowinstancetransitionhistoryQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(FlowinstancetransitionhistoryQuery param);

	/**
	 * 根据Id查询对象
	 */
	Flowinstancetransitionhistory getFlowinstancetransitionhistoryById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateFlowinstancetransitionhistoryById(Flowinstancetransitionhistory bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteFlowinstancetransitionhistoryById(String id);

}