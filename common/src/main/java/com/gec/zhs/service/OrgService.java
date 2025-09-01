package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.OrgQuery;
import com.gec.zhs.entity.po.Org;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 组织表 业务接口
 */
public interface OrgService {

	/**
	 * 根据条件查询列表
	 */
	List<Org> findListByParam(OrgQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(OrgQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Org> findListByPage(OrgQuery param);

	/**
	 * 新增
	 */
	Integer add(Org bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Org> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Org> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Org bean,OrgQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(OrgQuery param);

	/**
	 * 根据Id查询对象
	 */
	Org getOrgById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateOrgById(Org bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteOrgById(String id);

}