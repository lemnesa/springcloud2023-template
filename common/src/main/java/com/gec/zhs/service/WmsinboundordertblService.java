package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.WmsinboundordertblQuery;
import com.gec.zhs.entity.po.Wmsinboundordertbl;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 入库通知单（入库订单） 业务接口
 */
public interface WmsinboundordertblService {

	/**
	 * 根据条件查询列表
	 */
	List<Wmsinboundordertbl> findListByParam(WmsinboundordertblQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(WmsinboundordertblQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Wmsinboundordertbl> findListByPage(WmsinboundordertblQuery param);

	/**
	 * 新增
	 */
	Integer add(Wmsinboundordertbl bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Wmsinboundordertbl> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Wmsinboundordertbl> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Wmsinboundordertbl bean,WmsinboundordertblQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(WmsinboundordertblQuery param);

	/**
	 * 根据Id查询对象
	 */
	Wmsinboundordertbl getWmsinboundordertblById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateWmsinboundordertblById(Wmsinboundordertbl bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteWmsinboundordertblById(String id);

}