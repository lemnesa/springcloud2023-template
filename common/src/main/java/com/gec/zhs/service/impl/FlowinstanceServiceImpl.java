package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.FlowinstanceQuery;
import com.gec.zhs.entity.po.Flowinstance;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.FlowinstanceMapper;
import com.gec.zhs.service.FlowinstanceService;
import com.gec.zhs.utils.StringTools;


/**
 * 工作流流程实例表 业务接口实现
 */
@Service("flowinstanceService")
public class FlowinstanceServiceImpl implements FlowinstanceService {

	@Resource
	private FlowinstanceMapper<Flowinstance, FlowinstanceQuery> flowinstanceMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Flowinstance> findListByParam(FlowinstanceQuery param) {
		return this.flowinstanceMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(FlowinstanceQuery param) {
		return this.flowinstanceMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Flowinstance> findListByPage(FlowinstanceQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Flowinstance> list = this.findListByParam(param);
		PaginationResultVO<Flowinstance> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Flowinstance bean) {
		return this.flowinstanceMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Flowinstance> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowinstanceMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Flowinstance> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowinstanceMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Flowinstance bean, FlowinstanceQuery param) {
		StringTools.checkParam(param);
		return this.flowinstanceMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(FlowinstanceQuery param) {
		StringTools.checkParam(param);
		return this.flowinstanceMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Flowinstance getFlowinstanceById(String id) {
		return this.flowinstanceMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateFlowinstanceById(Flowinstance bean, String id) {
		return this.flowinstanceMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteFlowinstanceById(String id) {
		return this.flowinstanceMapper.deleteById(id);
	}
}