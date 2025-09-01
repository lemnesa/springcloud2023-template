package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 工作流实例流转历史记录参数
 */
public class FlowinstancetransitionhistoryQuery extends BaseParam {


	/**
	 * 主键Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 实例Id
	 */
	private String instanceid;

	private String instanceidFuzzy;

	/**
	 * 开始节点Id
	 */
	private String fromnodeid;

	private String fromnodeidFuzzy;

	/**
	 * 开始节点类型
	 */
	private Integer fromnodetype;

	/**
	 * 开始节点名称
	 */
	private String fromnodename;

	private String fromnodenameFuzzy;

	/**
	 * 结束节点Id
	 */
	private String tonodeid;

	private String tonodeidFuzzy;

	/**
	 * 结束节点类型
	 */
	private Integer tonodetype;

	/**
	 * 结束节点名称
	 */
	private String tonodename;

	private String tonodenameFuzzy;

	/**
	 * 转化状态
	 */
	private Integer transitionsate;

	/**
	 * 是否结束
	 */
	private Integer isfinish;

	/**
	 * 转化时间
	 */
	private String createdate;

	private String createdateStart;

	private String createdateEnd;

	/**
	 * 操作人Id
	 */
	private String createuserid;

	private String createuseridFuzzy;

	/**
	 * 操作人名称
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

	public void setFromnodeid(String fromnodeid){
		this.fromnodeid = fromnodeid;
	}

	public String getFromnodeid(){
		return this.fromnodeid;
	}

	public void setFromnodeidFuzzy(String fromnodeidFuzzy){
		this.fromnodeidFuzzy = fromnodeidFuzzy;
	}

	public String getFromnodeidFuzzy(){
		return this.fromnodeidFuzzy;
	}

	public void setFromnodetype(Integer fromnodetype){
		this.fromnodetype = fromnodetype;
	}

	public Integer getFromnodetype(){
		return this.fromnodetype;
	}

	public void setFromnodename(String fromnodename){
		this.fromnodename = fromnodename;
	}

	public String getFromnodename(){
		return this.fromnodename;
	}

	public void setFromnodenameFuzzy(String fromnodenameFuzzy){
		this.fromnodenameFuzzy = fromnodenameFuzzy;
	}

	public String getFromnodenameFuzzy(){
		return this.fromnodenameFuzzy;
	}

	public void setTonodeid(String tonodeid){
		this.tonodeid = tonodeid;
	}

	public String getTonodeid(){
		return this.tonodeid;
	}

	public void setTonodeidFuzzy(String tonodeidFuzzy){
		this.tonodeidFuzzy = tonodeidFuzzy;
	}

	public String getTonodeidFuzzy(){
		return this.tonodeidFuzzy;
	}

	public void setTonodetype(Integer tonodetype){
		this.tonodetype = tonodetype;
	}

	public Integer getTonodetype(){
		return this.tonodetype;
	}

	public void setTonodename(String tonodename){
		this.tonodename = tonodename;
	}

	public String getTonodename(){
		return this.tonodename;
	}

	public void setTonodenameFuzzy(String tonodenameFuzzy){
		this.tonodenameFuzzy = tonodenameFuzzy;
	}

	public String getTonodenameFuzzy(){
		return this.tonodenameFuzzy;
	}

	public void setTransitionsate(Integer transitionsate){
		this.transitionsate = transitionsate;
	}

	public Integer getTransitionsate(){
		return this.transitionsate;
	}

	public void setIsfinish(Integer isfinish){
		this.isfinish = isfinish;
	}

	public Integer getIsfinish(){
		return this.isfinish;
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
