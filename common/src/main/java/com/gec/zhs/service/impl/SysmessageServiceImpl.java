package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.SysmessageQuery;
import com.gec.zhs.entity.po.Sysmessage;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.SysmessageMapper;
import com.gec.zhs.service.SysmessageService;
import com.gec.zhs.utils.StringTools;


/**
 * 系统消息表 业务接口实现
 */
@Service("sysmessageService")
public class SysmessageServiceImpl implements SysmessageService {

	@Resource
	private SysmessageMapper<Sysmessage, SysmessageQuery> sysmessageMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Sysmessage> findListByParam(SysmessageQuery param) {
		return this.sysmessageMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(SysmessageQuery param) {
		return this.sysmessageMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Sysmessage> findListByPage(SysmessageQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Sysmessage> list = this.findListByParam(param);
		PaginationResultVO<Sysmessage> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Sysmessage bean) {
		return this.sysmessageMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Sysmessage> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.sysmessageMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Sysmessage> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.sysmessageMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Sysmessage bean, SysmessageQuery param) {
		StringTools.checkParam(param);
		return this.sysmessageMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(SysmessageQuery param) {
		StringTools.checkParam(param);
		return this.sysmessageMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Sysmessage getSysmessageById(String id) {
		return this.sysmessageMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateSysmessageById(Sysmessage bean, String id) {
		return this.sysmessageMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteSysmessageById(String id) {
		return this.sysmessageMapper.deleteById(id);
	}
}