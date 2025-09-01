package com.gec.zhs.mappers;

import org.apache.ibatis.annotations.Param;

/**
 * 入库通知单明细 数据库操作接口
 */
public interface WmsinboundorderdtblMapper<T,P> extends BaseMapper<T,P> {

	/**
	 * 根据IdAndOrderid更新
	 */
	 Integer updateByIdAndOrderid(@Param("bean") T t,@Param("id") String id,@Param("orderid") String orderid);


	/**
	 * 根据IdAndOrderid删除
	 */
	 Integer deleteByIdAndOrderid(@Param("id") String id,@Param("orderid") String orderid);


	/**
	 * 根据IdAndOrderid获取对象
	 */
	 T selectByIdAndOrderid(@Param("id") String id,@Param("orderid") String orderid);


}
