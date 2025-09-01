package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 系统授权规制表参数
 */
public class DataprivilegeruleQuery extends BaseParam {


	/**
	 * 数据ID
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 资源标识（模块编号）
	 */
	private String sourcecode;

	private String sourcecodeFuzzy;

	/**
	 * 二级资源标识
	 */
	private String subsourcecode;

	private String subsourcecodeFuzzy;

	/**
	 * 权限描述
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 权限规则
	 */
	private String privilegerules;

	private String privilegerulesFuzzy;

	/**
	 * 是否可用
	 */
	private Integer enable;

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

	public void setSourcecode(String sourcecode){
		this.sourcecode = sourcecode;
	}

	public String getSourcecode(){
		return this.sourcecode;
	}

	public void setSourcecodeFuzzy(String sourcecodeFuzzy){
		this.sourcecodeFuzzy = sourcecodeFuzzy;
	}

	public String getSourcecodeFuzzy(){
		return this.sourcecodeFuzzy;
	}

	public void setSubsourcecode(String subsourcecode){
		this.subsourcecode = subsourcecode;
	}

	public String getSubsourcecode(){
		return this.subsourcecode;
	}

	public void setSubsourcecodeFuzzy(String subsourcecodeFuzzy){
		this.subsourcecodeFuzzy = subsourcecodeFuzzy;
	}

	public String getSubsourcecodeFuzzy(){
		return this.subsourcecodeFuzzy;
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

	public void setSortno(Integer sortno){
		this.sortno = sortno;
	}

	public Integer getSortno(){
		return this.sortno;
	}

	public void setPrivilegerules(String privilegerules){
		this.privilegerules = privilegerules;
	}

	public String getPrivilegerules(){
		return this.privilegerules;
	}

	public void setPrivilegerulesFuzzy(String privilegerulesFuzzy){
		this.privilegerulesFuzzy = privilegerulesFuzzy;
	}

	public String getPrivilegerulesFuzzy(){
		return this.privilegerulesFuzzy;
	}

	public void setEnable(Integer enable){
		this.enable = enable;
	}

	public Integer getEnable(){
		return this.enable;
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
