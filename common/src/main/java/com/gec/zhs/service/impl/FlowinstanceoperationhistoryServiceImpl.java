package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.FlowinstanceoperationhistoryQuery;
import com.gec.zhs.entity.po.Flowinstanceoperationhistory;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.FlowinstanceoperationhistoryMapper;
import com.gec.zhs.service.FlowinstanceoperationhistoryService;
import com.gec.zhs.utils.StringTools;


/**
 * 工作流实例操作记录 业务接口实现
 */
@Service("flowinstanceoperationhistoryService")
public class FlowinstanceoperationhistoryServiceImpl implements FlowinstanceoperationhistoryService {

	@Resource
	private FlowinstanceoperationhistoryMapper<Flowinstanceoperationhistory, FlowinstanceoperationhistoryQuery> flowinstanceoperationhistoryMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Flowinstanceoperationhistory> findListByParam(FlowinstanceoperationhistoryQuery param) {
		return this.flowinstanceoperationhistoryMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(FlowinstanceoperationhistoryQuery param) {
		return this.flowinstanceoperationhistoryMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Flowinstanceoperationhistory> findListByPage(FlowinstanceoperationhistoryQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Flowinstanceoperationhistory> list = this.findListByParam(param);
		PaginationResultVO<Flowinstanceoperationhistory> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Flowinstanceoperationhistory bean) {
		return this.flowinstanceoperationhistoryMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Flowinstanceoperationhistory> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowinstanceoperationhistoryMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Flowinstanceoperationhistory> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowinstanceoperationhistoryMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Flowinstanceoperationhistory bean, FlowinstanceoperationhistoryQuery param) {
		StringTools.checkParam(param);
		return this.flowinstanceoperationhistoryMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(FlowinstanceoperationhistoryQuery param) {
		StringTools.checkParam(param);
		return this.flowinstanceoperationhistoryMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Flowinstanceoperationhistory getFlowinstanceoperationhistoryById(String id) {
		return this.flowinstanceoperationhistoryMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateFlowinstanceoperationhistoryById(Flowinstanceoperationhistory bean, String id) {
		return this.flowinstanceoperationhistoryMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteFlowinstanceoperationhistoryById(String id) {
		return this.flowinstanceoperationhistoryMapper.deleteById(id);
	}
}