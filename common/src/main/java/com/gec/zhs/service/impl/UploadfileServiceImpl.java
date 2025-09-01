package com.gec.zhs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.gec.zhs.entity.enums.PageSize;
import com.gec.zhs.entity.query.UploadfileQuery;
import com.gec.zhs.entity.po.Uploadfile;
import com.gec.zhs.entity.vo.PaginationResultVO;
import com.gec.zhs.entity.query.SimplePage;
import com.gec.zhs.mappers.UploadfileMapper;
import com.gec.zhs.service.UploadfileService;
import com.gec.zhs.utils.StringTools;


/**
 * 文件 业务接口实现
 */
@Service("uploadfileService")
public class UploadfileServiceImpl implements UploadfileService {

	@Resource
	private UploadfileMapper<Uploadfile, UploadfileQuery> uploadfileMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Uploadfile> findListByParam(UploadfileQuery param) {
		return this.uploadfileMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(UploadfileQuery param) {
		return this.uploadfileMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Uploadfile> findListByPage(UploadfileQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Uploadfile> list = this.findListByParam(param);
		PaginationResultVO<Uploadfile> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Uploadfile bean) {
		return this.uploadfileMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Uploadfile> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.uploadfileMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Uploadfile> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.uploadfileMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Uploadfile bean, UploadfileQuery param) {
		StringTools.checkParam(param);
		return this.uploadfileMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(UploadfileQuery param) {
		StringTools.checkParam(param);
		return this.uploadfileMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Uploadfile getUploadfileById(String id) {
		return this.uploadfileMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateUploadfileById(Uploadfile bean, String id) {
		return this.uploadfileMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteUploadfileById(String id) {
		return this.uploadfileMapper.deleteById(id);
	}
}