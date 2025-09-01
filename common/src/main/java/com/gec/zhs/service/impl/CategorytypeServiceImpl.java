package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.CategorytypeQuery;
import com.gec.zhs.entity.po.Categorytype;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.CategorytypeMapper;
import com.gec.zhs.service.CategorytypeService;
import com.gec.zhs.utils.StringTools;


/**
 * 分类类型 业务接口实现
 */
@Service("categorytypeService")
public class CategorytypeServiceImpl implements CategorytypeService {

	@Resource
	private CategorytypeMapper<Categorytype, CategorytypeQuery> categorytypeMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Categorytype> findListByParam(CategorytypeQuery param) {
		return this.categorytypeMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(CategorytypeQuery param) {
		return this.categorytypeMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Categorytype> findListByPage(CategorytypeQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Categorytype> list = this.findListByParam(param);
		PaginationResultVO<Categorytype> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Categorytype bean) {
		return this.categorytypeMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Categorytype> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.categorytypeMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Categorytype> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.categorytypeMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Categorytype bean, CategorytypeQuery param) {
		StringTools.checkParam(param);
		return this.categorytypeMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(CategorytypeQuery param) {
		StringTools.checkParam(param);
		return this.categorytypeMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Categorytype getCategorytypeById(String id) {
		return this.categorytypeMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateCategorytypeById(Categorytype bean, String id) {
		return this.categorytypeMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteCategorytypeById(String id) {
		return this.categorytypeMapper.deleteById(id);
	}
}