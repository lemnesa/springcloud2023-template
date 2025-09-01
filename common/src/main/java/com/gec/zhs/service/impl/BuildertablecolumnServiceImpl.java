package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.BuildertablecolumnQuery;
import com.gec.zhs.entity.po.Buildertablecolumn;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.BuildertablecolumnMapper;
import com.gec.zhs.service.BuildertablecolumnService;
import com.gec.zhs.utils.StringTools;


/**
 * 代码生成器的字段信息 业务接口实现
 */
@Service("buildertablecolumnService")
public class BuildertablecolumnServiceImpl implements BuildertablecolumnService {

	@Resource
	private BuildertablecolumnMapper<Buildertablecolumn, BuildertablecolumnQuery> buildertablecolumnMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Buildertablecolumn> findListByParam(BuildertablecolumnQuery param) {
		return this.buildertablecolumnMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(BuildertablecolumnQuery param) {
		return this.buildertablecolumnMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Buildertablecolumn> findListByPage(BuildertablecolumnQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Buildertablecolumn> list = this.findListByParam(param);
		PaginationResultVO<Buildertablecolumn> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Buildertablecolumn bean) {
		return this.buildertablecolumnMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Buildertablecolumn> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.buildertablecolumnMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Buildertablecolumn> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.buildertablecolumnMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Buildertablecolumn bean, BuildertablecolumnQuery param) {
		StringTools.checkParam(param);
		return this.buildertablecolumnMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(BuildertablecolumnQuery param) {
		StringTools.checkParam(param);
		return this.buildertablecolumnMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Buildertablecolumn getBuildertablecolumnById(String id) {
		return this.buildertablecolumnMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateBuildertablecolumnById(Buildertablecolumn bean, String id) {
		return this.buildertablecolumnMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteBuildertablecolumnById(String id) {
		return this.buildertablecolumnMapper.deleteById(id);
	}
}