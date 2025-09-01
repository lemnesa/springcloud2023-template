package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.OpenjobQuery;
import com.gec.zhs.entity.po.Openjob;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 定时任务 业务接口
 */
public interface OpenjobService {

	/**
	 * 根据条件查询列表
	 */
	List<Openjob> findListByParam(OpenjobQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(OpenjobQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Openjob> findListByPage(OpenjobQuery param);

	/**
	 * 新增
	 */
	Integer add(Openjob bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Openjob> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Openjob> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Openjob bean,OpenjobQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(OpenjobQuery param);

	/**
	 * 根据Id查询对象
	 */
	Openjob getOpenjobById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateOpenjobById(Openjob bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteOpenjobById(String id);

}