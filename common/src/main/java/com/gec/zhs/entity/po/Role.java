package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 角色表
 */
public class Role implements Serializable {


	/**
	 * Id
	 */
	private String id;

	/**
	 * 角色名称
	 */
	private String name;

	/**
	 * 当前状态
	 */
	private Integer status;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 创建人ID
	 */
	private String createid;

	/**
	 * 分类名称
	 */
	private String typename;

	/**
	 * 分类ID
	 */
	private String typeid;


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

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setCreatetime(Date createtime){
		this.createtime = createtime;
	}

	public Date getCreatetime(){
		return this.createtime;
	}

	public void setCreateid(String createid){
		this.createid = createid;
	}

	public String getCreateid(){
		return this.createid;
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

	@Override
	public String toString (){
		return "Id:"+(id == null ? "空" : id)+"，角色名称:"+(name == null ? "空" : name)+"，当前状态:"+(status == null ? "空" : status)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createid == null ? "空" : createid)+"，分类名称:"+(typename == null ? "空" : typename)+"，分类ID:"+(typeid == null ? "空" : typeid);
	}
}
