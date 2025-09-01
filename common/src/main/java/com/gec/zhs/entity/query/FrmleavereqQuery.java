package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 模拟一个自定页面的表单，该数据会关联到流程实例FrmData，可用于复杂页面的设计及后期的数据分析参数
 */
public class FrmleavereqQuery extends BaseParam {


	/**
	 * ID
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 请假人姓名
	 */
	private String username;

	private String usernameFuzzy;

	/**
	 * 请假分类，病假，事假，公休等
	 */
	private String requesttype;

	private String requesttypeFuzzy;

	/**
	 * 开始日期
	 */
	private String startdate;

	private String startdateStart;

	private String startdateEnd;

	/**
	 * 开始时间
	 */
	private String starttime;

	private String starttimeStart;

	private String starttimeEnd;

	/**
	 * 结束日期
	 */
	private String enddate;

	private String enddateStart;

	private String enddateEnd;

	/**
	 * 结束时间
	 */
	private String endtime;

	private String endtimeStart;

	private String endtimeEnd;

	/**
	 * 请假说明
	 */
	private String requestcomment;

	private String requestcommentFuzzy;

	/**
	 * 附件，用于提交病假证据等
	 */
	private String attachment;

	private String attachmentFuzzy;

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

	/**
	 * 所属流程ID
	 */
	private String flowinstanceid;

	private String flowinstanceidFuzzy;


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

	public void setUsername(String username){
		this.username = username;
	}

	public String getUsername(){
		return this.username;
	}

	public void setUsernameFuzzy(String usernameFuzzy){
		this.usernameFuzzy = usernameFuzzy;
	}

	public String getUsernameFuzzy(){
		return this.usernameFuzzy;
	}

	public void setRequesttype(String requesttype){
		this.requesttype = requesttype;
	}

	public String getRequesttype(){
		return this.requesttype;
	}

	public void setRequesttypeFuzzy(String requesttypeFuzzy){
		this.requesttypeFuzzy = requesttypeFuzzy;
	}

	public String getRequesttypeFuzzy(){
		return this.requesttypeFuzzy;
	}

	public void setStartdate(String startdate){
		this.startdate = startdate;
	}

	public String getStartdate(){
		return this.startdate;
	}

	public void setStartdateStart(String startdateStart){
		this.startdateStart = startdateStart;
	}

	public String getStartdateStart(){
		return this.startdateStart;
	}
	public void setStartdateEnd(String startdateEnd){
		this.startdateEnd = startdateEnd;
	}

	public String getStartdateEnd(){
		return this.startdateEnd;
	}

	public void setStarttime(String starttime){
		this.starttime = starttime;
	}

	public String getStarttime(){
		return this.starttime;
	}

	public void setStarttimeStart(String starttimeStart){
		this.starttimeStart = starttimeStart;
	}

	public String getStarttimeStart(){
		return this.starttimeStart;
	}
	public void setStarttimeEnd(String starttimeEnd){
		this.starttimeEnd = starttimeEnd;
	}

	public String getStarttimeEnd(){
		return this.starttimeEnd;
	}

	public void setEnddate(String enddate){
		this.enddate = enddate;
	}

	public String getEnddate(){
		return this.enddate;
	}

	public void setEnddateStart(String enddateStart){
		this.enddateStart = enddateStart;
	}

	public String getEnddateStart(){
		return this.enddateStart;
	}
	public void setEnddateEnd(String enddateEnd){
		this.enddateEnd = enddateEnd;
	}

	public String getEnddateEnd(){
		return this.enddateEnd;
	}

	public void setEndtime(String endtime){
		this.endtime = endtime;
	}

	public String getEndtime(){
		return this.endtime;
	}

	public void setEndtimeStart(String endtimeStart){
		this.endtimeStart = endtimeStart;
	}

	public String getEndtimeStart(){
		return this.endtimeStart;
	}
	public void setEndtimeEnd(String endtimeEnd){
		this.endtimeEnd = endtimeEnd;
	}

	public String getEndtimeEnd(){
		return this.endtimeEnd;
	}

	public void setRequestcomment(String requestcomment){
		this.requestcomment = requestcomment;
	}

	public String getRequestcomment(){
		return this.requestcomment;
	}

	public void setRequestcommentFuzzy(String requestcommentFuzzy){
		this.requestcommentFuzzy = requestcommentFuzzy;
	}

	public String getRequestcommentFuzzy(){
		return this.requestcommentFuzzy;
	}

	public void setAttachment(String attachment){
		this.attachment = attachment;
	}

	public String getAttachment(){
		return this.attachment;
	}

	public void setAttachmentFuzzy(String attachmentFuzzy){
		this.attachmentFuzzy = attachmentFuzzy;
	}

	public String getAttachmentFuzzy(){
		return this.attachmentFuzzy;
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

	public void setFlowinstanceid(String flowinstanceid){
		this.flowinstanceid = flowinstanceid;
	}

	public String getFlowinstanceid(){
		return this.flowinstanceid;
	}

	public void setFlowinstanceidFuzzy(String flowinstanceidFuzzy){
		this.flowinstanceidFuzzy = flowinstanceidFuzzy;
	}

	public String getFlowinstanceidFuzzy(){
		return this.flowinstanceidFuzzy;
	}

}
