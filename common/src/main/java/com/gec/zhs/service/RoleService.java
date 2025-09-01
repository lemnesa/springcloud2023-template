package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.RoleQuery;
import com.gec.zhs.entity.po.Role;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 角色表 业务接口
 */
public interface RoleService {

	/**
	 * 根据条件查询列表
	 */
	List<Role> findListByParam(RoleQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(RoleQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Role> findListByPage(RoleQuery param);

	/**
	 * 新增
	 */
	Integer add(Role bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Role> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Role> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Role bean,RoleQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(RoleQuery param);

	/**
	 * 根据Id查询对象
	 */
	Role getRoleById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateRoleById(Role bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteRoleById(String id);

}