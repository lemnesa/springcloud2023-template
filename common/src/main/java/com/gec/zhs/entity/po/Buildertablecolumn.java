package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 代码生成器的字段信息
 */
public class Buildertablecolumn implements Serializable {


	/**
	 * 编号
	 */
	private String id;

	/**
	 * 归属表编号
	 */
	private String tableid;

	/**
	 * 表名称
	 */
	private String tablename;

	/**
	 * 列名称
	 */
	private String columnname;

	/**
	 * 列描述
	 */
	private String comment;

	/**
	 * 列类型
	 */
	private String columntype;

	/**
	 * 实体类型
	 */
	private String entitytype;

	/**
	 * 实体名称
	 */
	private String entityname;

	/**
	 * 是否主键
	 */
	private Integer iskey;

	/**
	 * 是否自增
	 */
	private Integer isincrement;

	/**
	 * 是否必填
	 */
	private Integer isrequired;

	/**
	 * 是否为插入字段
	 */
	private Integer isinsert;

	/**
	 * 是否编辑字段
	 */
	private Integer isedit;

	/**
	 * 是否列表字段
	 */
	private Integer islist;

	/**
	 * 是否查询字段
	 */
	private Integer isquery;

	/**
	 * 查询方式（等于、不等于、大于、小于、范围）
	 */
	private String querytype;

	/**
	 * 显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）
	 */
	private String htmltype;

	/**
	 * 数据源（用于下拉框、复选框等取值）
	 */
	private String datasource;

	/**
	 * 编辑类型（文本框、文本域、下拉框、复选框、单选框、日期控件）
	 */
	private String edittype;

	/**
	 * 排序
	 */
	private Integer sort;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 创建人ID
	 */
	private String createuserid;

	/**
	 * 修改时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updatetime;

	/**
	 * 修改人ID
	 */
	private String updateuserid;

	/**
	 * 修改时的行位置
	 */
	private Integer editrow;

	/**
	 * 修改时的列位置
	 */
	private Integer editcol;

	/**
	 * 修改人姓名
	 */
	private String updateusername;

	/**
	 * 创建人姓名
	 */
	private String createusername;

	/**
	 * 最大长度
	 */
	private Integer maxlength;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setTableid(String tableid){
		this.tableid = tableid;
	}

	public String getTableid(){
		return this.tableid;
	}

	public void setTablename(String tablename){
		this.tablename = tablename;
	}

	public String getTablename(){
		return this.tablename;
	}

	public void setColumnname(String columnname){
		this.columnname = columnname;
	}

	public String getColumnname(){
		return this.columnname;
	}

	public void setComment(String comment){
		this.comment = comment;
	}

	public String getComment(){
		return this.comment;
	}

	public void setColumntype(String columntype){
		this.columntype = columntype;
	}

	public String getColumntype(){
		return this.columntype;
	}

	public void setEntitytype(String entitytype){
		this.entitytype = entitytype;
	}

	public String getEntitytype(){
		return this.entitytype;
	}

	public void setEntityname(String entityname){
		this.entityname = entityname;
	}

	public String getEntityname(){
		return this.entityname;
	}

	public void setIskey(Integer iskey){
		this.iskey = iskey;
	}

	public Integer getIskey(){
		return this.iskey;
	}

	public void setIsincrement(Integer isincrement){
		this.isincrement = isincrement;
	}

	public Integer getIsincrement(){
		return this.isincrement;
	}

	public void setIsrequired(Integer isrequired){
		this.isrequired = isrequired;
	}

	public Integer getIsrequired(){
		return this.isrequired;
	}

	public void setIsinsert(Integer isinsert){
		this.isinsert = isinsert;
	}

	public Integer getIsinsert(){
		return this.isinsert;
	}

	public void setIsedit(Integer isedit){
		this.isedit = isedit;
	}

	public Integer getIsedit(){
		return this.isedit;
	}

	public void setIslist(Integer islist){
		this.islist = islist;
	}

	public Integer getIslist(){
		return this.islist;
	}

	public void setIsquery(Integer isquery){
		this.isquery = isquery;
	}

	public Integer getIsquery(){
		return this.isquery;
	}

	public void setQuerytype(String querytype){
		this.querytype = querytype;
	}

	public String getQuerytype(){
		return this.querytype;
	}

	public void setHtmltype(String htmltype){
		this.htmltype = htmltype;
	}

	public String getHtmltype(){
		return this.htmltype;
	}

	public void setDatasource(String datasource){
		this.datasource = datasource;
	}

	public String getDatasource(){
		return this.datasource;
	}

	public void setEdittype(String edittype){
		this.edittype = edittype;
	}

	public String getEdittype(){
		return this.edittype;
	}

	public void setSort(Integer sort){
		this.sort = sort;
	}

	public Integer getSort(){
		return this.sort;
	}

	public void setCreatetime(Date createtime){
		this.createtime = createtime;
	}

	public Date getCreatetime(){
		return this.createtime;
	}

	public void setCreateuserid(String createuserid){
		this.createuserid = createuserid;
	}

	public String getCreateuserid(){
		return this.createuserid;
	}

	public void setUpdatetime(Date updatetime){
		this.updatetime = updatetime;
	}

	public Date getUpdatetime(){
		return this.updatetime;
	}

	public void setUpdateuserid(String updateuserid){
		this.updateuserid = updateuserid;
	}

	public String getUpdateuserid(){
		return this.updateuserid;
	}

	public void setEditrow(Integer editrow){
		this.editrow = editrow;
	}

	public Integer getEditrow(){
		return this.editrow;
	}

	public void setEditcol(Integer editcol){
		this.editcol = editcol;
	}

	public Integer getEditcol(){
		return this.editcol;
	}

	public void setUpdateusername(String updateusername){
		this.updateusername = updateusername;
	}

	public String getUpdateusername(){
		return this.updateusername;
	}

	public void setCreateusername(String createusername){
		this.createusername = createusername;
	}

	public String getCreateusername(){
		return this.createusername;
	}

	public void setMaxlength(Integer maxlength){
		this.maxlength = maxlength;
	}

	public Integer getMaxlength(){
		return this.maxlength;
	}

	@Override
	public String toString (){
		return "编号:"+(id == null ? "空" : id)+"，归属表编号:"+(tableid == null ? "空" : tableid)+"，表名称:"+(tablename == null ? "空" : tablename)+"，列名称:"+(columnname == null ? "空" : columnname)+"，列描述:"+(comment == null ? "空" : comment)+"，列类型:"+(columntype == null ? "空" : columntype)+"，实体类型:"+(entitytype == null ? "空" : entitytype)+"，实体名称:"+(entityname == null ? "空" : entityname)+"，是否主键:"+(iskey == null ? "空" : iskey)+"，是否自增:"+(isincrement == null ? "空" : isincrement)+"，是否必填:"+(isrequired == null ? "空" : isrequired)+"，是否为插入字段:"+(isinsert == null ? "空" : isinsert)+"，是否编辑字段:"+(isedit == null ? "空" : isedit)+"，是否列表字段:"+(islist == null ? "空" : islist)+"，是否查询字段:"+(isquery == null ? "空" : isquery)+"，查询方式（等于、不等于、大于、小于、范围）:"+(querytype == null ? "空" : querytype)+"，显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）:"+(htmltype == null ? "空" : htmltype)+"，数据源（用于下拉框、复选框等取值）:"+(datasource == null ? "空" : datasource)+"，编辑类型（文本框、文本域、下拉框、复选框、单选框、日期控件）:"+(edittype == null ? "空" : edittype)+"，排序:"+(sort == null ? "空" : sort)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，修改时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，修改人ID:"+(updateuserid == null ? "空" : updateuserid)+"，修改时的行位置:"+(editrow == null ? "空" : editrow)+"，修改时的列位置:"+(editcol == null ? "空" : editcol)+"，修改人姓名:"+(updateusername == null ? "空" : updateusername)+"，创建人姓名:"+(createusername == null ? "空" : createusername)+"，最大长度:"+(maxlength == null ? "空" : maxlength);
	}
}
