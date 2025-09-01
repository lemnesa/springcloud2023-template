package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.OpenjobQuery;
import com.gec.zhs.entity.po.Openjob;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.OpenjobMapper;
import com.gec.zhs.service.OpenjobService;
import com.gec.zhs.utils.StringTools;


/**
 * 定时任务 业务接口实现
 */
@Service("openjobService")
public class OpenjobServiceImpl implements OpenjobService {

	@Resource
	private OpenjobMapper<Openjob, OpenjobQuery> openjobMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Openjob> findListByParam(OpenjobQuery param) {
		return this.openjobMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(OpenjobQuery param) {
		return this.openjobMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Openjob> findListByPage(OpenjobQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Openjob> list = this.findListByParam(param);
		PaginationResultVO<Openjob> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Openjob bean) {
		return this.openjobMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Openjob> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.openjobMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Openjob> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.openjobMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Openjob bean, OpenjobQuery param) {
		StringTools.checkParam(param);
		return this.openjobMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(OpenjobQuery param) {
		StringTools.checkParam(param);
		return this.openjobMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Openjob getOpenjobById(String id) {
		return this.openjobMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateOpenjobById(Openjob bean, String id) {
		return this.openjobMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteOpenjobById(String id) {
		return this.openjobMapper.deleteById(id);
	}
}