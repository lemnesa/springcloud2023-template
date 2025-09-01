package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.SysmessageQuery;
import com.gec.zhs.entity.po.Sysmessage;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 系统消息表 业务接口
 */
public interface SysmessageService {

	/**
	 * 根据条件查询列表
	 */
	List<Sysmessage> findListByParam(SysmessageQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(SysmessageQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Sysmessage> findListByPage(SysmessageQuery param);

	/**
	 * 新增
	 */
	Integer add(Sysmessage bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Sysmessage> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Sysmessage> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Sysmessage bean,SysmessageQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(SysmessageQuery param);

	/**
	 * 根据Id查询对象
	 */
	Sysmessage getSysmessageById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateSysmessageById(Sysmessage bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteSysmessageById(String id);

}