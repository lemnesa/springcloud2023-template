package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 工作流模板信息表参数
 */
public class FlowschemeQuery extends BaseParam {


	/**
	 * 主键Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 流程编号
	 */
	private String schemecode;

	private String schemecodeFuzzy;

	/**
	 * 流程名称
	 */
	private String schemename;

	private String schemenameFuzzy;

	/**
	 * 流程分类
	 */
	private String schemetype;

	private String schemetypeFuzzy;

	/**
	 * 流程内容版本
	 */
	private String schemeversion;

	private String schemeversionFuzzy;

	/**
	 * 流程模板使用者
	 */
	private String schemecanuser;

	private String schemecanuserFuzzy;

	/**
	 * 流程内容
	 */
	private String schemecontent;

	private String schemecontentFuzzy;

	/**
	 * 表单ID
	 */
	private String frmid;

	private String frmidFuzzy;

	/**
	 * 表单类型
	 */
	private Integer frmtype;

	/**
	 * 模板权限类型：0完全公开,1指定部门/人员
	 */
	private Integer authorizetype;

	/**
	 * 排序码
	 */
	private Integer sortcode;

	/**
	 * 删除标记
	 */
	private Integer deletemark;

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

	public void setSchemecode(String schemecode){
		this.schemecode = schemecode;
	}

	public String getSchemecode(){
		return this.schemecode;
	}

	public void setSchemecodeFuzzy(String schemecodeFuzzy){
		this.schemecodeFuzzy = schemecodeFuzzy;
	}

	public String getSchemecodeFuzzy(){
		return this.schemecodeFuzzy;
	}

	public void setSchemename(String schemename){
		this.schemename = schemename;
	}

	public String getSchemename(){
		return this.schemename;
	}

	public void setSchemenameFuzzy(String schemenameFuzzy){
		this.schemenameFuzzy = schemenameFuzzy;
	}

	public String getSchemenameFuzzy(){
		return this.schemenameFuzzy;
	}

	public void setSchemetype(String schemetype){
		this.schemetype = schemetype;
	}

	public String getSchemetype(){
		return this.schemetype;
	}

	public void setSchemetypeFuzzy(String schemetypeFuzzy){
		this.schemetypeFuzzy = schemetypeFuzzy;
	}

	public String getSchemetypeFuzzy(){
		return this.schemetypeFuzzy;
	}

	public void setSchemeversion(String schemeversion){
		this.schemeversion = schemeversion;
	}

	public String getSchemeversion(){
		return this.schemeversion;
	}

	public void setSchemeversionFuzzy(String schemeversionFuzzy){
		this.schemeversionFuzzy = schemeversionFuzzy;
	}

	public String getSchemeversionFuzzy(){
		return this.schemeversionFuzzy;
	}

	public void setSchemecanuser(String schemecanuser){
		this.schemecanuser = schemecanuser;
	}

	public String getSchemecanuser(){
		return this.schemecanuser;
	}

	public void setSchemecanuserFuzzy(String schemecanuserFuzzy){
		this.schemecanuserFuzzy = schemecanuserFuzzy;
	}

	public String getSchemecanuserFuzzy(){
		return this.schemecanuserFuzzy;
	}

	public void setSchemecontent(String schemecontent){
		this.schemecontent = schemecontent;
	}

	public String getSchemecontent(){
		return this.schemecontent;
	}

	public void setSchemecontentFuzzy(String schemecontentFuzzy){
		this.schemecontentFuzzy = schemecontentFuzzy;
	}

	public String getSchemecontentFuzzy(){
		return this.schemecontentFuzzy;
	}

	public void setFrmid(String frmid){
		this.frmid = frmid;
	}

	public String getFrmid(){
		return this.frmid;
	}

	public void setFrmidFuzzy(String frmidFuzzy){
		this.frmidFuzzy = frmidFuzzy;
	}

	public String getFrmidFuzzy(){
		return this.frmidFuzzy;
	}

	public void setFrmtype(Integer frmtype){
		this.frmtype = frmtype;
	}

	public Integer getFrmtype(){
		return this.frmtype;
	}

	public void setAuthorizetype(Integer authorizetype){
		this.authorizetype = authorizetype;
	}

	public Integer getAuthorizetype(){
		return this.authorizetype;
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
