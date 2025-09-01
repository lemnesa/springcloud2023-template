package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.WmsinboundorderdtblQuery;
import com.gec.zhs.entity.po.Wmsinboundorderdtbl;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.WmsinboundorderdtblMapper;
import com.gec.zhs.service.WmsinboundorderdtblService;
import com.gec.zhs.utils.StringTools;


/**
 * 入库通知单明细 业务接口实现
 */
@Service("wmsinboundorderdtblService")
public class WmsinboundorderdtblServiceImpl implements WmsinboundorderdtblService {

	@Resource
	private WmsinboundorderdtblMapper<Wmsinboundorderdtbl, WmsinboundorderdtblQuery> wmsinboundorderdtblMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Wmsinboundorderdtbl> findListByParam(WmsinboundorderdtblQuery param) {
		return this.wmsinboundorderdtblMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(WmsinboundorderdtblQuery param) {
		return this.wmsinboundorderdtblMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Wmsinboundorderdtbl> findListByPage(WmsinboundorderdtblQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Wmsinboundorderdtbl> list = this.findListByParam(param);
		PaginationResultVO<Wmsinboundorderdtbl> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Wmsinboundorderdtbl bean) {
		return this.wmsinboundorderdtblMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Wmsinboundorderdtbl> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.wmsinboundorderdtblMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Wmsinboundorderdtbl> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.wmsinboundorderdtblMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Wmsinboundorderdtbl bean, WmsinboundorderdtblQuery param) {
		StringTools.checkParam(param);
		return this.wmsinboundorderdtblMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(WmsinboundorderdtblQuery param) {
		StringTools.checkParam(param);
		return this.wmsinboundorderdtblMapper.deleteByParam(param);
	}

	/**
	 * 根据IdAndOrderid获取对象
	 */
	@Override
	public Wmsinboundorderdtbl getWmsinboundorderdtblByIdAndOrderid(String id, String orderid) {
		return this.wmsinboundorderdtblMapper.selectByIdAndOrderid(id, orderid);
	}

	/**
	 * 根据IdAndOrderid修改
	 */
	@Override
	public Integer updateWmsinboundorderdtblByIdAndOrderid(Wmsinboundorderdtbl bean, String id, String orderid) {
		return this.wmsinboundorderdtblMapper.updateByIdAndOrderid(bean, id, orderid);
	}

	/**
	 * 根据IdAndOrderid删除
	 */
	@Override
	public Integer deleteWmsinboundorderdtblByIdAndOrderid(String id, String orderid) {
		return this.wmsinboundorderdtblMapper.deleteByIdAndOrderid(id, orderid);
	}
}