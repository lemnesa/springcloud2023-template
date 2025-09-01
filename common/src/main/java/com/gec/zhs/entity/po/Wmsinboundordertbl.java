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
 * 入库通知单（入库订单）
 */
public class Wmsinboundordertbl implements Serializable {


	/**
	 * 入库通知单号
	 */
	private String id;

	/**
	 * 相关单据号
	 */
	private String externalno;

	/**
	 * 相关单据类型
	 */
	private String externaltype;

	/**
	 * 入库通知单状态(SYS_INSTCINFORMSTATUS)
	 */
	private Integer status;

	/**
	 * 入库类型(SYS_INSTCTYPE)
	 */
	private String ordertype;

	/**
	 * 商品类别
	 */
	private String goodstype;

	/**
	 * 采购单号
	 */
	private String purchaseno;

	/**
	 * 仓库编号
	 */
	private String stockid;

	/**
	 * 货主编号(固定值CQM)
	 */
	private String ownerid;

	/**
	 * 承运人编号
	 */
	private String shipperid;

	/**
	 * 供应商编号
	 */
	private String supplierid;

	/**
	 * 预定入库时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date scheduledinboundtime;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 有效标志
	 */
	private Integer enable;

	/**
	 * 承运方式
	 */
	private String transfertype;

	/**
	 * 是否入保税库(0:否,1:是)
	 */
	private Integer inbondedarea;

	/**
	 * 销退箱数
	 */
	private BigDecimal returnboxnum;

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

	public void setExternalno(String externalno){
		this.externalno = externalno;
	}

	public String getExternalno(){
		return this.externalno;
	}

	public void setExternaltype(String externaltype){
		this.externaltype = externaltype;
	}

	public String getExternaltype(){
		return this.externaltype;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setOrdertype(String ordertype){
		this.ordertype = ordertype;
	}

	public String getOrdertype(){
		return this.ordertype;
	}

	public void setGoodstype(String goodstype){
		this.goodstype = goodstype;
	}

	public String getGoodstype(){
		return this.goodstype;
	}

	public void setPurchaseno(String purchaseno){
		this.purchaseno = purchaseno;
	}

	public String getPurchaseno(){
		return this.purchaseno;
	}

	public void setStockid(String stockid){
		this.stockid = stockid;
	}

	public String getStockid(){
		return this.stockid;
	}

	public void setOwnerid(String ownerid){
		this.ownerid = ownerid;
	}

	public String getOwnerid(){
		return this.ownerid;
	}

	public void setShipperid(String shipperid){
		this.shipperid = shipperid;
	}

	public String getShipperid(){
		return this.shipperid;
	}

	public void setSupplierid(String supplierid){
		this.supplierid = supplierid;
	}

	public String getSupplierid(){
		return this.supplierid;
	}

	public void setScheduledinboundtime(Date scheduledinboundtime){
		this.scheduledinboundtime = scheduledinboundtime;
	}

	public Date getScheduledinboundtime(){
		return this.scheduledinboundtime;
	}

	public void setRemark(String remark){
		this.remark = remark;
	}

	public String getRemark(){
		return this.remark;
	}

	public void setEnable(Integer enable){
		this.enable = enable;
	}

	public Integer getEnable(){
		return this.enable;
	}

	public void setTransfertype(String transfertype){
		this.transfertype = transfertype;
	}

	public String getTransfertype(){
		return this.transfertype;
	}

	public void setInbondedarea(Integer inbondedarea){
		this.inbondedarea = inbondedarea;
	}

	public Integer getInbondedarea(){
		return this.inbondedarea;
	}

	public void setReturnboxnum(BigDecimal returnboxnum){
		this.returnboxnum = returnboxnum;
	}

	public BigDecimal getReturnboxnum(){
		return this.returnboxnum;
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
		return "入库通知单号:"+(id == null ? "空" : id)+"，相关单据号:"+(externalno == null ? "空" : externalno)+"，相关单据类型:"+(externaltype == null ? "空" : externaltype)+"，入库通知单状态(SYS_INSTCINFORMSTATUS):"+(status == null ? "空" : status)+"，入库类型(SYS_INSTCTYPE):"+(ordertype == null ? "空" : ordertype)+"，商品类别:"+(goodstype == null ? "空" : goodstype)+"，采购单号:"+(purchaseno == null ? "空" : purchaseno)+"，仓库编号:"+(stockid == null ? "空" : stockid)+"，货主编号(固定值CQM):"+(ownerid == null ? "空" : ownerid)+"，承运人编号:"+(shipperid == null ? "空" : shipperid)+"，供应商编号:"+(supplierid == null ? "空" : supplierid)+"，预定入库时间:"+(scheduledinboundtime == null ? "空" : DateUtil.format(scheduledinboundtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，备注:"+(remark == null ? "空" : remark)+"，有效标志:"+(enable == null ? "空" : enable)+"，承运方式:"+(transfertype == null ? "空" : transfertype)+"，是否入保税库(0:否,1:是):"+(inbondedarea == null ? "空" : inbondedarea)+"，销退箱数:"+(returnboxnum == null ? "空" : returnboxnum)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，创建人:"+(createusername == null ? "空" : createusername)+"，最后更新时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新人ID:"+(updateuserid == null ? "空" : updateuserid)+"，最后更新人:"+(updateusername == null ? "空" : updateusername)+"，所属部门:"+(orgid == null ? "空" : orgid);
	}
}
