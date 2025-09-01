package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.FlowschemeQuery;
import com.gec.zhs.entity.po.Flowscheme;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.FlowschemeMapper;
import com.gec.zhs.service.FlowschemeService;
import com.gec.zhs.utils.StringTools;


/**
 * 工作流模板信息表 业务接口实现
 */
@Service("flowschemeService")
public class FlowschemeServiceImpl implements FlowschemeService {

	@Resource
	private FlowschemeMapper<Flowscheme, FlowschemeQuery> flowschemeMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Flowscheme> findListByParam(FlowschemeQuery param) {
		return this.flowschemeMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(FlowschemeQuery param) {
		return this.flowschemeMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Flowscheme> findListByPage(FlowschemeQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Flowscheme> list = this.findListByParam(param);
		PaginationResultVO<Flowscheme> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Flowscheme bean) {
		return this.flowschemeMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Flowscheme> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowschemeMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Flowscheme> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.flowschemeMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Flowscheme bean, FlowschemeQuery param) {
		StringTools.checkParam(param);
		return this.flowschemeMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(FlowschemeQuery param) {
		StringTools.checkParam(param);
		return this.flowschemeMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Flowscheme getFlowschemeById(String id) {
		return this.flowschemeMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateFlowschemeById(Flowscheme bean, String id) {
		return this.flowschemeMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteFlowschemeById(String id) {
		return this.flowschemeMapper.deleteById(id);
	}
}