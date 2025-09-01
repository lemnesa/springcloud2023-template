package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 表单模板表
 */
public class Form implements Serializable {


	/**
	 * 表单模板Id
	 */
	private String id;

	/**
	 * 表单名称
	 */
	private String name;

	/**
	 * 表单类型，0：默认动态表单；1：Web自定义表单
	 */
	private Integer frmtype;

	/**
	 * 系统页面标识，当表单类型为用Web自定义的表单时，需要标识加载哪个页面
	 */
	private String webid;

	/**
	 * 字段个数
	 */
	private Integer fields;

	/**
	 * 表单中的控件属性描述
	 */
	private String contentdata;

	/**
	 * 表单控件位置模板
	 */
	private String contentparse;

	/**
	 * 表单原html模板未经处理的
	 */
	private String content;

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

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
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

	public void setContentparse(String contentparse){
		this.contentparse = contentparse;
	}

	public String getContentparse(){
		return this.contentparse;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return this.content;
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
		return "表单模板Id:"+(id == null ? "空" : id)+"，表单名称:"+(name == null ? "空" : name)+"，表单类型，0：默认动态表单；1：Web自定义表单:"+(frmtype == null ? "空" : frmtype)+"，系统页面标识，当表单类型为用Web自定义的表单时，需要标识加载哪个页面:"+(webid == null ? "空" : webid)+"，字段个数:"+(fields == null ? "空" : fields)+"，表单中的控件属性描述:"+(contentdata == null ? "空" : contentdata)+"，表单控件位置模板:"+(contentparse == null ? "空" : contentparse)+"，表单原html模板未经处理的:"+(content == null ? "空" : content)+"，排序码:"+(sortcode == null ? "空" : sortcode)+"，删除标记:"+(deletemark == null ? "空" : deletemark)+"，数据库名称:"+(dbname == null ? "空" : dbname)+"，有效:"+(disabled == null ? "空" : disabled)+"，备注:"+(description == null ? "空" : description)+"，创建时间:"+(createdate == null ? "空" : DateUtil.format(createdate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建用户主键:"+(createuserid == null ? "空" : createuserid)+"，创建用户:"+(createusername == null ? "空" : createusername)+"，修改时间:"+(modifydate == null ? "空" : DateUtil.format(modifydate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，修改用户主键:"+(modifyuserid == null ? "空" : modifyuserid)+"，修改用户:"+(modifyusername == null ? "空" : modifyusername)+"，所属部门:"+(orgid == null ? "空" : orgid);
	}
}
