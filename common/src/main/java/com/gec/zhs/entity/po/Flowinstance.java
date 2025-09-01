package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 工作流流程实例表
 */
public class Flowinstance implements Serializable {


	/**
	 * 主键Id
	 */
	private String id;

	/**
	 * 流程实例模板Id
	 */
	private String instanceschemeid;

	/**
	 * 实例编号
	 */
	private String code;

	/**
	 * 自定义名称
	 */
	private String customname;

	/**
	 * 当前节点ID
	 */
	private String activityid;

	/**
	 * 当前节点类型（0会签节点）
	 */
	private Integer activitytype;

	/**
	 * 当前节点名称
	 */
	private String activityname;

	/**
	 * 前一个ID
	 */
	private String previousid;

	/**
	 * 流程模板内容
	 */
	private String schemecontent;

	/**
	 * 流程模板ID
	 */
	private String schemeid;

	/**
	 * 数据库名称
	 */
	private String dbname;

	/**
	 * 表单数据
	 */
	private String frmdata;

	/**
	 * 表单类型
	 */
	private Integer frmtype;

	/**
	 * 表单中的控件属性描述
	 */
	private String frmcontentdata;

	/**
	 * 表单控件位置模板
	 */
	private String frmcontentparse;

	/**
	 * 表单ID
	 */
	private String frmid;

	/**
	 * 流程类型
	 */
	private String schemetype;

	/**
	 * 有效标志
	 */
	private Integer disabled;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createdate;

	/**
	 * 创建用户主键
	 */
	private String createuserid;

	/**
	 * 创建用户
	 */
	private String createusername;

	/**
	 * 等级
	 */
	private Integer flowlevel;

	/**
	 * 实例备注
	 */
	private String description;

	/**
	 * 是否完成
	 */
	private Integer isfinish;

	/**
	 * 执行人
	 */
	private String makerlist;

	/**
	 * 所属部门
	 */
	private String orgid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setInstanceschemeid(String instanceschemeid){
		this.instanceschemeid = instanceschemeid;
	}

	public String getInstanceschemeid(){
		return this.instanceschemeid;
	}

	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return this.code;
	}

	public void setCustomname(String customname){
		this.customname = customname;
	}

	public String getCustomname(){
		return this.customname;
	}

	public void setActivityid(String activityid){
		this.activityid = activityid;
	}

	public String getActivityid(){
		return this.activityid;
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

	public void setPreviousid(String previousid){
		this.previousid = previousid;
	}

	public String getPreviousid(){
		return this.previousid;
	}

	public void setSchemecontent(String schemecontent){
		this.schemecontent = schemecontent;
	}

	public String getSchemecontent(){
		return this.schemecontent;
	}

	public void setSchemeid(String schemeid){
		this.schemeid = schemeid;
	}

	public String getSchemeid(){
		return this.schemeid;
	}

	public void setDbname(String dbname){
		this.dbname = dbname;
	}

	public String getDbname(){
		return this.dbname;
	}

	public void setFrmdata(String frmdata){
		this.frmdata = frmdata;
	}

	public String getFrmdata(){
		return this.frmdata;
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

	public void setFrmcontentparse(String frmcontentparse){
		this.frmcontentparse = frmcontentparse;
	}

	public String getFrmcontentparse(){
		return this.frmcontentparse;
	}

	public void setFrmid(String frmid){
		this.frmid = frmid;
	}

	public String getFrmid(){
		return this.frmid;
	}

	public void setSchemetype(String schemetype){
		this.schemetype = schemetype;
	}

	public String getSchemetype(){
		return this.schemetype;
	}

	public void setDisabled(Integer disabled){
		this.disabled = disabled;
	}

	public Integer getDisabled(){
		return this.disabled;
	}

	public void setCreatedate(Date createdate){
		this.createdate = createdate;
	}

	public Date getCreatedate(){
		return this.createdate;
	}

	public void setCreateuserid(String createuserid){
		this.createuserid = createuserid;
	}

	public String getCreateuserid(){
		return this.createuserid;
	}

	public void setCreateusername(String createusername){
		this.createusername = createusername;
	}

	public String getCreateusername(){
		return this.createusername;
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

	public void setOrgid(String orgid){
		this.orgid = orgid;
	}

	public String getOrgid(){
		return this.orgid;
	}

	@Override
	public String toString (){
		return "主键Id:"+(id == null ? "空" : id)+"，流程实例模板Id:"+(instanceschemeid == null ? "空" : instanceschemeid)+"，实例编号:"+(code == null ? "空" : code)+"，自定义名称:"+(customname == null ? "空" : customname)+"，当前节点ID:"+(activityid == null ? "空" : activityid)+"，当前节点类型（0会签节点）:"+(activitytype == null ? "空" : activitytype)+"，当前节点名称:"+(activityname == null ? "空" : activityname)+"，前一个ID:"+(previousid == null ? "空" : previousid)+"，流程模板内容:"+(schemecontent == null ? "空" : schemecontent)+"，流程模板ID:"+(schemeid == null ? "空" : schemeid)+"，数据库名称:"+(dbname == null ? "空" : dbname)+"，表单数据:"+(frmdata == null ? "空" : frmdata)+"，表单类型:"+(frmtype == null ? "空" : frmtype)+"，表单中的控件属性描述:"+(frmcontentdata == null ? "空" : frmcontentdata)+"，表单控件位置模板:"+(frmcontentparse == null ? "空" : frmcontentparse)+"，表单ID:"+(frmid == null ? "空" : frmid)+"，流程类型:"+(schemetype == null ? "空" : schemetype)+"，有效标志:"+(disabled == null ? "空" : disabled)+"，创建时间:"+(createdate == null ? "空" : DateUtil.format(createdate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建用户主键:"+(createuserid == null ? "空" : createuserid)+"，创建用户:"+(createusername == null ? "空" : createusername)+"，等级:"+(flowlevel == null ? "空" : flowlevel)+"，实例备注:"+(description == null ? "空" : description)+"，是否完成:"+(isfinish == null ? "空" : isfinish)+"，执行人:"+(makerlist == null ? "空" : makerlist)+"，所属部门:"+(orgid == null ? "空" : orgid);
	}
}
