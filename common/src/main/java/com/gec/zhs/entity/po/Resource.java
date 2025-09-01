package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 资源表
 */
public class Resource implements Serializable {


	/**
	 * 资源标识
	 */
	private String id;

	/**
	 * 节点语义ID
	 */
	private String cascadeid;

	/**
	 * 名称
	 */
	private String name;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 描述
	 */
	private String description;

	/**
	 * 父节点名称
	 */
	private String parentname;

	/**
	 * 父节点流ID
	 */
	private String parentid;

	/**
	 * 资源所属应用ID
	 */
	private String appid;

	/**
	 * 所属应用名称
	 */
	private String appname;

	/**
	 * 分类名称
	 */
	private String typename;

	/**
	 * 分类ID
	 */
	private String typeid;

	/**
	 * 是否可用
	 */
	private Integer disable;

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
	 * 创建人
	 */
	private String createusername;

	/**
	 * 最后更新时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updatetime;

	/**
	 * 最后更新人ID
	 */
	private String updateuserid;

	/**
	 * 最后更新人
	 */
	private String updateusername;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setCascadeid(String cascadeid){
		this.cascadeid = cascadeid;
	}

	public String getCascadeid(){
		return this.cascadeid;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setSortno(Integer sortno){
		this.sortno = sortno;
	}

	public Integer getSortno(){
		return this.sortno;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return this.description;
	}

	public void setParentname(String parentname){
		this.parentname = parentname;
	}

	public String getParentname(){
		return this.parentname;
	}

	public void setParentid(String parentid){
		this.parentid = parentid;
	}

	public String getParentid(){
		return this.parentid;
	}

	public void setAppid(String appid){
		this.appid = appid;
	}

	public String getAppid(){
		return this.appid;
	}

	public void setAppname(String appname){
		this.appname = appname;
	}

	public String getAppname(){
		return this.appname;
	}

	public void setTypename(String typename){
		this.typename = typename;
	}

	public String getTypename(){
		return this.typename;
	}

	public void setTypeid(String typeid){
		this.typeid = typeid;
	}

	public String getTypeid(){
		return this.typeid;
	}

	public void setDisable(Integer disable){
		this.disable = disable;
	}

	public Integer getDisable(){
		return this.disable;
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

	public void setCreateusername(String createusername){
		this.createusername = createusername;
	}

	public String getCreateusername(){
		return this.createusername;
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

	public void setUpdateusername(String updateusername){
		this.updateusername = updateusername;
	}

	public String getUpdateusername(){
		return this.updateusername;
	}

	@Override
	public String toString (){
		return "资源标识:"+(id == null ? "空" : id)+"，节点语义ID:"+(cascadeid == null ? "空" : cascadeid)+"，名称:"+(name == null ? "空" : name)+"，排序号:"+(sortno == null ? "空" : sortno)+"，描述:"+(description == null ? "空" : description)+"，父节点名称:"+(parentname == null ? "空" : parentname)+"，父节点流ID:"+(parentid == null ? "空" : parentid)+"，资源所属应用ID:"+(appid == null ? "空" : appid)+"，所属应用名称:"+(appname == null ? "空" : appname)+"，分类名称:"+(typename == null ? "空" : typename)+"，分类ID:"+(typeid == null ? "空" : typeid)+"，是否可用:"+(disable == null ? "空" : disable)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，创建人:"+(createusername == null ? "空" : createusername)+"，最后更新时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新人ID:"+(updateuserid == null ? "空" : updateuserid)+"，最后更新人:"+(updateusername == null ? "空" : updateusername);
	}
}
