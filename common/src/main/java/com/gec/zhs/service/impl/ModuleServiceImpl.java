package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.ModuleQuery;
import com.gec.zhs.entity.po.Module;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.ModuleMapper;
import com.gec.zhs.service.ModuleService;
import com.gec.zhs.utils.StringTools;


/**
 * 功能模块表 业务接口实现
 */
@Service("moduleService")
public class ModuleServiceImpl implements ModuleService {

	@Resource
	private ModuleMapper<Module, ModuleQuery> moduleMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Module> findListByParam(ModuleQuery param) {
		return this.moduleMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(ModuleQuery param) {
		return this.moduleMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Module> findListByPage(ModuleQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Module> list = this.findListByParam(param);
		PaginationResultVO<Module> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Module bean) {
		return this.moduleMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Module> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.moduleMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Module> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.moduleMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Module bean, ModuleQuery param) {
		StringTools.checkParam(param);
		return this.moduleMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(ModuleQuery param) {
		StringTools.checkParam(param);
		return this.moduleMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Module getModuleById(String id) {
		return this.moduleMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateModuleById(Module bean, String id) {
		return this.moduleMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteModuleById(String id) {
		return this.moduleMapper.deleteById(id);
	}
}