package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.StockQuery;
import com.gec.zhs.entity.po.Stock;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 出入库信息表 业务接口
 */
public interface StockService {

	/**
	 * 根据条件查询列表
	 */
	List<Stock> findListByParam(StockQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(StockQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Stock> findListByPage(StockQuery param);

	/**
	 * 新增
	 */
	Integer add(Stock bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Stock> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Stock> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Stock bean,StockQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(StockQuery param);

	/**
	 * 根据Id查询对象
	 */
	Stock getStockById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateStockById(Stock bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteStockById(String id);

}