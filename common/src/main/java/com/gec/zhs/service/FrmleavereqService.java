package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.FrmleavereqQuery;
import com.gec.zhs.entity.po.Frmleavereq;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 模拟一个自定页面的表单，该数据会关联到流程实例FrmData，可用于复杂页面的设计及后期的数据分析 业务接口
 */
public interface FrmleavereqService {

	/**
	 * 根据条件查询列表
	 */
	List<Frmleavereq> findListByParam(FrmleavereqQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(FrmleavereqQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Frmleavereq> findListByPage(FrmleavereqQuery param);

	/**
	 * 新增
	 */
	Integer add(Frmleavereq bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Frmleavereq> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Frmleavereq> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Frmleavereq bean,FrmleavereqQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(FrmleavereqQuery param);

	/**
	 * 根据Id查询对象
	 */
	Frmleavereq getFrmleavereqById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateFrmleavereqById(Frmleavereq bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteFrmleavereqById(String id);

}