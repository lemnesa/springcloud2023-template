package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.OrgQuery;
import com.gec.zhs.entity.po.Org;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.OrgMapper;
import com.gec.zhs.service.OrgService;
import com.gec.zhs.utils.StringTools;


/**
 * 组织表 业务接口实现
 */
@Service("orgService")
public class OrgServiceImpl implements OrgService {

	@Resource
	private OrgMapper<Org, OrgQuery> orgMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Org> findListByParam(OrgQuery param) {
		return this.orgMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(OrgQuery param) {
		return this.orgMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Org> findListByPage(OrgQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Org> list = this.findListByParam(param);
		PaginationResultVO<Org> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Org bean) {
		return this.orgMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Org> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.orgMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Org> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.orgMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Org bean, OrgQuery param) {
		StringTools.checkParam(param);
		return this.orgMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(OrgQuery param) {
		StringTools.checkParam(param);
		return this.orgMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Org getOrgById(String id) {
		return this.orgMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateOrgById(Org bean, String id) {
		return this.orgMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteOrgById(String id) {
		return this.orgMapper.deleteById(id);
	}
}