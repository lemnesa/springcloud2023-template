package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.CategoryQuery;
import com.gec.zhs.entity.po.Category;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 分类表，也可用作数据字典。表示一个全集，比如：男、女、未知。关联的分类类型表示按什么进行的分类，如：按照性别对人类对象集 业务接口
 */
public interface CategoryService {

	/**
	 * 根据条件查询列表
	 */
	List<Category> findListByParam(CategoryQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(CategoryQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Category> findListByPage(CategoryQuery param);

	/**
	 * 新增
	 */
	Integer add(Category bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Category> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Category> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Category bean,CategoryQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(CategoryQuery param);

	/**
	 * 根据Id查询对象
	 */
	Category getCategoryById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateCategoryById(Category bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteCategoryById(String id);

}