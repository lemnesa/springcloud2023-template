package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 资源表参数
 */
public class ResourceQuery extends BaseParam {


	/**
	 * 资源标识
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 节点语义ID
	 */
	private String cascadeid;

	private String cascadeidFuzzy;

	/**
	 * 名称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 描述
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 父节点名称
	 */
	private String parentname;

	private String parentnameFuzzy;

	/**
	 * 父节点流ID
	 */
	private String parentid;

	private String parentidFuzzy;

	/**
	 * 资源所属应用ID
	 */
	private String appid;

	private String appidFuzzy;

	/**
	 * 所属应用名称
	 */
	private String appname;

	private String appnameFuzzy;

	/**
	 * 分类名称
	 */
	private String typename;

	private String typenameFuzzy;

	/**
	 * 分类ID
	 */
	private String typeid;

	private String typeidFuzzy;

	/**
	 * 是否可用
	 */
	private Integer disable;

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
	 * 创建人
	 */
	private String createusername;

	private String createusernameFuzzy;

	/**
	 * 最后更新时间
	 */
	private String updatetime;

	private String updatetimeStart;

	private String updatetimeEnd;

	/**
	 * 最后更新人ID
	 */
	private String updateuserid;

	private String updateuseridFuzzy;

	/**
	 * 最后更新人
	 */
	private String updateusername;

	private String updateusernameFuzzy;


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

	public void setCascadeid(String cascadeid){
		this.cascadeid = cascadeid;
	}

	public String getCascadeid(){
		return this.cascadeid;
	}

	public void setCascadeidFuzzy(String cascadeidFuzzy){
		this.cascadeidFuzzy = cascadeidFuzzy;
	}

	public String getCascadeidFuzzy(){
		return this.cascadeidFuzzy;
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

	public void setDescriptionFuzzy(String descriptionFuzzy){
		this.descriptionFuzzy = descriptionFuzzy;
	}

	public String getDescriptionFuzzy(){
		return this.descriptionFuzzy;
	}

	public void setParentname(String parentname){
		this.parentname = parentname;
	}

	public String getParentname(){
		return this.parentname;
	}

	public void setParentnameFuzzy(String parentnameFuzzy){
		this.parentnameFuzzy = parentnameFuzzy;
	}

	public String getParentnameFuzzy(){
		return this.parentnameFuzzy;
	}

	public void setParentid(String parentid){
		this.parentid = parentid;
	}

	public String getParentid(){
		return this.parentid;
	}

	public void setParentidFuzzy(String parentidFuzzy){
		this.parentidFuzzy = parentidFuzzy;
	}

	public String getParentidFuzzy(){
		return this.parentidFuzzy;
	}

	public void setAppid(String appid){
		this.appid = appid;
	}

	public String getAppid(){
		return this.appid;
	}

	public void setAppidFuzzy(String appidFuzzy){
		this.appidFuzzy = appidFuzzy;
	}

	public String getAppidFuzzy(){
		return this.appidFuzzy;
	}

	public void setAppname(String appname){
		this.appname = appname;
	}

	public String getAppname(){
		return this.appname;
	}

	public void setAppnameFuzzy(String appnameFuzzy){
		this.appnameFuzzy = appnameFuzzy;
	}

	public String getAppnameFuzzy(){
		return this.appnameFuzzy;
	}

	public void setTypename(String typename){
		this.typename = typename;
	}

	public String getTypename(){
		return this.typename;
	}

	public void setTypenameFuzzy(String typenameFuzzy){
		this.typenameFuzzy = typenameFuzzy;
	}

	public String getTypenameFuzzy(){
		return this.typenameFuzzy;
	}

	public void setTypeid(String typeid){
		this.typeid = typeid;
	}

	public String getTypeid(){
		return this.typeid;
	}

	public void setTypeidFuzzy(String typeidFuzzy){
		this.typeidFuzzy = typeidFuzzy;
	}

	public String getTypeidFuzzy(){
		return this.typeidFuzzy;
	}

	public void setDisable(Integer disable){
		this.disable = disable;
	}

	public Integer getDisable(){
		return this.disable;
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

}
