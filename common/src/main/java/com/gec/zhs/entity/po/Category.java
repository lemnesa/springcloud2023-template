package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 分类表，也可用作数据字典。表示一个全集，比如：男、女、未知。关联的分类类型表示按什么进行的分类，如：按照性别对人类对象集
 */
public class Category implements Serializable {


	/**
	 * 
	 */
	private String id;

	/**
	 * 分类名称或描述
	 */
	private String name;

	/**
	 * 分类标识
	 */
	private String dtcode;

	/**
	 * 通常与分类标识一致，但万一有不一样的情况呢？
	 */
	private String dtvalue;

	/**
	 * 
	 */
	private Integer enable;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 
	 */
	private String description;

	/**
	 * 
	 */
	private String typeid;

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

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setDtcode(String dtcode){
		this.dtcode = dtcode;
	}

	public String getDtcode(){
		return this.dtcode;
	}

	public void setDtvalue(String dtvalue){
		this.dtvalue = dtvalue;
	}

	public String getDtvalue(){
		return this.dtvalue;
	}

	public void setEnable(Integer enable){
		this.enable = enable;
	}

	public Integer getEnable(){
		return this.enable;
	}

	public void setSortno(Integer sortno){
		this.sortno = sortno;
	}

	public Integer getSortno(){
		return this.sortno;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return this.description;
	}

	public void setTypeid(String typeid){
		this.typeid = typeid;
	}

	public String getTypeid(){
		return this.typeid;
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
		return "id:"+(id == null ? "空" : id)+"，分类名称或描述:"+(name == null ? "空" : name)+"，分类标识:"+(dtcode == null ? "空" : dtcode)+"，通常与分类标识一致，但万一有不一样的情况呢？:"+(dtvalue == null ? "空" : dtvalue)+"，enable:"+(enable == null ? "空" : enable)+"，排序号:"+(sortno == null ? "空" : sortno)+"，description:"+(description == null ? "空" : description)+"，typeid:"+(typeid == null ? "空" : typeid)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，创建人:"+(createusername == null ? "空" : createusername)+"，最后更新时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新人ID:"+(updateuserid == null ? "空" : updateuserid)+"，最后更新人:"+(updateusername == null ? "空" : updateusername);
	}
}
