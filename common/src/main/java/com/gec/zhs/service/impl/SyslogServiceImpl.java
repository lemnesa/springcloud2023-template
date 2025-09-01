package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.SyslogQuery;
import com.gec.zhs.entity.po.Syslog;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.SyslogMapper;
import com.gec.zhs.service.SyslogService;
import com.gec.zhs.utils.StringTools;


/**
 * 系统日志 业务接口实现
 */
@Service("syslogService")
public class SyslogServiceImpl implements SyslogService {

	@Resource
	private SyslogMapper<Syslog, SyslogQuery> syslogMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Syslog> findListByParam(SyslogQuery param) {
		return this.syslogMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(SyslogQuery param) {
		return this.syslogMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Syslog> findListByPage(SyslogQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Syslog> list = this.findListByParam(param);
		PaginationResultVO<Syslog> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Syslog bean) {
		return this.syslogMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Syslog> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.syslogMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Syslog> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.syslogMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Syslog bean, SyslogQuery param) {
		StringTools.checkParam(param);
		return this.syslogMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(SyslogQuery param) {
		StringTools.checkParam(param);
		return this.syslogMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Syslog getSyslogById(String id) {
		return this.syslogMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateSyslogById(Syslog bean, String id) {
		return this.syslogMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteSyslogById(String id) {
		return this.syslogMapper.deleteById(id);
	}
}