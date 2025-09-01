package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.BuildertableQuery;
import com.gec.zhs.entity.po.Buildertable;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.BuildertableMapper;
import com.gec.zhs.service.BuildertableService;
import com.gec.zhs.utils.StringTools;


/**
 * 代码生成器的表信息 业务接口实现
 */
@Service("buildertableService")
public class BuildertableServiceImpl implements BuildertableService {

	@Resource
	private BuildertableMapper<Buildertable, BuildertableQuery> buildertableMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Buildertable> findListByParam(BuildertableQuery param) {
		return this.buildertableMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(BuildertableQuery param) {
		return this.buildertableMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Buildertable> findListByPage(BuildertableQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Buildertable> list = this.findListByParam(param);
		PaginationResultVO<Buildertable> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Buildertable bean) {
		return this.buildertableMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Buildertable> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.buildertableMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Buildertable> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.buildertableMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Buildertable bean, BuildertableQuery param) {
		StringTools.checkParam(param);
		return this.buildertableMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(BuildertableQuery param) {
		StringTools.checkParam(param);
		return this.buildertableMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Buildertable getBuildertableById(String id) {
		return this.buildertableMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateBuildertableById(Buildertable bean, String id) {
		return this.buildertableMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteBuildertableById(String id) {
		return this.buildertableMapper.deleteById(id);
	}
}