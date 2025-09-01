package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.DataprivilegeruleQuery;
import com.gec.zhs.entity.po.Dataprivilegerule;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 系统授权规制表 业务接口
 */
public interface DataprivilegeruleService {

	/**
	 * 根据条件查询列表
	 */
	List<Dataprivilegerule> findListByParam(DataprivilegeruleQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(DataprivilegeruleQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Dataprivilegerule> findListByPage(DataprivilegeruleQuery param);

	/**
	 * 新增
	 */
	Integer add(Dataprivilegerule bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Dataprivilegerule> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Dataprivilegerule> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Dataprivilegerule bean,DataprivilegeruleQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(DataprivilegeruleQuery param);

	/**
	 * 根据Id查询对象
	 */
	Dataprivilegerule getDataprivilegeruleById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateDataprivilegeruleById(Dataprivilegerule bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteDataprivilegeruleById(String id);

}