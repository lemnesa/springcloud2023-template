package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.WmsinboundordertblQuery;
import com.gec.zhs.entity.po.Wmsinboundordertbl;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.WmsinboundordertblMapper;
import com.gec.zhs.service.WmsinboundordertblService;
import com.gec.zhs.utils.StringTools;


/**
 * 入库通知单（入库订单） 业务接口实现
 */
@Service("wmsinboundordertblService")
public class WmsinboundordertblServiceImpl implements WmsinboundordertblService {

	@Resource
	private WmsinboundordertblMapper<Wmsinboundordertbl, WmsinboundordertblQuery> wmsinboundordertblMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Wmsinboundordertbl> findListByParam(WmsinboundordertblQuery param) {
		return this.wmsinboundordertblMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(WmsinboundordertblQuery param) {
		return this.wmsinboundordertblMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Wmsinboundordertbl> findListByPage(WmsinboundordertblQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Wmsinboundordertbl> list = this.findListByParam(param);
		PaginationResultVO<Wmsinboundordertbl> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Wmsinboundordertbl bean) {
		return this.wmsinboundordertblMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Wmsinboundordertbl> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.wmsinboundordertblMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Wmsinboundordertbl> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.wmsinboundordertblMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Wmsinboundordertbl bean, WmsinboundordertblQuery param) {
		StringTools.checkParam(param);
		return this.wmsinboundordertblMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(WmsinboundordertblQuery param) {
		StringTools.checkParam(param);
		return this.wmsinboundordertblMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Wmsinboundordertbl getWmsinboundordertblById(String id) {
		return this.wmsinboundordertblMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateWmsinboundordertblById(Wmsinboundordertbl bean, String id) {
		return this.wmsinboundordertblMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteWmsinboundordertblById(String id) {
		return this.wmsinboundordertblMapper.deleteById(id);
	}
}