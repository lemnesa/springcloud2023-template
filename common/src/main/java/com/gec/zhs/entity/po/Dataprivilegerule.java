package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 系统授权规制表
 */
public class Dataprivilegerule implements Serializable {


	/**
	 * 数据ID
	 */
	private String id;

	/**
	 * 资源标识（模块编号）
	 */
	private String sourcecode;

	/**
	 * 二级资源标识
	 */
	private String subsourcecode;

	/**
	 * 权限描述
	 */
	private String description;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 权限规则
	 */
	private String privilegerules;

	/**
	 * 是否可用
	 */
	private Integer enable;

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

	public void setSourcecode(String sourcecode){
		this.sourcecode = sourcecode;
	}

	public String getSourcecode(){
		return this.sourcecode;
	}

	public void setSubsourcecode(String subsourcecode){
		this.subsourcecode = subsourcecode;
	}

	public String getSubsourcecode(){
		return this.subsourcecode;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return this.description;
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

	public void setEnable(Integer enable){
		this.enable = enable;
	}

	public Integer getEnable(){
		return this.enable;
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
		return "数据ID:"+(id == null ? "空" : id)+"，资源标识（模块编号）:"+(sourcecode == null ? "空" : sourcecode)+"，二级资源标识:"+(subsourcecode == null ? "空" : subsourcecode)+"，权限描述:"+(description == null ? "空" : description)+"，排序号:"+(sortno == null ? "空" : sortno)+"，权限规则:"+(privilegerules == null ? "空" : privilegerules)+"，是否可用:"+(enable == null ? "空" : enable)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，创建人:"+(createusername == null ? "空" : createusername)+"，最后更新时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新人ID:"+(updateuserid == null ? "空" : updateuserid)+"，最后更新人:"+(updateusername == null ? "空" : updateusername);
	}
}
