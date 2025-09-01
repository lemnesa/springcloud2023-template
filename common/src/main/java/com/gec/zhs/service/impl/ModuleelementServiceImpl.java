package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.ModuleelementQuery;
import com.gec.zhs.entity.po.Moduleelement;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.ModuleelementMapper;
import com.gec.zhs.service.ModuleelementService;
import com.gec.zhs.utils.StringTools;


/**
 * 模块元素表(需要权限控制的按钮) 业务接口实现
 */
@Service("moduleelementService")
public class ModuleelementServiceImpl implements ModuleelementService {

	@Resource
	private ModuleelementMapper<Moduleelement, ModuleelementQuery> moduleelementMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Moduleelement> findListByParam(ModuleelementQuery param) {
		return this.moduleelementMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(ModuleelementQuery param) {
		return this.moduleelementMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Moduleelement> findListByPage(ModuleelementQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Moduleelement> list = this.findListByParam(param);
		PaginationResultVO<Moduleelement> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Moduleelement bean) {
		return this.moduleelementMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Moduleelement> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.moduleelementMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Moduleelement> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.moduleelementMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Moduleelement bean, ModuleelementQuery param) {
		StringTools.checkParam(param);
		return this.moduleelementMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(ModuleelementQuery param) {
		StringTools.checkParam(param);
		return this.moduleelementMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Moduleelement getModuleelementById(String id) {
		return this.moduleelementMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateModuleelementById(Moduleelement bean, String id) {
		return this.moduleelementMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteModuleelementById(String id) {
		return this.moduleelementMapper.deleteById(id);
	}
}