package com.gec.zhs.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 出入库信息表参数
 */
public class StockQuery extends BaseParam {


	/**
	 * 数据ID
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 产品名称
	 */
	private String name;

	private String nameFuzzy;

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

	private String viewableFuzzy;

	/**
	 * 操作人
	 */
	private String user;

	private String userFuzzy;

	/**
	 * 操作时间
	 */
	private String time;

	private String timeStart;

	private String timeEnd;

	/**
	 * 组织ID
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

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setNameFuzzy(String nameFuzzy){
		this.nameFuzzy = nameFuzzy;
	}

	public String getNameFuzzy(){
		return this.nameFuzzy;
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

	public void setViewableFuzzy(String viewableFuzzy){
		this.viewableFuzzy = viewableFuzzy;
	}

	public String getViewableFuzzy(){
		return this.viewableFuzzy;
	}

	public void setUser(String user){
		this.user = user;
	}

	public String getUser(){
		return this.user;
	}

	public void setUserFuzzy(String userFuzzy){
		this.userFuzzy = userFuzzy;
	}

	public String getUserFuzzy(){
		return this.userFuzzy;
	}

	public void setTime(String time){
		this.time = time;
	}

	public String getTime(){
		return this.time;
	}

	public void setTimeStart(String timeStart){
		this.timeStart = timeStart;
	}

	public String getTimeStart(){
		return this.timeStart;
	}
	public void setTimeEnd(String timeEnd){
		this.timeEnd = timeEnd;
	}

	public String getTimeEnd(){
		return this.timeEnd;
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
