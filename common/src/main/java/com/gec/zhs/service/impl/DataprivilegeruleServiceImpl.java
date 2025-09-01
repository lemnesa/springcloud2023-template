package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.DataprivilegeruleQuery;
import com.gec.zhs.entity.po.Dataprivilegerule;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.DataprivilegeruleMapper;
import com.gec.zhs.service.DataprivilegeruleService;
import com.gec.zhs.utils.StringTools;


/**
 * 系统授权规制表 业务接口实现
 */
@Service("dataprivilegeruleService")
public class DataprivilegeruleServiceImpl implements DataprivilegeruleService {

	@Resource
	private DataprivilegeruleMapper<Dataprivilegerule, DataprivilegeruleQuery> dataprivilegeruleMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Dataprivilegerule> findListByParam(DataprivilegeruleQuery param) {
		return this.dataprivilegeruleMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(DataprivilegeruleQuery param) {
		return this.dataprivilegeruleMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Dataprivilegerule> findListByPage(DataprivilegeruleQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Dataprivilegerule> list = this.findListByParam(param);
		PaginationResultVO<Dataprivilegerule> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Dataprivilegerule bean) {
		return this.dataprivilegeruleMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Dataprivilegerule> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.dataprivilegeruleMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Dataprivilegerule> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.dataprivilegeruleMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Dataprivilegerule bean, DataprivilegeruleQuery param) {
		StringTools.checkParam(param);
		return this.dataprivilegeruleMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(DataprivilegeruleQuery param) {
		StringTools.checkParam(param);
		return this.dataprivilegeruleMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Dataprivilegerule getDataprivilegeruleById(String id) {
		return this.dataprivilegeruleMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateDataprivilegeruleById(Dataprivilegerule bean, String id) {
		return this.dataprivilegeruleMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteDataprivilegeruleById(String id) {
		return this.dataprivilegeruleMapper.deleteById(id);
	}
}