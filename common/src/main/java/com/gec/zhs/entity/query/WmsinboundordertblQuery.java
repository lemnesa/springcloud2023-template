package com.gec.zhs.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 入库通知单（入库订单）参数
 */
public class WmsinboundordertblQuery extends BaseParam {


	/**
	 * 入库通知单号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 相关单据号
	 */
	private String externalno;

	private String externalnoFuzzy;

	/**
	 * 相关单据类型
	 */
	private String externaltype;

	private String externaltypeFuzzy;

	/**
	 * 入库通知单状态(SYS_INSTCINFORMSTATUS)
	 */
	private Integer status;

	/**
	 * 入库类型(SYS_INSTCTYPE)
	 */
	private String ordertype;

	private String ordertypeFuzzy;

	/**
	 * 商品类别
	 */
	private String goodstype;

	private String goodstypeFuzzy;

	/**
	 * 采购单号
	 */
	private String purchaseno;

	private String purchasenoFuzzy;

	/**
	 * 仓库编号
	 */
	private String stockid;

	private String stockidFuzzy;

	/**
	 * 货主编号(固定值CQM)
	 */
	private String ownerid;

	private String owneridFuzzy;

	/**
	 * 承运人编号
	 */
	private String shipperid;

	private String shipperidFuzzy;

	/**
	 * 供应商编号
	 */
	private String supplierid;

	private String supplieridFuzzy;

	/**
	 * 预定入库时间
	 */
	private String scheduledinboundtime;

	private String scheduledinboundtimeStart;

	private String scheduledinboundtimeEnd;

	/**
	 * 备注
	 */
	private String remark;

	private String remarkFuzzy;

	/**
	 * 有效标志
	 */
	private Integer enable;

	/**
	 * 承运方式
	 */
	private String transfertype;

	private String transfertypeFuzzy;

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

	public void setExternalno(String externalno){
		this.externalno = externalno;
	}

	public String getExternalno(){
		return this.externalno;
	}

	public void setExternalnoFuzzy(String externalnoFuzzy){
		this.externalnoFuzzy = externalnoFuzzy;
	}

	public String getExternalnoFuzzy(){
		return this.externalnoFuzzy;
	}

	public void setExternaltype(String externaltype){
		this.externaltype = externaltype;
	}

	public String getExternaltype(){
		return this.externaltype;
	}

	public void setExternaltypeFuzzy(String externaltypeFuzzy){
		this.externaltypeFuzzy = externaltypeFuzzy;
	}

	public String getExternaltypeFuzzy(){
		return this.externaltypeFuzzy;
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

	public void setOrdertypeFuzzy(String ordertypeFuzzy){
		this.ordertypeFuzzy = ordertypeFuzzy;
	}

	public String getOrdertypeFuzzy(){
		return this.ordertypeFuzzy;
	}

	public void setGoodstype(String goodstype){
		this.goodstype = goodstype;
	}

	public String getGoodstype(){
		return this.goodstype;
	}

	public void setGoodstypeFuzzy(String goodstypeFuzzy){
		this.goodstypeFuzzy = goodstypeFuzzy;
	}

	public String getGoodstypeFuzzy(){
		return this.goodstypeFuzzy;
	}

	public void setPurchaseno(String purchaseno){
		this.purchaseno = purchaseno;
	}

	public String getPurchaseno(){
		return this.purchaseno;
	}

	public void setPurchasenoFuzzy(String purchasenoFuzzy){
		this.purchasenoFuzzy = purchasenoFuzzy;
	}

	public String getPurchasenoFuzzy(){
		return this.purchasenoFuzzy;
	}

	public void setStockid(String stockid){
		this.stockid = stockid;
	}

	public String getStockid(){
		return this.stockid;
	}

	public void setStockidFuzzy(String stockidFuzzy){
		this.stockidFuzzy = stockidFuzzy;
	}

	public String getStockidFuzzy(){
		return this.stockidFuzzy;
	}

	public void setOwnerid(String ownerid){
		this.ownerid = ownerid;
	}

	public String getOwnerid(){
		return this.ownerid;
	}

	public void setOwneridFuzzy(String owneridFuzzy){
		this.owneridFuzzy = owneridFuzzy;
	}

	public String getOwneridFuzzy(){
		return this.owneridFuzzy;
	}

	public void setShipperid(String shipperid){
		this.shipperid = shipperid;
	}

	public String getShipperid(){
		return this.shipperid;
	}

	public void setShipperidFuzzy(String shipperidFuzzy){
		this.shipperidFuzzy = shipperidFuzzy;
	}

	public String getShipperidFuzzy(){
		return this.shipperidFuzzy;
	}

	public void setSupplierid(String supplierid){
		this.supplierid = supplierid;
	}

	public String getSupplierid(){
		return this.supplierid;
	}

	public void setSupplieridFuzzy(String supplieridFuzzy){
		this.supplieridFuzzy = supplieridFuzzy;
	}

	public String getSupplieridFuzzy(){
		return this.supplieridFuzzy;
	}

	public void setScheduledinboundtime(String scheduledinboundtime){
		this.scheduledinboundtime = scheduledinboundtime;
	}

	public String getScheduledinboundtime(){
		return this.scheduledinboundtime;
	}

	public void setScheduledinboundtimeStart(String scheduledinboundtimeStart){
		this.scheduledinboundtimeStart = scheduledinboundtimeStart;
	}

	public String getScheduledinboundtimeStart(){
		return this.scheduledinboundtimeStart;
	}
	public void setScheduledinboundtimeEnd(String scheduledinboundtimeEnd){
		this.scheduledinboundtimeEnd = scheduledinboundtimeEnd;
	}

	public String getScheduledinboundtimeEnd(){
		return this.scheduledinboundtimeEnd;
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

	public void setTransfertypeFuzzy(String transfertypeFuzzy){
		this.transfertypeFuzzy = transfertypeFuzzy;
	}

	public String getTransfertypeFuzzy(){
		return this.transfertypeFuzzy;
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
