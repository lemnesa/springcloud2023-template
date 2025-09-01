package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 工作流流程实例表参数
 */
public class FlowinstanceQuery extends BaseParam {


	/**
	 * 主键Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 流程实例模板Id
	 */
	private String instanceschemeid;

	private String instanceschemeidFuzzy;

	/**
	 * 实例编号
	 */
	private String code;

	private String codeFuzzy;

	/**
	 * 自定义名称
	 */
	private String customname;

	private String customnameFuzzy;

	/**
	 * 当前节点ID
	 */
	private String activityid;

	private String activityidFuzzy;

	/**
	 * 当前节点类型（0会签节点）
	 */
	private Integer activitytype;

	/**
	 * 当前节点名称
	 */
	private String activityname;

	private String activitynameFuzzy;

	/**
	 * 前一个ID
	 */
	private String previousid;

	private String previousidFuzzy;

	/**
	 * 流程模板内容
	 */
	private String schemecontent;

	private String schemecontentFuzzy;

	/**
	 * 流程模板ID
	 */
	private String schemeid;

	private String schemeidFuzzy;

	/**
	 * 数据库名称
	 */
	private String dbname;

	private String dbnameFuzzy;

	/**
	 * 表单数据
	 */
	private String frmdata;

	private String frmdataFuzzy;

	/**
	 * 表单类型
	 */
	private Integer frmtype;

	/**
	 * 表单中的控件属性描述
	 */
	private String frmcontentdata;

	private String frmcontentdataFuzzy;

	/**
	 * 表单控件位置模板
	 */
	private String frmcontentparse;

	private String frmcontentparseFuzzy;

	/**
	 * 表单ID
	 */
	private String frmid;

	private String frmidFuzzy;

	/**
	 * 流程类型
	 */
	private String schemetype;

	private String schemetypeFuzzy;

	/**
	 * 有效标志
	 */
	private Integer disabled;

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
	 * 等级
	 */
	private Integer flowlevel;

	/**
	 * 实例备注
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 是否完成
	 */
	private Integer isfinish;

	/**
	 * 执行人
	 */
	private String makerlist;

	private String makerlistFuzzy;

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

	public void setInstanceschemeid(String instanceschemeid){
		this.instanceschemeid = instanceschemeid;
	}

	public String getInstanceschemeid(){
		return this.instanceschemeid;
	}

	public void setInstanceschemeidFuzzy(String instanceschemeidFuzzy){
		this.instanceschemeidFuzzy = instanceschemeidFuzzy;
	}

	public String getInstanceschemeidFuzzy(){
		return this.instanceschemeidFuzzy;
	}

	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return this.code;
	}

	public void setCodeFuzzy(String codeFuzzy){
		this.codeFuzzy = codeFuzzy;
	}

	public String getCodeFuzzy(){
		return this.codeFuzzy;
	}

	public void setCustomname(String customname){
		this.customname = customname;
	}

	public String getCustomname(){
		return this.customname;
	}

	public void setCustomnameFuzzy(String customnameFuzzy){
		this.customnameFuzzy = customnameFuzzy;
	}

	public String getCustomnameFuzzy(){
		return this.customnameFuzzy;
	}

	public void setActivityid(String activityid){
		this.activityid = activityid;
	}

	public String getActivityid(){
		return this.activityid;
	}

	public void setActivityidFuzzy(String activityidFuzzy){
		this.activityidFuzzy = activityidFuzzy;
	}

	public String getActivityidFuzzy(){
		return this.activityidFuzzy;
	}

	public void setActivitytype(Integer activitytype){
		this.activitytype = activitytype;
	}

	public Integer getActivitytype(){
		return this.activitytype;
	}

	public void setActivityname(String activityname){
		this.activityname = activityname;
	}

	public String getActivityname(){
		return this.activityname;
	}

	public void setActivitynameFuzzy(String activitynameFuzzy){
		this.activitynameFuzzy = activitynameFuzzy;
	}

	public String getActivitynameFuzzy(){
		return this.activitynameFuzzy;
	}

	public void setPreviousid(String previousid){
		this.previousid = previousid;
	}

	public String getPreviousid(){
		return this.previousid;
	}

	public void setPreviousidFuzzy(String previousidFuzzy){
		this.previousidFuzzy = previousidFuzzy;
	}

	public String getPreviousidFuzzy(){
		return this.previousidFuzzy;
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

	public void setSchemeid(String schemeid){
		this.schemeid = schemeid;
	}

	public String getSchemeid(){
		return this.schemeid;
	}

	public void setSchemeidFuzzy(String schemeidFuzzy){
		this.schemeidFuzzy = schemeidFuzzy;
	}

	public String getSchemeidFuzzy(){
		return this.schemeidFuzzy;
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

	public void setFrmdata(String frmdata){
		this.frmdata = frmdata;
	}

	public String getFrmdata(){
		return this.frmdata;
	}

	public void setFrmdataFuzzy(String frmdataFuzzy){
		this.frmdataFuzzy = frmdataFuzzy;
	}

	public String getFrmdataFuzzy(){
		return this.frmdataFuzzy;
	}

	public void setFrmtype(Integer frmtype){
		this.frmtype = frmtype;
	}

	public Integer getFrmtype(){
		return this.frmtype;
	}

	public void setFrmcontentdata(String frmcontentdata){
		this.frmcontentdata = frmcontentdata;
	}

	public String getFrmcontentdata(){
		return this.frmcontentdata;
	}

	public void setFrmcontentdataFuzzy(String frmcontentdataFuzzy){
		this.frmcontentdataFuzzy = frmcontentdataFuzzy;
	}

	public String getFrmcontentdataFuzzy(){
		return this.frmcontentdataFuzzy;
	}

	public void setFrmcontentparse(String frmcontentparse){
		this.frmcontentparse = frmcontentparse;
	}

	public String getFrmcontentparse(){
		return this.frmcontentparse;
	}

	public void setFrmcontentparseFuzzy(String frmcontentparseFuzzy){
		this.frmcontentparseFuzzy = frmcontentparseFuzzy;
	}

	public String getFrmcontentparseFuzzy(){
		return this.frmcontentparseFuzzy;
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

	public void setDisabled(Integer disabled){
		this.disabled = disabled;
	}

	public Integer getDisabled(){
		return this.disabled;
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

	public void setFlowlevel(Integer flowlevel){
		this.flowlevel = flowlevel;
	}

	public Integer getFlowlevel(){
		return this.flowlevel;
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

	public void setIsfinish(Integer isfinish){
		this.isfinish = isfinish;
	}

	public Integer getIsfinish(){
		return this.isfinish;
	}

	public void setMakerlist(String makerlist){
		this.makerlist = makerlist;
	}

	public String getMakerlist(){
		return this.makerlist;
	}

	public void setMakerlistFuzzy(String makerlistFuzzy){
		this.makerlistFuzzy = makerlistFuzzy;
	}

	public String getMakerlistFuzzy(){
		return this.makerlistFuzzy;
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
