package com.gec.zhs.mappers;

import org.apache.ibatis.annotations.Param;

/**
 * 应用 数据库操作接口
 */
public interface ApplicationMapper<T,P> extends BaseMapper<T,P> {

	/**
	 * 根据Appid更新
	 */
	 Integer updateByAppid(@Param("bean") T t,@Param("appid") String appid);


	/**
	 * 根据Appid删除
	 */
	 Integer deleteByAppid(@Param("appid") String appid);


	/**
	 * 根据Appid获取对象
	 */
	 T selectByAppid(@Param("appid") String appid);


}
