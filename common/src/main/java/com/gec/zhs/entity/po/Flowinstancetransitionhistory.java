package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 工作流实例流转历史记录
 */
public class Flowinstancetransitionhistory implements Serializable {


	/**
	 * 主键Id
	 */
	private String id;

	/**
	 * 实例Id
	 */
	private String instanceid;

	/**
	 * 开始节点Id
	 */
	private String fromnodeid;

	/**
	 * 开始节点类型
	 */
	private Integer fromnodetype;

	/**
	 * 开始节点名称
	 */
	private String fromnodename;

	/**
	 * 结束节点Id
	 */
	private String tonodeid;

	/**
	 * 结束节点类型
	 */
	private Integer tonodetype;

	/**
	 * 结束节点名称
	 */
	private String tonodename;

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
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createdate;

	/**
	 * 操作人Id
	 */
	private String createuserid;

	/**
	 * 操作人名称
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

	public void setFromnodeid(String fromnodeid){
		this.fromnodeid = fromnodeid;
	}

	public String getFromnodeid(){
		return this.fromnodeid;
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

	public void setTonodeid(String tonodeid){
		this.tonodeid = tonodeid;
	}

	public String getTonodeid(){
		return this.tonodeid;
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
		return "主键Id:"+(id == null ? "空" : id)+"，实例Id:"+(instanceid == null ? "空" : instanceid)+"，开始节点Id:"+(fromnodeid == null ? "空" : fromnodeid)+"，开始节点类型:"+(fromnodetype == null ? "空" : fromnodetype)+"，开始节点名称:"+(fromnodename == null ? "空" : fromnodename)+"，结束节点Id:"+(tonodeid == null ? "空" : tonodeid)+"，结束节点类型:"+(tonodetype == null ? "空" : tonodetype)+"，结束节点名称:"+(tonodename == null ? "空" : tonodename)+"，转化状态:"+(transitionsate == null ? "空" : transitionsate)+"，是否结束:"+(isfinish == null ? "空" : isfinish)+"，转化时间:"+(createdate == null ? "空" : DateUtil.format(createdate, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，操作人Id:"+(createuserid == null ? "空" : createuserid)+"，操作人名称:"+(createusername == null ? "空" : createusername);
	}
}
