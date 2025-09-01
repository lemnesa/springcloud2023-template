package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.FlowinstancetransitionhistoryQuery;
import com.gec.zhs.entity.po.Flowinstancetransitionhistory;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.FlowinstancetransitionhistoryMapper;
import com.gec.zhs.service.FlowinstancetransitionhistoryService;
import com.gec.zhs.utils.StringTools;


/**
 * 工作流实例流转历史记录 业务接口实现
 */
@Service("flowinstancetransitionhistoryService")
public class FlowinstancetransitionhistoryServiceImpl implements FlowinstancetransitionhistoryService {

	@Resource
	private FlowinstancetransitionhistoryMapper<Flowinstancetransitionhistory, FlowinstancetransitionhistoryQuery> flowinstancetransitionhistoryMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Flowinstancetransitionhistory> findListByParam(FlowinstancetransitionhistoryQuery param) {
		return this.flowinstancetransitionhistoryMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(FlowinstancetransitionhistoryQuery param) {
		return this.flowinstancetransitionhistoryMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Flowinstancetransitionhistory> findListByPage(FlowinstancetransitionhistoryQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Flowinstancetransitionhistory> list = this.findListByParam(param);
		PaginationResultVO<Flowinstancetransitionhistory> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Flowinstancetransitionhistory bean) {
		return this.flowinstancetransitionhistoryMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Flowinstancetransitionhistory> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowinstancetransitionhistoryMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Flowinstancetransitionhistory> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowinstancetransitionhistoryMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Flowinstancetransitionhistory bean, FlowinstancetransitionhistoryQuery param) {
		StringTools.checkParam(param);
		return this.flowinstancetransitionhistoryMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(FlowinstancetransitionhistoryQuery param) {
		StringTools.checkParam(param);
		return this.flowinstancetransitionhistoryMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Flowinstancetransitionhistory getFlowinstancetransitionhistoryById(String id) {
		return this.flowinstancetransitionhistoryMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateFlowinstancetransitionhistoryById(Flowinstancetransitionhistory bean, String id) {
		return this.flowinstancetransitionhistoryMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteFlowinstancetransitionhistoryById(String id) {
		return this.flowinstancetransitionhistoryMapper.deleteById(id);
	}
}