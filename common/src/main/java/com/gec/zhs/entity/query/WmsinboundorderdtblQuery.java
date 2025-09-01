package com.gec.zhs.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 入库通知单明细参数
 */
public class WmsinboundorderdtblQuery extends BaseParam {


	/**
	 * 入库通知单明细号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 入库通知单号
	 */
	private String orderid;

	private String orderidFuzzy;

	/**
	 * 含税单价
	 */
	private BigDecimal price;

	/**
	 * 无税单价
	 */
	private BigDecimal pricenotax;

	/**
	 * 是否收货中(0:非收货中,1:收货中)
	 */
	private Integer instockstatus;

	/**
	 * 到货状况(SYS_GOODSARRIVESTATUS)
	 */
	private Integer asnstatus;

	/**
	 * 商品编号
	 */
	private String goodsid;

	private String goodsidFuzzy;

	/**
	 * 商品批号
	 */
	private String goodsbatch;

	private String goodsbatchFuzzy;

	/**
	 * 品质(SYS_QUALITYFLAG)
	 */
	private String qualityflg;

	private String qualityflgFuzzy;

	/**
	 * 通知数量
	 */
	private BigDecimal qrdernum;

	/**
	 * 到货数量
	 */
	private BigDecimal innum;

	/**
	 * 剩余数量
	 */
	private BigDecimal leavenum;

	/**
	 * 占用数量
	 */
	private BigDecimal holdnum;

	/**
	 * 生产日期
	 */
	private String proddate;

	private String proddateFuzzy;

	/**
	 * 失效日期
	 */
	private String expiredate;

	private String expiredateFuzzy;

	/**
	 * 税率
	 */
	private BigDecimal taxrate;

	/**
	 * 货主编号
	 */
	private String ownerid;

	private String owneridFuzzy;

	/**
	 * 备注
	 */
	private String remark;

	private String remarkFuzzy;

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

	public void setOrderid(String orderid){
		this.orderid = orderid;
	}

	public String getOrderid(){
		return this.orderid;
	}

	public void setOrderidFuzzy(String orderidFuzzy){
		this.orderidFuzzy = orderidFuzzy;
	}

	public String getOrderidFuzzy(){
		return this.orderidFuzzy;
	}

	public void setPrice(BigDecimal price){
		this.price = price;
	}

	public BigDecimal getPrice(){
		return this.price;
	}

	public void setPricenotax(BigDecimal pricenotax){
		this.pricenotax = pricenotax;
	}

	public BigDecimal getPricenotax(){
		return this.pricenotax;
	}

	public void setInstockstatus(Integer instockstatus){
		this.instockstatus = instockstatus;
	}

	public Integer getInstockstatus(){
		return this.instockstatus;
	}

	public void setAsnstatus(Integer asnstatus){
		this.asnstatus = asnstatus;
	}

	public Integer getAsnstatus(){
		return this.asnstatus;
	}

	public void setGoodsid(String goodsid){
		this.goodsid = goodsid;
	}

	public String getGoodsid(){
		return this.goodsid;
	}

	public void setGoodsidFuzzy(String goodsidFuzzy){
		this.goodsidFuzzy = goodsidFuzzy;
	}

	public String getGoodsidFuzzy(){
		return this.goodsidFuzzy;
	}

	public void setGoodsbatch(String goodsbatch){
		this.goodsbatch = goodsbatch;
	}

	public String getGoodsbatch(){
		return this.goodsbatch;
	}

	public void setGoodsbatchFuzzy(String goodsbatchFuzzy){
		this.goodsbatchFuzzy = goodsbatchFuzzy;
	}

	public String getGoodsbatchFuzzy(){
		return this.goodsbatchFuzzy;
	}

	public void setQualityflg(String qualityflg){
		this.qualityflg = qualityflg;
	}

	public String getQualityflg(){
		return this.qualityflg;
	}

	public void setQualityflgFuzzy(String qualityflgFuzzy){
		this.qualityflgFuzzy = qualityflgFuzzy;
	}

	public String getQualityflgFuzzy(){
		return this.qualityflgFuzzy;
	}

	public void setQrdernum(BigDecimal qrdernum){
		this.qrdernum = qrdernum;
	}

	public BigDecimal getQrdernum(){
		return this.qrdernum;
	}

	public void setInnum(BigDecimal innum){
		this.innum = innum;
	}

	public BigDecimal getInnum(){
		return this.innum;
	}

	public void setLeavenum(BigDecimal leavenum){
		this.leavenum = leavenum;
	}

	public BigDecimal getLeavenum(){
		return this.leavenum;
	}

	public void setHoldnum(BigDecimal holdnum){
		this.holdnum = holdnum;
	}

	public BigDecimal getHoldnum(){
		return this.holdnum;
	}

	public void setProddate(String proddate){
		this.proddate = proddate;
	}

	public String getProddate(){
		return this.proddate;
	}

	public void setProddateFuzzy(String proddateFuzzy){
		this.proddateFuzzy = proddateFuzzy;
	}

	public String getProddateFuzzy(){
		return this.proddateFuzzy;
	}

	public void setExpiredate(String expiredate){
		this.expiredate = expiredate;
	}

	public String getExpiredate(){
		return this.expiredate;
	}

	public void setExpiredateFuzzy(String expiredateFuzzy){
		this.expiredateFuzzy = expiredateFuzzy;
	}

	public String getExpiredateFuzzy(){
		return this.expiredateFuzzy;
	}

	public void setTaxrate(BigDecimal taxrate){
		this.taxrate = taxrate;
	}

	public BigDecimal getTaxrate(){
		return this.taxrate;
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

}
