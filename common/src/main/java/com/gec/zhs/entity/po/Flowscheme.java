package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 工作流模板信息表
 */
public class Flowscheme implements Serializable {


	/**
	 * 主键Id
	 */
	private String id;

	/**
	 * 流程编号
	 */
	private String schemecode;

	/**
	 * 流程名称
	 */
	private String schemename;

	/**
	 * 流程分类
	 */
	private String schemetype;

	/**
	 * 流程内容版本
	 */
	private String schemeversion;

	/**
	 * 流程模板使用者
	 */
	private String schemecanuser;

	/**
	 * 流程内容
	 */
	private String schemecontent;

	/**
	 * 表单ID
	 */
	private String frmid;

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
	 * 修改时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date modifydate;

	/**
	 * 修改用户主键
	 */
	private String modifyuserid;

	/**
	 * 修改用户
	 */
	private String modifyusername;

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

	public void setSchemecode(String schemecode){
		this.schemecode = schemecode;
	}

	public String getSchemecode(){
		return this.schemecode;
	}

	public void setSchemename(String schemename){
		this.schemename = schemename;
	}

	public String getSchemename(){
		return this.schemename;
	}

	public void setSchemetype(String schemetype){
		this.schemetype = schemetype;
	}

	public String getSchemetype(){
		return this.schemetype;
	}

	public void setSchemeversion(String schemeversion){
		this.schemeversion = schemeversion;
	}

	public String getSchemeversion(){
		return this.schemeversion;
	}

	public void setSchemecanuser(String schemecanuser){
		this.schemecanuser = schemecanuser;
	}

	public String getSchemecanuser(){
		return this.schemecanuser;
	}

	public void setSchemecontent(String schemecontent){
		this.schemecontent = schemecontent;
	}

	public String getSchemecontent(){
		return this.schemecontent;
	}

	public void setFrmid(String frmid){
		this.frmid = frmid;
	}

	public String getFrmid(){
		return this.frmid;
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

	public void setModifydate(Date modifydate){
		this.modifydate = modifydate;
	}

	public Date getModifydate(){
		return this.modifydate;
	}

	public void setModifyuserid(String modifyuserid){
		this.modifyuserid = modifyuserid;
	}

	public String getModifyuserid(){
		return this.modifyuserid;
	}

	public void setModifyusername(String modifyusername){
		this.modifyusername = modifyusername;
	}

	public String getModifyusername(){
		return this.modifyusername;
	}

	public void setOrgid(String orgid){
		this.orgid = orgid;
	}

	public String getOrgid(){
		return this.orgid;
	}

	@Override
	public String toString (){
		return "主键Id:"+(id == null ? "空" : id)+"，流程编号:"+(schemecode == null ? "空" : schemecode)+"，流程名称:"+(schemename == null ? "空" : schemename)+"，流程分类:"+(schemetype == null ? "空" : schemetype)+"，流程内容版本:"+(schemeversion == null ? "空" : schemeversion)+"，流程模板使用者:"+(schemecanuser == null ? "空" : schemecanuser)+"，流程内容:"+(schemecontent == null ? "空" : schemecontent)+"，表单ID:"+(frmid == null ? "空" : frmid)+"，表单类型:"+(frmtype == null ? "空" : frmtype)+"，模板权限类型：0完全公开,1指定部门/人员:"+(authorizetype == null ? "空" : authorizetype)+"，排序码:"+(sortcode == null ? "空" : sortcode)+"，删除标记:"+(deletemark == null ? "空" : deletemark)+"，有效:"+(disabled == null ? "空" : disabled)+"，备注:"+(description == null ? "空" : description)+"，创建时间:"+(createdate == null ? "空" : DateUtil.format(createdate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建用户主键:"+(createuserid == null ? "空" : createuserid)+"，创建用户:"+(createusername == null ? "空" : createusername)+"，修改时间:"+(modifydate == null ? "空" : DateUtil.format(modifydate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，修改用户主键:"+(modifyuserid == null ? "空" : modifyuserid)+"，修改用户:"+(modifyusername == null ? "空" : modifyusername)+"，所属部门:"+(orgid == null ? "空" : orgid);
	}
}
