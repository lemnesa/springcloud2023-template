package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 多对多关系集中映射
 */
public class Relevance implements Serializable {


	/**
	 * 流水号
	 */
	private String id;

	/**
	 * 描述
	 */
	private String description;

	/**
	 * 映射标识
	 */
	private String key;

	/**
	 * 状态
	 */
	private Integer status;

	/**
	 * 授权时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date operatetime;

	/**
	 * 授权人
	 */
	private String operatorid;

	/**
	 * 第一个表主键ID
	 */
	private String firstid;

	/**
	 * 第二个表主键ID
	 */
	private String secondid;

	/**
	 * 第三个表主键ID
	 */
	private String thirdid;

	/**
	 * 扩展信息
	 */
	private String extendinfo;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return this.description;
	}

	public void setKey(String key){
		this.key = key;
	}

	public String getKey(){
		return this.key;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setOperatetime(Date operatetime){
		this.operatetime = operatetime;
	}

	public Date getOperatetime(){
		return this.operatetime;
	}

	public void setOperatorid(String operatorid){
		this.operatorid = operatorid;
	}

	public String getOperatorid(){
		return this.operatorid;
	}

	public void setFirstid(String firstid){
		this.firstid = firstid;
	}

	public String getFirstid(){
		return this.firstid;
	}

	public void setSecondid(String secondid){
		this.secondid = secondid;
	}

	public String getSecondid(){
		return this.secondid;
	}

	public void setThirdid(String thirdid){
		this.thirdid = thirdid;
	}

	public String getThirdid(){
		return this.thirdid;
	}

	public void setExtendinfo(String extendinfo){
		this.extendinfo = extendinfo;
	}

	public String getExtendinfo(){
		return this.extendinfo;
	}

	@Override
	public String toString (){
		return "流水号:"+(id == null ? "空" : id)+"，描述:"+(description == null ? "空" : description)+"，映射标识:"+(key == null ? "空" : key)+"，状态:"+(status == null ? "空" : status)+"，授权时间:"+(operatetime == null ? "空" : DateUtil.format(operatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，授权人:"+(operatorid == null ? "空" : operatorid)+"，第一个表主键ID:"+(firstid == null ? "空" : firstid)+"，第二个表主键ID:"+(secondid == null ? "空" : secondid)+"，第三个表主键ID:"+(thirdid == null ? "空" : thirdid)+"，扩展信息:"+(extendinfo == null ? "空" : extendinfo);
	}
}
