package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 系统消息表
 */
public class Sysmessage implements Serializable {


	/**
	 * 
	 */
	private String id;

	/**
	 * 
	 */
	private String typename;

	/**
	 * 
	 */
	private String typeid;

	/**
	 * 
	 */
	private String fromid;

	/**
	 * 
	 */
	private String toid;

	/**
	 * 
	 */
	private String fromname;

	/**
	 * 
	 */
	private String toname;

	/**
	 * -1:已删除；0:默认
	 */
	private Integer fromstatus;

	/**
	 * -1:已删除；0:默认未读；1：已读
	 */
	private Integer tostatus;

	/**
	 * 点击消息跳转的页面等
	 */
	private String href;

	/**
	 * 
	 */
	private String title;

	/**
	 * 
	 */
	private String content;

	/**
	 * 
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 
	 */
	private String createid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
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

	public void setFromid(String fromid){
		this.fromid = fromid;
	}

	public String getFromid(){
		return this.fromid;
	}

	public void setToid(String toid){
		this.toid = toid;
	}

	public String getToid(){
		return this.toid;
	}

	public void setFromname(String fromname){
		this.fromname = fromname;
	}

	public String getFromname(){
		return this.fromname;
	}

	public void setToname(String toname){
		this.toname = toname;
	}

	public String getToname(){
		return this.toname;
	}

	public void setFromstatus(Integer fromstatus){
		this.fromstatus = fromstatus;
	}

	public Integer getFromstatus(){
		return this.fromstatus;
	}

	public void setTostatus(Integer tostatus){
		this.tostatus = tostatus;
	}

	public Integer getTostatus(){
		return this.tostatus;
	}

	public void setHref(String href){
		this.href = href;
	}

	public String getHref(){
		return this.href;
	}

	public void setTitle(String title){
		this.title = title;
	}

	public String getTitle(){
		return this.title;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return this.content;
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

	@Override
	public String toString (){
		return "id:"+(id == null ? "空" : id)+"，typename:"+(typename == null ? "空" : typename)+"，typeid:"+(typeid == null ? "空" : typeid)+"，fromid:"+(fromid == null ? "空" : fromid)+"，toid:"+(toid == null ? "空" : toid)+"，fromname:"+(fromname == null ? "空" : fromname)+"，toname:"+(toname == null ? "空" : toname)+"，-1:已删除；0:默认:"+(fromstatus == null ? "空" : fromstatus)+"，-1:已删除；0:默认未读；1：已读:"+(tostatus == null ? "空" : tostatus)+"，点击消息跳转的页面等:"+(href == null ? "空" : href)+"，title:"+(title == null ? "空" : title)+"，content:"+(content == null ? "空" : content)+"，createtime:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，createid:"+(createid == null ? "空" : createid);
	}
}
