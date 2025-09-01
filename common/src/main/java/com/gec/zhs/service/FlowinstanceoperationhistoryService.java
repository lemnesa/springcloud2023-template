package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.FlowinstanceoperationhistoryQuery;
import com.gec.zhs.entity.po.Flowinstanceoperationhistory;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 工作流实例操作记录 业务接口
 */
public interface FlowinstanceoperationhistoryService {

	/**
	 * 根据条件查询列表
	 */
	List<Flowinstanceoperationhistory> findListByParam(FlowinstanceoperationhistoryQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(FlowinstanceoperationhistoryQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Flowinstanceoperationhistory> findListByPage(FlowinstanceoperationhistoryQuery param);

	/**
	 * 新增
	 */
	Integer add(Flowinstanceoperationhistory bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Flowinstanceoperationhistory> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Flowinstanceoperationhistory> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Flowinstanceoperationhistory bean,FlowinstanceoperationhistoryQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(FlowinstanceoperationhistoryQuery param);

	/**
	 * 根据Id查询对象
	 */
	Flowinstanceoperationhistory getFlowinstanceoperationhistoryById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateFlowinstanceoperationhistoryById(Flowinstanceoperationhistory bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteFlowinstanceoperationhistoryById(String id);

}