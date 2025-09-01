package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 工作流实例操作记录参数
 */
public class FlowinstanceoperationhistoryQuery extends BaseParam {


	/**
	 * 主键Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 实例进程Id
	 */
	private String instanceid;

	private String instanceidFuzzy;

	/**
	 * 操作内容
	 */
	private String content;

	private String contentFuzzy;

	/**
	 * 创建时间
	 */
	private String createdate;

	private String createdateStart;

	private String createdateEnd;

	/**
	 * 创建用户主键
	 */
	private String createuserid;

	private String createuseridFuzzy;

	/**
	 * 创建用户
	 */
	private String createusername;

	private String createusernameFuzzy;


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

	public void setInstanceid(String instanceid){
		this.instanceid = instanceid;
	}

	public String getInstanceid(){
		return this.instanceid;
	}

	public void setInstanceidFuzzy(String instanceidFuzzy){
		this.instanceidFuzzy = instanceidFuzzy;
	}

	public String getInstanceidFuzzy(){
		return this.instanceidFuzzy;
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

	public void setCreatedate(String createdate){
		this.createdate = createdate;
	}

	public String getCreatedate(){
		return this.createdate;
	}

	public void setCreatedateStart(String createdateStart){
		this.createdateStart = createdateStart;
	}

	public String getCreatedateStart(){
		return this.createdateStart;
	}
	public void setCreatedateEnd(String createdateEnd){
		this.createdateEnd = createdateEnd;
	}

	public String getCreatedateEnd(){
		return this.createdateEnd;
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

}
