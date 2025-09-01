package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.ApplicationQuery;
import com.gec.zhs.entity.po.Application;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.ApplicationMapper;
import com.gec.zhs.service.ApplicationService;
import com.gec.zhs.utils.StringTools;


/**
 * 应用 业务接口实现
 */
@Service("applicationService")
public class ApplicationServiceImpl implements ApplicationService {

	@Resource
	private ApplicationMapper<Application, ApplicationQuery> applicationMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Application> findListByParam(ApplicationQuery param) {
		return this.applicationMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(ApplicationQuery param) {
		return this.applicationMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Application> findListByPage(ApplicationQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Application> list = this.findListByParam(param);
		PaginationResultVO<Application> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Application bean) {
		return this.applicationMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Application> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.applicationMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Application> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.applicationMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Application bean, ApplicationQuery param) {
		StringTools.checkParam(param);
		return this.applicationMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(ApplicationQuery param) {
		StringTools.checkParam(param);
		return this.applicationMapper.deleteByParam(param);
	}

	/**
	 * 根据Appid获取对象
	 */
	@Override
	public Application getApplicationByAppid(String appid) {
		return this.applicationMapper.selectByAppid(appid);
	}

	/**
	 * 根据Appid修改
	 */
	@Override
	public Integer updateApplicationByAppid(Application bean, String appid) {
		return this.applicationMapper.updateByAppid(bean, appid);
	}

	/**
	 * 根据Appid删除
	 */
	@Override
	public Integer deleteApplicationByAppid(String appid) {
		return this.applicationMapper.deleteByAppid(appid);
	}
}