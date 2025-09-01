package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 系统消息表参数
 */
public class SysmessageQuery extends BaseParam {


	/**
	 * 
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 
	 */
	private String typename;

	private String typenameFuzzy;

	/**
	 * 
	 */
	private String typeid;

	private String typeidFuzzy;

	/**
	 * 
	 */
	private String fromid;

	private String fromidFuzzy;

	/**
	 * 
	 */
	private String toid;

	private String toidFuzzy;

	/**
	 * 
	 */
	private String fromname;

	private String fromnameFuzzy;

	/**
	 * 
	 */
	private String toname;

	private String tonameFuzzy;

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

	private String hrefFuzzy;

	/**
	 * 
	 */
	private String title;

	private String titleFuzzy;

	/**
	 * 
	 */
	private String content;

	private String contentFuzzy;

	/**
	 * 
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

	/**
	 * 
	 */
	private String createid;

	private String createidFuzzy;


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

	public void setFromid(String fromid){
		this.fromid = fromid;
	}

	public String getFromid(){
		return this.fromid;
	}

	public void setFromidFuzzy(String fromidFuzzy){
		this.fromidFuzzy = fromidFuzzy;
	}

	public String getFromidFuzzy(){
		return this.fromidFuzzy;
	}

	public void setToid(String toid){
		this.toid = toid;
	}

	public String getToid(){
		return this.toid;
	}

	public void setToidFuzzy(String toidFuzzy){
		this.toidFuzzy = toidFuzzy;
	}

	public String getToidFuzzy(){
		return this.toidFuzzy;
	}

	public void setFromname(String fromname){
		this.fromname = fromname;
	}

	public String getFromname(){
		return this.fromname;
	}

	public void setFromnameFuzzy(String fromnameFuzzy){
		this.fromnameFuzzy = fromnameFuzzy;
	}

	public String getFromnameFuzzy(){
		return this.fromnameFuzzy;
	}

	public void setToname(String toname){
		this.toname = toname;
	}

	public String getToname(){
		return this.toname;
	}

	public void setTonameFuzzy(String tonameFuzzy){
		this.tonameFuzzy = tonameFuzzy;
	}

	public String getTonameFuzzy(){
		return this.tonameFuzzy;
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

	public void setHrefFuzzy(String hrefFuzzy){
		this.hrefFuzzy = hrefFuzzy;
	}

	public String getHrefFuzzy(){
		return this.hrefFuzzy;
	}

	public void setTitle(String title){
		this.title = title;
	}

	public String getTitle(){
		return this.title;
	}

	public void setTitleFuzzy(String titleFuzzy){
		this.titleFuzzy = titleFuzzy;
	}

	public String getTitleFuzzy(){
		return this.titleFuzzy;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return this.content;
	}

	public void setContentFuzzy(String contentFuzzy){
		this.contentFuzzy = contentFuzzy;
	}

	public String getContentFuzzy(){
		return this.contentFuzzy;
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

	public void setCreateid(String createid){
		this.createid = createid;
	}

	public String getCreateid(){
		return this.createid;
	}

	public void setCreateidFuzzy(String createidFuzzy){
		this.createidFuzzy = createidFuzzy;
	}

	public String getCreateidFuzzy(){
		return this.createidFuzzy;
	}

}
