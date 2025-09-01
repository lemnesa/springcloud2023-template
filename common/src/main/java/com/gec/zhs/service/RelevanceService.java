package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.RelevanceQuery;
import com.gec.zhs.entity.po.Relevance;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 多对多关系集中映射 业务接口
 */
public interface RelevanceService {

	/**
	 * 根据条件查询列表
	 */
	List<Relevance> findListByParam(RelevanceQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(RelevanceQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Relevance> findListByPage(RelevanceQuery param);

	/**
	 * 新增
	 */
	Integer add(Relevance bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Relevance> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Relevance> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Relevance bean,RelevanceQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(RelevanceQuery param);

	/**
	 * 根据Id查询对象
	 */
	Relevance getRelevanceById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateRelevanceById(Relevance bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteRelevanceById(String id);

}