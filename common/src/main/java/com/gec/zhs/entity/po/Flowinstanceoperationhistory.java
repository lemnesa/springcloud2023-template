package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 工作流实例操作记录
 */
public class Flowinstanceoperationhistory implements Serializable {


	/**
	 * 主键Id
	 */
	private String id;

	/**
	 * 实例进程Id
	 */
	private String instanceid;

	/**
	 * 操作内容
	 */
	private String content;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createdate;

	/**
	 * 创建用户主键
	 */
	private String createuserid;

	/**
	 * 创建用户
	 */
	private String createusername;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setInstanceid(String instanceid){
		this.instanceid = instanceid;
	}

	public String getInstanceid(){
		return this.instanceid;
	}

	public void setContent(String content){
		this.content = content;
	}

	public String getContent(){
		return this.content;
	}

	public void setCreatedate(Date createdate){
		this.createdate = createdate;
	}

	public Date getCreatedate(){
		return this.createdate;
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

	@Override
	public String toString (){
		return "主键Id:"+(id == null ? "空" : id)+"，实例进程Id:"+(instanceid == null ? "空" : instanceid)+"，操作内容:"+(content == null ? "空" : content)+"，创建时间:"+(createdate == null ? "空" : DateUtil.format(createdate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建用户主键:"+(createuserid == null ? "空" : createuserid)+"，创建用户:"+(createusername == null ? "空" : createusername);
	}
}
