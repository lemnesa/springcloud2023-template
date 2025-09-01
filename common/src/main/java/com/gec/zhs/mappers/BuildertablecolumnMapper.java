package com.gec.zhs.mappers;

import org.apache.ibatis.annotations.Param;

/**
 * 代码生成器的字段信息 数据库操作接口
 */
public interface BuildertablecolumnMapper<T,P> extends BaseMapper<T,P> {

	/**
	 * 根据Id更新
	 */
	 Integer updateById(@Param("bean") T t,@Param("id") String id);


	/**
	 * 根据Id删除
	 */
	 Integer deleteById(@Param("id") String id);


	/**
	 * 根据Id获取对象
	 */
	 T selectById(@Param("id") String id);


}
