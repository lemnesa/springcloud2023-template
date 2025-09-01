package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 表单模板表参数
 */
public class FormQuery extends BaseParam {


	/**
	 * 表单模板Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 表单名称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 表单类型，0：默认动态表单；1：Web自定义表单
	 */
	private Integer frmtype;

	/**
	 * 系统页面标识，当表单类型为用Web自定义的表单时，需要标识加载哪个页面
	 */
	private String webid;

	private String webidFuzzy;

	/**
	 * 字段个数
	 */
	private Integer fields;

	/**
	 * 表单中的控件属性描述
	 */
	private String contentdata;

	private String contentdataFuzzy;

	/**
	 * 表单控件位置模板
	 */
	private String contentparse;

	private String contentparseFuzzy;

	/**
	 * 表单原html模板未经处理的
	 */
	private String content;

	private String contentFuzzy;

	/**
	 * 排序码
	 */
	private Integer sortcode;

	/**
	 * 删除标记
	 */
	private Integer deletemark;

	/**
	 * 数据库名称
	 */
	private String dbname;

	private String dbnameFuzzy;

	/**
	 * 有效
	 */
	private Integer disabled;

	/**
	 * 备注
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 创建时间
	 */
	private String createdate;

	private String createdateStart;

	private String createdateEnd;

	/**
	 * 创建用户主键
	 */
	private String createuserid;

	private String createuseridFuzzy;

	/**
	 * 创建用户
	 */
	private String createusername;

	private String createusernameFuzzy;

	/**
	 * 修改时间
	 */
	private String modifydate;

	private String modifydateStart;

	private String modifydateEnd;

	/**
	 * 修改用户主键
	 */
	private String modifyuserid;

	private String modifyuseridFuzzy;

	/**
	 * 修改用户
	 */
	private String modifyusername;

	private String modifyusernameFuzzy;

	/**
	 * 所属部门
	 */
	private String orgid;

	private String orgidFuzzy;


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

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setNameFuzzy(String nameFuzzy){
		this.nameFuzzy = nameFuzzy;
	}

	public String getNameFuzzy(){
		return this.nameFuzzy;
	}

	public void setFrmtype(Integer frmtype){
		this.frmtype = frmtype;
	}

	public Integer getFrmtype(){
		return this.frmtype;
	}

	public void setWebid(String webid){
		this.webid = webid;
	}

	public String getWebid(){
		return this.webid;
	}

	public void setWebidFuzzy(String webidFuzzy){
		this.webidFuzzy = webidFuzzy;
	}

	public String getWebidFuzzy(){
		return this.webidFuzzy;
	}

	public void setFields(Integer fields){
		this.fields = fields;
	}

	public Integer getFields(){
		return this.fields;
	}

	public void setContentdata(String contentdata){
		this.contentdata = contentdata;
	}

	public String getContentdata(){
		return this.contentdata;
	}

	public void setContentdataFuzzy(String contentdataFuzzy){
		this.contentdataFuzzy = contentdataFuzzy;
	}

	public String getContentdataFuzzy(){
		return this.contentdataFuzzy;
	}

	public void setContentparse(String contentparse){
		this.contentparse = contentparse;
	}

	public String getContentparse(){
		return this.contentparse;
	}

	public void setContentparseFuzzy(String contentparseFuzzy){
		this.contentparseFuzzy = contentparseFuzzy;
	}

	public String getContentparseFuzzy(){
		return this.contentparseFuzzy;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return this.content;
	}

	public void setContentFuzzy(String contentFuzzy){
		this.contentFuzzy = contentFuzzy;
	}

	public String getContentFuzzy(){
		return this.contentFuzzy;
	}

	public void setSortcode(Integer sortcode){
		this.sortcode = sortcode;
	}

	public Integer getSortcode(){
		return this.sortcode;
	}

	public void setDeletemark(Integer deletemark){
		this.deletemark = deletemark;
	}

	public Integer getDeletemark(){
		return this.deletemark;
	}

	public void setDbname(String dbname){
		this.dbname = dbname;
	}

	public String getDbname(){
		return this.dbname;
	}

	public void setDbnameFuzzy(String dbnameFuzzy){
		this.dbnameFuzzy = dbnameFuzzy;
	}

	public String getDbnameFuzzy(){
		return this.dbnameFuzzy;
	}

	public void setDisabled(Integer disabled){
		this.disabled = disabled;
	}

	public Integer getDisabled(){
		return this.disabled;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return this.description;
	}

	public void setDescriptionFuzzy(String descriptionFuzzy){
		this.descriptionFuzzy = descriptionFuzzy;
	}

	public String getDescriptionFuzzy(){
		return this.descriptionFuzzy;
	}

	public void setCreatedate(String createdate){
		this.createdate = createdate;
	}

	public String getCreatedate(){
		return this.createdate;
	}

	public void setCreatedateStart(String createdateStart){
		this.createdateStart = createdateStart;
	}

	public String getCreatedateStart(){
		return this.createdateStart;
	}
	public void setCreatedateEnd(String createdateEnd){
		this.createdateEnd = createdateEnd;
	}

	public String getCreatedateEnd(){
		return this.createdateEnd;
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

	public void setModifydate(String modifydate){
		this.modifydate = modifydate;
	}

	public String getModifydate(){
		return this.modifydate;
	}

	public void setModifydateStart(String modifydateStart){
		this.modifydateStart = modifydateStart;
	}

	public String getModifydateStart(){
		return this.modifydateStart;
	}
	public void setModifydateEnd(String modifydateEnd){
		this.modifydateEnd = modifydateEnd;
	}

	public String getModifydateEnd(){
		return this.modifydateEnd;
	}

	public void setModifyuserid(String modifyuserid){
		this.modifyuserid = modifyuserid;
	}

	public String getModifyuserid(){
		return this.modifyuserid;
	}

	public void setModifyuseridFuzzy(String modifyuseridFuzzy){
		this.modifyuseridFuzzy = modifyuseridFuzzy;
	}

	public String getModifyuseridFuzzy(){
		return this.modifyuseridFuzzy;
	}

	public void setModifyusername(String modifyusername){
		this.modifyusername = modifyusername;
	}

	public String getModifyusername(){
		return this.modifyusername;
	}

	public void setModifyusernameFuzzy(String modifyusernameFuzzy){
		this.modifyusernameFuzzy = modifyusernameFuzzy;
	}

	public String getModifyusernameFuzzy(){
		return this.modifyusernameFuzzy;
	}

	public void setOrgid(String orgid){
		this.orgid = orgid;
	}

	public String getOrgid(){
		return this.orgid;
	}

	public void setOrgidFuzzy(String orgidFuzzy){
		this.orgidFuzzy = orgidFuzzy;
	}

	public String getOrgidFuzzy(){
		return this.orgidFuzzy;
	}

}
