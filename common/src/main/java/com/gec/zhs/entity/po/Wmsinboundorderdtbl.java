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
 * 入库通知单明细
 */
public class Wmsinboundorderdtbl implements Serializable {


	/**
	 * 入库通知单明细号
	 */
	private String id;

	/**
	 * 入库通知单号
	 */
	private String orderid;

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

	/**
	 * 商品批号
	 */
	private String goodsbatch;

	/**
	 * 品质(SYS_QUALITYFLAG)
	 */
	private String qualityflg;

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

	/**
	 * 失效日期
	 */
	private String expiredate;

	/**
	 * 税率
	 */
	private BigDecimal taxrate;

	/**
	 * 货主编号
	 */
	private String ownerid;

	/**
	 * 备注
	 */
	private String remark;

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


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setOrderid(String orderid){
		this.orderid = orderid;
	}

	public String getOrderid(){
		return this.orderid;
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

	public void setGoodsbatch(String goodsbatch){
		this.goodsbatch = goodsbatch;
	}

	public String getGoodsbatch(){
		return this.goodsbatch;
	}

	public void setQualityflg(String qualityflg){
		this.qualityflg = qualityflg;
	}

	public String getQualityflg(){
		return this.qualityflg;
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

	public void setExpiredate(String expiredate){
		this.expiredate = expiredate;
	}

	public String getExpiredate(){
		return this.expiredate;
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

	public void setRemark(String remark){
		this.remark = remark;
	}

	public String getRemark(){
		return this.remark;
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

	@Override
	public String toString (){
		return "入库通知单明细号:"+(id == null ? "空" : id)+"，入库通知单号:"+(orderid == null ? "空" : orderid)+"，含税单价:"+(price == null ? "空" : price)+"，无税单价:"+(pricenotax == null ? "空" : pricenotax)+"，是否收货中(0:非收货中,1:收货中):"+(instockstatus == null ? "空" : instockstatus)+"，到货状况(SYS_GOODSARRIVESTATUS):"+(asnstatus == null ? "空" : asnstatus)+"，商品编号:"+(goodsid == null ? "空" : goodsid)+"，商品批号:"+(goodsbatch == null ? "空" : goodsbatch)+"，品质(SYS_QUALITYFLAG):"+(qualityflg == null ? "空" : qualityflg)+"，通知数量:"+(qrdernum == null ? "空" : qrdernum)+"，到货数量:"+(innum == null ? "空" : innum)+"，剩余数量:"+(leavenum == null ? "空" : leavenum)+"，占用数量:"+(holdnum == null ? "空" : holdnum)+"，生产日期:"+(proddate == null ? "空" : proddate)+"，失效日期:"+(expiredate == null ? "空" : expiredate)+"，税率:"+(taxrate == null ? "空" : taxrate)+"，货主编号:"+(ownerid == null ? "空" : ownerid)+"，备注:"+(remark == null ? "空" : remark)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，创建人:"+(createusername == null ? "空" : createusername)+"，最后更新时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新人ID:"+(updateuserid == null ? "空" : updateuserid)+"，最后更新人:"+(updateusername == null ? "空" : updateusername);
	}
}
