package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.RelevanceQuery;
import com.gec.zhs.entity.po.Relevance;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.RelevanceMapper;
import com.gec.zhs.service.RelevanceService;
import com.gec.zhs.utils.StringTools;


/**
 * 多对多关系集中映射 业务接口实现
 */
@Service("relevanceService")
public class RelevanceServiceImpl implements RelevanceService {

	@Resource
	private RelevanceMapper<Relevance, RelevanceQuery> relevanceMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Relevance> findListByParam(RelevanceQuery param) {
		return this.relevanceMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(RelevanceQuery param) {
		return this.relevanceMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Relevance> findListByPage(RelevanceQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Relevance> list = this.findListByParam(param);
		PaginationResultVO<Relevance> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Relevance bean) {
		return this.relevanceMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Relevance> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.relevanceMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Relevance> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.relevanceMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Relevance bean, RelevanceQuery param) {
		StringTools.checkParam(param);
		return this.relevanceMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(RelevanceQuery param) {
		StringTools.checkParam(param);
		return this.relevanceMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Relevance getRelevanceById(String id) {
		return this.relevanceMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateRelevanceById(Relevance bean, String id) {
		return this.relevanceMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteRelevanceById(String id) {
		return this.relevanceMapper.deleteById(id);
	}
}