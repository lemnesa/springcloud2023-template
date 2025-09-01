package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.WmsinboundorderdtblQuery;
import com.gec.zhs.entity.po.Wmsinboundorderdtbl;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 入库通知单明细 业务接口
 */
public interface WmsinboundorderdtblService {

	/**
	 * 根据条件查询列表
	 */
	List<Wmsinboundorderdtbl> findListByParam(WmsinboundorderdtblQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(WmsinboundorderdtblQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Wmsinboundorderdtbl> findListByPage(WmsinboundorderdtblQuery param);

	/**
	 * 新增
	 */
	Integer add(Wmsinboundorderdtbl bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Wmsinboundorderdtbl> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Wmsinboundorderdtbl> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Wmsinboundorderdtbl bean,WmsinboundorderdtblQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(WmsinboundorderdtblQuery param);

	/**
	 * 根据IdAndOrderid查询对象
	 */
	Wmsinboundorderdtbl getWmsinboundorderdtblByIdAndOrderid(String id,String orderid);


	/**
	 * 根据IdAndOrderid修改
	 */
	Integer updateWmsinboundorderdtblByIdAndOrderid(Wmsinboundorderdtbl bean,String id,String orderid);


	/**
	 * 根据IdAndOrderid删除
	 */
	Integer deleteWmsinboundorderdtblByIdAndOrderid(String id,String orderid);

}