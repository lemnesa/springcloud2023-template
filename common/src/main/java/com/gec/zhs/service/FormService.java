package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.FormQuery;
import com.gec.zhs.entity.po.Form;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 表单模板表 业务接口
 */
public interface FormService {

	/**
	 * 根据条件查询列表
	 */
	List<Form> findListByParam(FormQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(FormQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Form> findListByPage(FormQuery param);

	/**
	 * 新增
	 */
	Integer add(Form bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Form> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Form> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Form bean,FormQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(FormQuery param);

	/**
	 * 根据Id查询对象
	 */
	Form getFormById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateFormById(Form bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteFormById(String id);

}