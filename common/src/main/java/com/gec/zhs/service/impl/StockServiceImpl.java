package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.StockQuery;
import com.gec.zhs.entity.po.Stock;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.StockMapper;
import com.gec.zhs.service.StockService;
import com.gec.zhs.utils.StringTools;


/**
 * 出入库信息表 业务接口实现
 */
@Service("stockService")
public class StockServiceImpl implements StockService {

	@Resource
	private StockMapper<Stock, StockQuery> stockMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Stock> findListByParam(StockQuery param) {
		return this.stockMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(StockQuery param) {
		return this.stockMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Stock> findListByPage(StockQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Stock> list = this.findListByParam(param);
		PaginationResultVO<Stock> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Stock bean) {
		return this.stockMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Stock> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.stockMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Stock> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.stockMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Stock bean, StockQuery param) {
		StringTools.checkParam(param);
		return this.stockMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(StockQuery param) {
		StringTools.checkParam(param);
		return this.stockMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Stock getStockById(String id) {
		return this.stockMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateStockById(Stock bean, String id) {
		return this.stockMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteStockById(String id) {
		return this.stockMapper.deleteById(id);
	}
}