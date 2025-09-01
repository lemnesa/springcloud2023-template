package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.UploadfileQuery;
import com.gec.zhs.entity.po.Uploadfile;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 文件 业务接口
 */
public interface UploadfileService {

	/**
	 * 根据条件查询列表
	 */
	List<Uploadfile> findListByParam(UploadfileQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(UploadfileQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Uploadfile> findListByPage(UploadfileQuery param);

	/**
	 * 新增
	 */
	Integer add(Uploadfile bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Uploadfile> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Uploadfile> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Uploadfile bean,UploadfileQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(UploadfileQuery param);

	/**
	 * 根据Id查询对象
	 */
	Uploadfile getUploadfileById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateUploadfileById(Uploadfile bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteUploadfileById(String id);

}