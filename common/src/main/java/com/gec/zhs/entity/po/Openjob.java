package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 定时任务
 */
public class Openjob implements Serializable {


	/**
	 * Id
	 */
	private String id;

	/**
	 * 任务名称
	 */
	private String jobname;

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
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date nextruntime;

	/**
	 * 最后一次执行时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date lastruntime;

	/**
	 * 最后一次失败时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date lasterrortime;

	/**
	 * 任务执行方式0：本地任务；1：外部接口任务
	 */
	private Integer jobtype;

	/**
	 * 任务地址
	 */
	private String jobcall;

	/**
	 * 任务参数，JSON格式
	 */
	private String jobcallparams;

	/**
	 * CRON表达式
	 */
	private String cron;

	/**
	 * 任务运行状态（0：停止，1：正在运行，2：暂停）
	 */
	private Integer status;

	/**
	 * 备注
	 */
	private String remark;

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

	/**
	 * 所属部门
	 */
	private String orgid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setJobname(String jobname){
		this.jobname = jobname;
	}

	public String getJobname(){
		return this.jobname;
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

	public void setNextruntime(Date nextruntime){
		this.nextruntime = nextruntime;
	}

	public Date getNextruntime(){
		return this.nextruntime;
	}

	public void setLastruntime(Date lastruntime){
		this.lastruntime = lastruntime;
	}

	public Date getLastruntime(){
		return this.lastruntime;
	}

	public void setLasterrortime(Date lasterrortime){
		this.lasterrortime = lasterrortime;
	}

	public Date getLasterrortime(){
		return this.lasterrortime;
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

	public void setJobcallparams(String jobcallparams){
		this.jobcallparams = jobcallparams;
	}

	public String getJobcallparams(){
		return this.jobcallparams;
	}

	public void setCron(String cron){
		this.cron = cron;
	}

	public String getCron(){
		return this.cron;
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

	public void setOrgid(String orgid){
		this.orgid = orgid;
	}

	public String getOrgid(){
		return this.orgid;
	}

	@Override
	public String toString (){
		return "Id:"+(id == null ? "空" : id)+"，任务名称:"+(jobname == null ? "空" : jobname)+"，任务执行次数:"+(tuncount == null ? "空" : tuncount)+"，异常次数:"+(errorcount == null ? "空" : errorcount)+"，下次执行时间:"+(nextruntime == null ? "空" : DateUtil.format(nextruntime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后一次执行时间:"+(lastruntime == null ? "空" : DateUtil.format(lastruntime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后一次失败时间:"+(lasterrortime == null ? "空" : DateUtil.format(lasterrortime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，任务执行方式0：本地任务；1：外部接口任务:"+(jobtype == null ? "空" : jobtype)+"，任务地址:"+(jobcall == null ? "空" : jobcall)+"，任务参数，JSON格式:"+(jobcallparams == null ? "空" : jobcallparams)+"，CRON表达式:"+(cron == null ? "空" : cron)+"，任务运行状态（0：停止，1：正在运行，2：暂停）:"+(status == null ? "空" : status)+"，备注:"+(remark == null ? "空" : remark)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，创建人:"+(createusername == null ? "空" : createusername)+"，最后更新时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新人ID:"+(updateuserid == null ? "空" : updateuserid)+"，最后更新人:"+(updateusername == null ? "空" : updateusername)+"，所属部门:"+(orgid == null ? "空" : orgid);
	}
}
