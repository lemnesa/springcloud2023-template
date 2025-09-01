package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.FrmleavereqQuery;
import com.gec.zhs.entity.po.Frmleavereq;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.FrmleavereqMapper;
import com.gec.zhs.service.FrmleavereqService;
import com.gec.zhs.utils.StringTools;


/**
 * 模拟一个自定页面的表单，该数据会关联到流程实例FrmData，可用于复杂页面的设计及后期的数据分析 业务接口实现
 */
@Service("frmleavereqService")
public class FrmleavereqServiceImpl implements FrmleavereqService {

	@Resource
	private FrmleavereqMapper<Frmleavereq, FrmleavereqQuery> frmleavereqMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Frmleavereq> findListByParam(FrmleavereqQuery param) {
		return this.frmleavereqMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(FrmleavereqQuery param) {
		return this.frmleavereqMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Frmleavereq> findListByPage(FrmleavereqQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Frmleavereq> list = this.findListByParam(param);
		PaginationResultVO<Frmleavereq> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Frmleavereq bean) {
		return this.frmleavereqMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Frmleavereq> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.frmleavereqMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Frmleavereq> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.frmleavereqMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Frmleavereq bean, FrmleavereqQuery param) {
		StringTools.checkParam(param);
		return this.frmleavereqMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(FrmleavereqQuery param) {
		StringTools.checkParam(param);
		return this.frmleavereqMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Frmleavereq getFrmleavereqById(String id) {
		return this.frmleavereqMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateFrmleavereqById(Frmleavereq bean, String id) {
		return this.frmleavereqMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteFrmleavereqById(String id) {
		return this.frmleavereqMapper.deleteById(id);
	}
}