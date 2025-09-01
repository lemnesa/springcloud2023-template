package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.FormQuery;
import com.gec.zhs.entity.po.Form;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.FormMapper;
import com.gec.zhs.service.FormService;
import com.gec.zhs.utils.StringTools;


/**
 * 表单模板表 业务接口实现
 */
@Service("formService")
public class FormServiceImpl implements FormService {

	@Resource
	private FormMapper<Form, FormQuery> formMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Form> findListByParam(FormQuery param) {
		return this.formMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(FormQuery param) {
		return this.formMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Form> findListByPage(FormQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Form> list = this.findListByParam(param);
		PaginationResultVO<Form> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Form bean) {
		return this.formMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Form> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.formMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Form> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.formMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Form bean, FormQuery param) {
		StringTools.checkParam(param);
		return this.formMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(FormQuery param) {
		StringTools.checkParam(param);
		return this.formMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Form getFormById(String id) {
		return this.formMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateFormById(Form bean, String id) {
		return this.formMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteFormById(String id) {
		return this.formMapper.deleteById(id);
	}
}