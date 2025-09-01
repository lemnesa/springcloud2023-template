package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 定时任务参数
 */
public class OpenjobQuery extends BaseParam {


	/**
	 * Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 任务名称
	 */
	private String jobname;

	private String jobnameFuzzy;

	/**
	 * 任务执行次数
	 */
	private Integer tuncount;

	/**
	 * 异常次数
	 */
	private Integer errorcount;

	/**
	 * 下次执行时间
	 */
	private String nextruntime;

	private String nextruntimeStart;

	private String nextruntimeEnd;

	/**
	 * 最后一次执行时间
	 */
	private String lastruntime;

	private String lastruntimeStart;

	private String lastruntimeEnd;

	/**
	 * 最后一次失败时间
	 */
	private String lasterrortime;

	private String lasterrortimeStart;

	private String lasterrortimeEnd;

	/**
	 * 任务执行方式0：本地任务；1：外部接口任务
	 */
	private Integer jobtype;

	/**
	 * 任务地址
	 */
	private String jobcall;

	private String jobcallFuzzy;

	/**
	 * 任务参数，JSON格式
	 */
	private String jobcallparams;

	private String jobcallparamsFuzzy;

	/**
	 * CRON表达式
	 */
	private String cron;

	private String cronFuzzy;

	/**
	 * 任务运行状态（0：停止，1：正在运行，2：暂停）
	 */
	private Integer status;

	/**
	 * 备注
	 */
	private String remark;

	private String remarkFuzzy;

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

	/**
	 * 所属部门
	 */
	private String orgid;

	private String orgidFuzzy;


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

	public void setJobname(String jobname){
		this.jobname = jobname;
	}

	public String getJobname(){
		return this.jobname;
	}

	public void setJobnameFuzzy(String jobnameFuzzy){
		this.jobnameFuzzy = jobnameFuzzy;
	}

	public String getJobnameFuzzy(){
		return this.jobnameFuzzy;
	}

	public void setTuncount(Integer tuncount){
		this.tuncount = tuncount;
	}

	public Integer getTuncount(){
		return this.tuncount;
	}

	public void setErrorcount(Integer errorcount){
		this.errorcount = errorcount;
	}

	public Integer getErrorcount(){
		return this.errorcount;
	}

	public void setNextruntime(String nextruntime){
		this.nextruntime = nextruntime;
	}

	public String getNextruntime(){
		return this.nextruntime;
	}

	public void setNextruntimeStart(String nextruntimeStart){
		this.nextruntimeStart = nextruntimeStart;
	}

	public String getNextruntimeStart(){
		return this.nextruntimeStart;
	}
	public void setNextruntimeEnd(String nextruntimeEnd){
		this.nextruntimeEnd = nextruntimeEnd;
	}

	public String getNextruntimeEnd(){
		return this.nextruntimeEnd;
	}

	public void setLastruntime(String lastruntime){
		this.lastruntime = lastruntime;
	}

	public String getLastruntime(){
		return this.lastruntime;
	}

	public void setLastruntimeStart(String lastruntimeStart){
		this.lastruntimeStart = lastruntimeStart;
	}

	public String getLastruntimeStart(){
		return this.lastruntimeStart;
	}
	public void setLastruntimeEnd(String lastruntimeEnd){
		this.lastruntimeEnd = lastruntimeEnd;
	}

	public String getLastruntimeEnd(){
		return this.lastruntimeEnd;
	}

	public void setLasterrortime(String lasterrortime){
		this.lasterrortime = lasterrortime;
	}

	public String getLasterrortime(){
		return this.lasterrortime;
	}

	public void setLasterrortimeStart(String lasterrortimeStart){
		this.lasterrortimeStart = lasterrortimeStart;
	}

	public String getLasterrortimeStart(){
		return this.lasterrortimeStart;
	}
	public void setLasterrortimeEnd(String lasterrortimeEnd){
		this.lasterrortimeEnd = lasterrortimeEnd;
	}

	public String getLasterrortimeEnd(){
		return this.lasterrortimeEnd;
	}

	public void setJobtype(Integer jobtype){
		this.jobtype = jobtype;
	}

	public Integer getJobtype(){
		return this.jobtype;
	}

	public void setJobcall(String jobcall){
		this.jobcall = jobcall;
	}

	public String getJobcall(){
		return this.jobcall;
	}

	public void setJobcallFuzzy(String jobcallFuzzy){
		this.jobcallFuzzy = jobcallFuzzy;
	}

	public String getJobcallFuzzy(){
		return this.jobcallFuzzy;
	}

	public void setJobcallparams(String jobcallparams){
		this.jobcallparams = jobcallparams;
	}

	public String getJobcallparams(){
		return this.jobcallparams;
	}

	public void setJobcallparamsFuzzy(String jobcallparamsFuzzy){
		this.jobcallparamsFuzzy = jobcallparamsFuzzy;
	}

	public String getJobcallparamsFuzzy(){
		return this.jobcallparamsFuzzy;
	}

	public void setCron(String cron){
		this.cron = cron;
	}

	public String getCron(){
		return this.cron;
	}

	public void setCronFuzzy(String cronFuzzy){
		this.cronFuzzy = cronFuzzy;
	}

	public String getCronFuzzy(){
		return this.cronFuzzy;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setRemark(String remark){
		this.remark = remark;
	}

	public String getRemark(){
		return this.remark;
	}

	public void setRemarkFuzzy(String remarkFuzzy){
		this.remarkFuzzy = remarkFuzzy;
	}

	public String getRemarkFuzzy(){
		return this.remarkFuzzy;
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

	public void setOrgid(String orgid){
		this.orgid = orgid;
	}

	public String getOrgid(){
		return this.orgid;
	}

	public void setOrgidFuzzy(String orgidFuzzy){
		this.orgidFuzzy = orgidFuzzy;
	}

	public String getOrgidFuzzy(){
		return this.orgidFuzzy;
	}

}
