package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 系统日志参数
 */
public class SyslogQuery extends BaseParam {


	/**
	 * 
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 日志内容
	 */
	private String content;

	private String contentFuzzy;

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
	 * 操作所属模块地址
	 */
	private String href;

	private String hrefFuzzy;

	/**
	 * 记录时间
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

	/**
	 * 操作人ID
	 */
	private String createid;

	private String createidFuzzy;

	/**
	 * 操作人
	 */
	private String createname;

	private String createnameFuzzy;

	/**
	 * 操作机器的IP地址
	 */
	private String ip;

	private String ipFuzzy;

	/**
	 * 操作的结果：0：成功；1：失败；
	 */
	private Integer result;

	/**
	 * 所属应用
	 */
	private String application;

	private String applicationFuzzy;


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

	public void setCreatename(String createname){
		this.createname = createname;
	}

	public String getCreatename(){
		return this.createname;
	}

	public void setCreatenameFuzzy(String createnameFuzzy){
		this.createnameFuzzy = createnameFuzzy;
	}

	public String getCreatenameFuzzy(){
		return this.createnameFuzzy;
	}

	public void setIp(String ip){
		this.ip = ip;
	}

	public String getIp(){
		return this.ip;
	}

	public void setIpFuzzy(String ipFuzzy){
		this.ipFuzzy = ipFuzzy;
	}

	public String getIpFuzzy(){
		return this.ipFuzzy;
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

	public void setApplicationFuzzy(String applicationFuzzy){
		this.applicationFuzzy = applicationFuzzy;
	}

	public String getApplicationFuzzy(){
		return this.applicationFuzzy;
	}

}
