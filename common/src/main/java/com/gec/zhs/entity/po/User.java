package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 用户基本信息表
 */
public class User implements Serializable {


	/**
	 * 流水号
	 */
	private String id;

	/**
	 * 用户登录帐号
	 */
	private String account;

	/**
	 * 密码
	 */
	private String password;

	/**
	 * 用户姓名
	 */
	private String name;

	/**
	 * 性别
	 */
	private Integer sex;

	/**
	 * 用户状态
	 */
	private Integer status;

	/**
	 * 业务对照码
	 */
	private String bizcode;

	/**
	 * 经办时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 创建人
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

	public void setAccount(String account){
		this.account = account;
	}

	public String getAccount(){
		return this.account;
	}

	public void setPassword(String password){
		this.password = password;
	}

	public String getPassword(){
		return this.password;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setSex(Integer sex){
		this.sex = sex;
	}

	public Integer getSex(){
		return this.sex;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setBizcode(String bizcode){
		this.bizcode = bizcode;
	}

	public String getBizcode(){
		return this.bizcode;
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
		return "流水号:"+(id == null ? "空" : id)+"，用户登录帐号:"+(account == null ? "空" : account)+"，密码:"+(password == null ? "空" : password)+"，用户姓名:"+(name == null ? "空" : name)+"，性别:"+(sex == null ? "空" : sex)+"，用户状态:"+(status == null ? "空" : status)+"，业务对照码:"+(bizcode == null ? "空" : bizcode)+"，经办时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人:"+(createid == null ? "空" : createid)+"，分类名称:"+(typename == null ? "空" : typename)+"，分类ID:"+(typeid == null ? "空" : typeid);
	}
}
