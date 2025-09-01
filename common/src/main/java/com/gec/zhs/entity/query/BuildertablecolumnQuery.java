package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 代码生成器的字段信息参数
 */
public class BuildertablecolumnQuery extends BaseParam {


	/**
	 * 编号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 归属表编号
	 */
	private String tableid;

	private String tableidFuzzy;

	/**
	 * 表名称
	 */
	private String tablename;

	private String tablenameFuzzy;

	/**
	 * 列名称
	 */
	private String columnname;

	private String columnnameFuzzy;

	/**
	 * 列描述
	 */
	private String comment;

	private String commentFuzzy;

	/**
	 * 列类型
	 */
	private String columntype;

	private String columntypeFuzzy;

	/**
	 * 实体类型
	 */
	private String entitytype;

	private String entitytypeFuzzy;

	/**
	 * 实体名称
	 */
	private String entityname;

	private String entitynameFuzzy;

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

	private String querytypeFuzzy;

	/**
	 * 显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）
	 */
	private String htmltype;

	private String htmltypeFuzzy;

	/**
	 * 数据源（用于下拉框、复选框等取值）
	 */
	private String datasource;

	private String datasourceFuzzy;

	/**
	 * 编辑类型（文本框、文本域、下拉框、复选框、单选框、日期控件）
	 */
	private String edittype;

	private String edittypeFuzzy;

	/**
	 * 排序
	 */
	private Integer sort;

	/**
	 * 创建时间
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

	/**
	 * 创建人ID
	 */
	private String createuserid;

	private String createuseridFuzzy;

	/**
	 * 修改时间
	 */
	private String updatetime;

	private String updatetimeStart;

	private String updatetimeEnd;

	/**
	 * 修改人ID
	 */
	private String updateuserid;

	private String updateuseridFuzzy;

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

	private String updateusernameFuzzy;

	/**
	 * 创建人姓名
	 */
	private String createusername;

	private String createusernameFuzzy;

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

	public void setIdFuzzy(String idFuzzy){
		this.idFuzzy = idFuzzy;
	}

	public String getIdFuzzy(){
		return this.idFuzzy;
	}

	public void setTableid(String tableid){
		this.tableid = tableid;
	}

	public String getTableid(){
		return this.tableid;
	}

	public void setTableidFuzzy(String tableidFuzzy){
		this.tableidFuzzy = tableidFuzzy;
	}

	public String getTableidFuzzy(){
		return this.tableidFuzzy;
	}

	public void setTablename(String tablename){
		this.tablename = tablename;
	}

	public String getTablename(){
		return this.tablename;
	}

	public void setTablenameFuzzy(String tablenameFuzzy){
		this.tablenameFuzzy = tablenameFuzzy;
	}

	public String getTablenameFuzzy(){
		return this.tablenameFuzzy;
	}

	public void setColumnname(String columnname){
		this.columnname = columnname;
	}

	public String getColumnname(){
		return this.columnname;
	}

	public void setColumnnameFuzzy(String columnnameFuzzy){
		this.columnnameFuzzy = columnnameFuzzy;
	}

	public String getColumnnameFuzzy(){
		return this.columnnameFuzzy;
	}

	public void setComment(String comment){
		this.comment = comment;
	}

	public String getComment(){
		return this.comment;
	}

	public void setCommentFuzzy(String commentFuzzy){
		this.commentFuzzy = commentFuzzy;
	}

	public String getCommentFuzzy(){
		return this.commentFuzzy;
	}

	public void setColumntype(String columntype){
		this.columntype = columntype;
	}

	public String getColumntype(){
		return this.columntype;
	}

	public void setColumntypeFuzzy(String columntypeFuzzy){
		this.columntypeFuzzy = columntypeFuzzy;
	}

	public String getColumntypeFuzzy(){
		return this.columntypeFuzzy;
	}

	public void setEntitytype(String entitytype){
		this.entitytype = entitytype;
	}

	public String getEntitytype(){
		return this.entitytype;
	}

	public void setEntitytypeFuzzy(String entitytypeFuzzy){
		this.entitytypeFuzzy = entitytypeFuzzy;
	}

	public String getEntitytypeFuzzy(){
		return this.entitytypeFuzzy;
	}

	public void setEntityname(String entityname){
		this.entityname = entityname;
	}

	public String getEntityname(){
		return this.entityname;
	}

	public void setEntitynameFuzzy(String entitynameFuzzy){
		this.entitynameFuzzy = entitynameFuzzy;
	}

	public String getEntitynameFuzzy(){
		return this.entitynameFuzzy;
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

	public void setQuerytypeFuzzy(String querytypeFuzzy){
		this.querytypeFuzzy = querytypeFuzzy;
	}

	public String getQuerytypeFuzzy(){
		return this.querytypeFuzzy;
	}

	public void setHtmltype(String htmltype){
		this.htmltype = htmltype;
	}

	public String getHtmltype(){
		return this.htmltype;
	}

	public void setHtmltypeFuzzy(String htmltypeFuzzy){
		this.htmltypeFuzzy = htmltypeFuzzy;
	}

	public String getHtmltypeFuzzy(){
		return this.htmltypeFuzzy;
	}

	public void setDatasource(String datasource){
		this.datasource = datasource;
	}

	public String getDatasource(){
		return this.datasource;
	}

	public void setDatasourceFuzzy(String datasourceFuzzy){
		this.datasourceFuzzy = datasourceFuzzy;
	}

	public String getDatasourceFuzzy(){
		return this.datasourceFuzzy;
	}

	public void setEdittype(String edittype){
		this.edittype = edittype;
	}

	public String getEdittype(){
		return this.edittype;
	}

	public void setEdittypeFuzzy(String edittypeFuzzy){
		this.edittypeFuzzy = edittypeFuzzy;
	}

	public String getEdittypeFuzzy(){
		return this.edittypeFuzzy;
	}

	public void setSort(Integer sort){
		this.sort = sort;
	}

	public Integer getSort(){
		return this.sort;
	}

	public void setCreatetime(String createtime){
		this.createtime = createtime;
	}

	public String getCreatetime(){
		return this.createtime;
	}

	public void setCreatetimeStart(String createtimeStart){
		this.createtimeStart = createtimeStart;
	}

	public String getCreatetimeStart(){
		return this.createtimeStart;
	}
	public void setCreatetimeEnd(String createtimeEnd){
		this.createtimeEnd = createtimeEnd;
	}

	public String getCreatetimeEnd(){
		return this.createtimeEnd;
	}

	public void setCreateuserid(String createuserid){
		this.createuserid = createuserid;
	}

	public String getCreateuserid(){
		return this.createuserid;
	}

	public void setCreateuseridFuzzy(String createuseridFuzzy){
		this.createuseridFuzzy = createuseridFuzzy;
	}

	public String getCreateuseridFuzzy(){
		return this.createuseridFuzzy;
	}

	public void setUpdatetime(String updatetime){
		this.updatetime = updatetime;
	}

	public String getUpdatetime(){
		return this.updatetime;
	}

	public void setUpdatetimeStart(String updatetimeStart){
		this.updatetimeStart = updatetimeStart;
	}

	public String getUpdatetimeStart(){
		return this.updatetimeStart;
	}
	public void setUpdatetimeEnd(String updatetimeEnd){
		this.updatetimeEnd = updatetimeEnd;
	}

	public String getUpdatetimeEnd(){
		return this.updatetimeEnd;
	}

	public void setUpdateuserid(String updateuserid){
		this.updateuserid = updateuserid;
	}

	public String getUpdateuserid(){
		return this.updateuserid;
	}

	public void setUpdateuseridFuzzy(String updateuseridFuzzy){
		this.updateuseridFuzzy = updateuseridFuzzy;
	}

	public String getUpdateuseridFuzzy(){
		return this.updateuseridFuzzy;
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

	public void setUpdateusernameFuzzy(String updateusernameFuzzy){
		this.updateusernameFuzzy = updateusernameFuzzy;
	}

	public String getUpdateusernameFuzzy(){
		return this.updateusernameFuzzy;
	}

	public void setCreateusername(String createusername){
		this.createusername = createusername;
	}

	public String getCreateusername(){
		return this.createusername;
	}

	public void setCreateusernameFuzzy(String createusernameFuzzy){
		this.createusernameFuzzy = createusernameFuzzy;
	}

	public String getCreateusernameFuzzy(){
		return this.createusernameFuzzy;
	}

	public void setMaxlength(Integer maxlength){
		this.maxlength = maxlength;
	}

	public Integer getMaxlength(){
		return this.maxlength;
	}

}
