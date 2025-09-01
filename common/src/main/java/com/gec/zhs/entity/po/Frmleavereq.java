package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 模拟一个自定页面的表单，该数据会关联到流程实例FrmData，可用于复杂页面的设计及后期的数据分析
 */
public class Frmleavereq implements Serializable {


	/**
	 * ID
	 */
	private String id;

	/**
	 * 请假人姓名
	 */
	private String username;

	/**
	 * 请假分类，病假，事假，公休等
	 */
	private String requesttype;

	/**
	 * 开始日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date startdate;

	/**
	 * 开始时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date starttime;

	/**
	 * 结束日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date enddate;

	/**
	 * 结束时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date endtime;

	/**
	 * 请假说明
	 */
	private String requestcomment;

	/**
	 * 附件，用于提交病假证据等
	 */
	private String attachment;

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

	/**
	 * 所属流程ID
	 */
	private String flowinstanceid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setUsername(String username){
		this.username = username;
	}

	public String getUsername(){
		return this.username;
	}

	public void setRequesttype(String requesttype){
		this.requesttype = requesttype;
	}

	public String getRequesttype(){
		return this.requesttype;
	}

	public void setStartdate(Date startdate){
		this.startdate = startdate;
	}

	public Date getStartdate(){
		return this.startdate;
	}

	public void setStarttime(Date starttime){
		this.starttime = starttime;
	}

	public Date getStarttime(){
		return this.starttime;
	}

	public void setEnddate(Date enddate){
		this.enddate = enddate;
	}

	public Date getEnddate(){
		return this.enddate;
	}

	public void setEndtime(Date endtime){
		this.endtime = endtime;
	}

	public Date getEndtime(){
		return this.endtime;
	}

	public void setRequestcomment(String requestcomment){
		this.requestcomment = requestcomment;
	}

	public String getRequestcomment(){
		return this.requestcomment;
	}

	public void setAttachment(String attachment){
		this.attachment = attachment;
	}

	public String getAttachment(){
		return this.attachment;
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

	public void setFlowinstanceid(String flowinstanceid){
		this.flowinstanceid = flowinstanceid;
	}

	public String getFlowinstanceid(){
		return this.flowinstanceid;
	}

	@Override
	public String toString (){
		return "ID:"+(id == null ? "空" : id)+"，请假人姓名:"+(username == null ? "空" : username)+"，请假分类，病假，事假，公休等:"+(requesttype == null ? "空" : requesttype)+"，开始日期:"+(startdate == null ? "空" : DateUtil.format(startdate, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，开始时间:"+(starttime == null ? "空" : DateUtil.format(starttime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，结束日期:"+(enddate == null ? "空" : DateUtil.format(enddate, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，结束时间:"+(endtime == null ? "空" : DateUtil.format(endtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，请假说明:"+(requestcomment == null ? "空" : requestcomment)+"，附件，用于提交病假证据等:"+(attachment == null ? "空" : attachment)+"，创建时间:"+(createdate == null ? "空" : DateUtil.format(createdate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建用户主键:"+(createuserid == null ? "空" : createuserid)+"，创建用户:"+(createusername == null ? "空" : createusername)+"，所属流程ID:"+(flowinstanceid == null ? "空" : flowinstanceid);
	}
}
