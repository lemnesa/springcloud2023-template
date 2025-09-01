package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 系统日志
 */
public class Syslog implements Serializable {


	/**
	 * 
	 */
	private String id;

	/**
	 * 日志内容
	 */
	private String content;

	/**
	 * 分类名称
	 */
	private String typename;

	/**
	 * 分类ID
	 */
	private String typeid;

	/**
	 * 操作所属模块地址
	 */
	private String href;

	/**
	 * 记录时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 操作人ID
	 */
	private String createid;

	/**
	 * 操作人
	 */
	private String createname;

	/**
	 * 操作机器的IP地址
	 */
	private String ip;

	/**
	 * 操作的结果：0：成功；1：失败；
	 */
	private Integer result;

	/**
	 * 所属应用
	 */
	private String application;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return this.content;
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

	public void setHref(String href){
		this.href = href;
	}

	public String getHref(){
		return this.href;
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

	public void setCreatename(String createname){
		this.createname = createname;
	}

	public String getCreatename(){
		return this.createname;
	}

	public void setIp(String ip){
		this.ip = ip;
	}

	public String getIp(){
		return this.ip;
	}

	public void setResult(Integer result){
		this.result = result;
	}

	public Integer getResult(){
		return this.result;
	}

	public void setApplication(String application){
		this.application = application;
	}

	public String getApplication(){
		return this.application;
	}

	@Override
	public String toString (){
		return "id:"+(id == null ? "空" : id)+"，日志内容:"+(content == null ? "空" : content)+"，分类名称:"+(typename == null ? "空" : typename)+"，分类ID:"+(typeid == null ? "空" : typeid)+"，操作所属模块地址:"+(href == null ? "空" : href)+"，记录时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，操作人ID:"+(createid == null ? "空" : createid)+"，操作人:"+(createname == null ? "空" : createname)+"，操作机器的IP地址:"+(ip == null ? "空" : ip)+"，操作的结果：0：成功；1：失败；:"+(result == null ? "空" : result)+"，所属应用:"+(application == null ? "空" : application);
	}
}
