package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 出入库信息表
 */
public class Stock implements Serializable {


	/**
	 * 数据ID
	 */
	private String id;

	/**
	 * 产品名称
	 */
	private String name;

	/**
	 * 产品数量
	 */
	private Integer number;

	/**
	 * 产品单价
	 */
	private BigDecimal price;

	/**
	 * 出库/入库
	 */
	private Integer status;

	/**
	 * 可见范围
	 */
	private String viewable;

	/**
	 * 操作人
	 */
	private String user;

	/**
	 * 操作时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date time;

	/**
	 * 组织ID
	 */
	private String orgid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setNumber(Integer number){
		this.number = number;
	}

	public Integer getNumber(){
		return this.number;
	}

	public void setPrice(BigDecimal price){
		this.price = price;
	}

	public BigDecimal getPrice(){
		return this.price;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setViewable(String viewable){
		this.viewable = viewable;
	}

	public String getViewable(){
		return this.viewable;
	}

	public void setUser(String user){
		this.user = user;
	}

	public String getUser(){
		return this.user;
	}

	public void setTime(Date time){
		this.time = time;
	}

	public Date getTime(){
		return this.time;
	}

	public void setOrgid(String orgid){
		this.orgid = orgid;
	}

	public String getOrgid(){
		return this.orgid;
	}

	@Override
	public String toString (){
		return "数据ID:"+(id == null ? "空" : id)+"，产品名称:"+(name == null ? "空" : name)+"，产品数量:"+(number == null ? "空" : number)+"，产品单价:"+(price == null ? "空" : price)+"，出库/入库:"+(status == null ? "空" : status)+"，可见范围:"+(viewable == null ? "空" : viewable)+"，操作人:"+(user == null ? "空" : user)+"，操作时间:"+(time == null ? "空" : DateUtil.format(time, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，组织ID:"+(orgid == null ? "空" : orgid);
	}
}
