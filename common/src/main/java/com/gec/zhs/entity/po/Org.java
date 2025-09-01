package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 组织表
 */
public class Org implements Serializable {


	/**
	 * 流水号
	 */
	private String id;

	/**
	 * 节点语义ID
	 */
	private String cascadeid;

	/**
	 * 组织名称
	 */
	private String name;

	/**
	 * 热键
	 */
	private String hotkey;

	/**
	 * 父节点名称
	 */
	private String parentname;

	/**
	 * 是否叶子节点
	 */
	private Integer isleaf;

	/**
	 * 是否自动展开
	 */
	private Integer isautoexpand;

	/**
	 * 节点图标文件名称
	 */
	private String iconname;

	/**
	 * 当前状态
	 */
	private Integer status;

	/**
	 * 业务对照码
	 */
	private String bizcode;

	/**
	 * 自定义扩展码
	 */
	private String customcode;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 创建人ID
	 */
	private Integer createid;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 父节点流水号
	 */
	private String parentid;

	/**
	 * 分类名称
	 */
	private String typename;

	/**
	 * 分类ID
	 */
	private String typeid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setCascadeid(String cascadeid){
		this.cascadeid = cascadeid;
	}

	public String getCascadeid(){
		return this.cascadeid;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setHotkey(String hotkey){
		this.hotkey = hotkey;
	}

	public String getHotkey(){
		return this.hotkey;
	}

	public void setParentname(String parentname){
		this.parentname = parentname;
	}

	public String getParentname(){
		return this.parentname;
	}

	public void setIsleaf(Integer isleaf){
		this.isleaf = isleaf;
	}

	public Integer getIsleaf(){
		return this.isleaf;
	}

	public void setIsautoexpand(Integer isautoexpand){
		this.isautoexpand = isautoexpand;
	}

	public Integer getIsautoexpand(){
		return this.isautoexpand;
	}

	public void setIconname(String iconname){
		this.iconname = iconname;
	}

	public String getIconname(){
		return this.iconname;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setBizcode(String bizcode){
		this.bizcode = bizcode;
	}

	public String getBizcode(){
		return this.bizcode;
	}

	public void setCustomcode(String customcode){
		this.customcode = customcode;
	}

	public String getCustomcode(){
		return this.customcode;
	}

	public void setCreatetime(Date createtime){
		this.createtime = createtime;
	}

	public Date getCreatetime(){
		return this.createtime;
	}

	public void setCreateid(Integer createid){
		this.createid = createid;
	}

	public Integer getCreateid(){
		return this.createid;
	}

	public void setSortno(Integer sortno){
		this.sortno = sortno;
	}

	public Integer getSortno(){
		return this.sortno;
	}

	public void setParentid(String parentid){
		this.parentid = parentid;
	}

	public String getParentid(){
		return this.parentid;
	}

	public void setTypename(String typename){
		this.typename = typename;
	}

	public String getTypename(){
		return this.typename;
	}

	public void setTypeid(String typeid){
		this.typeid = typeid;
	}

	public String getTypeid(){
		return this.typeid;
	}

	@Override
	public String toString (){
		return "流水号:"+(id == null ? "空" : id)+"，节点语义ID:"+(cascadeid == null ? "空" : cascadeid)+"，组织名称:"+(name == null ? "空" : name)+"，热键:"+(hotkey == null ? "空" : hotkey)+"，父节点名称:"+(parentname == null ? "空" : parentname)+"，是否叶子节点:"+(isleaf == null ? "空" : isleaf)+"，是否自动展开:"+(isautoexpand == null ? "空" : isautoexpand)+"，节点图标文件名称:"+(iconname == null ? "空" : iconname)+"，当前状态:"+(status == null ? "空" : status)+"，业务对照码:"+(bizcode == null ? "空" : bizcode)+"，自定义扩展码:"+(customcode == null ? "空" : customcode)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createid == null ? "空" : createid)+"，排序号:"+(sortno == null ? "空" : sortno)+"，父节点流水号:"+(parentid == null ? "空" : parentid)+"，分类名称:"+(typename == null ? "空" : typename)+"，分类ID:"+(typeid == null ? "空" : typeid);
	}
}
