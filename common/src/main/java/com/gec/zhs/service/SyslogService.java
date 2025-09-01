package com.gec.zhs.service;

import java.util.List;

import com.gec.zhs.entity.query.SyslogQuery;
import com.gec.zhs.entity.po.Syslog;
import com.gec.zhs.entity.vo.PaginationResultVO;


/**
 * 系统日志 业务接口
 */
public interface SyslogService {

	/**
	 * 根据条件查询列表
	 */
	List<Syslog> findListByParam(SyslogQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(SyslogQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Syslog> findListByPage(SyslogQuery param);

	/**
	 * 新增
	 */
	Integer add(Syslog bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Syslog> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Syslog> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Syslog bean,SyslogQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(SyslogQuery param);

	/**
	 * 根据Id查询对象
	 */
	Syslog getSyslogById(String id);


	/**
	 * 根据Id修改
	 */
	Integer updateSyslogById(Syslog bean,String id);


	/**
	 * 根据Id删除
	 */
	Integer deleteSyslogById(String id);

}