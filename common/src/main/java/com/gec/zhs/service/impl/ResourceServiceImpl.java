package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.ResourceQuery;
import com.gec.zhs.entity.po.Resource;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.ResourceMapper;
import com.gec.zhs.service.ResourceService;
import com.gec.zhs.utils.StringTools;


/**
 * 资源表 业务接口实现
 */
@Service("resourceService")
public class ResourceServiceImpl implements ResourceService {

	@Resource
	private ResourceMapper<Resource, ResourceQuery> resourceMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Resource> findListByParam(ResourceQuery param) {
		return this.resourceMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(ResourceQuery param) {
		return this.resourceMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Resource> findListByPage(ResourceQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Resource> list = this.findListByParam(param);
		PaginationResultVO<Resource> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Resource bean) {
		return this.resourceMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Resource> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.resourceMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Resource> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.resourceMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Resource bean, ResourceQuery param) {
		StringTools.checkParam(param);
		return this.resourceMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(ResourceQuery param) {
		StringTools.checkParam(param);
		return this.resourceMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Resource getResourceById(String id) {
		return this.resourceMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateResourceById(Resource bean, String id) {
		return this.resourceMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteResourceById(String id) {
		return this.resourceMapper.deleteById(id);
	}
}