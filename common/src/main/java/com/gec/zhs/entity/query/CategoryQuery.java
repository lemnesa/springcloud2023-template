package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 分类表，也可用作数据字典。表示一个全集，比如：男、女、未知。关联的分类类型表示按什么进行的分类，如：按照性别对人类对象集参数
 */
public class CategoryQuery extends BaseParam {


	/**
	 * 
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 分类名称或描述
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 分类标识
	 */
	private String dtcode;

	private String dtcodeFuzzy;

	/**
	 * 通常与分类标识一致，但万一有不一样的情况呢？
	 */
	private String dtvalue;

	private String dtvalueFuzzy;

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

	private String descriptionFuzzy;

	/**
	 * 
	 */
	private String typeid;

	private String typeidFuzzy;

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

	public void setDtcode(String dtcode){
		this.dtcode = dtcode;
	}

	public String getDtcode(){
		return this.dtcode;
	}

	public void setDtcodeFuzzy(String dtcodeFuzzy){
		this.dtcodeFuzzy = dtcodeFuzzy;
	}

	public String getDtcodeFuzzy(){
		return this.dtcodeFuzzy;
	}

	public void setDtvalue(String dtvalue){
		this.dtvalue = dtvalue;
	}

	public String getDtvalue(){
		return this.dtvalue;
	}

	public void setDtvalueFuzzy(String dtvalueFuzzy){
		this.dtvalueFuzzy = dtvalueFuzzy;
	}

	public String getDtvalueFuzzy(){
		return this.dtvalueFuzzy;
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

	public void setDescriptionFuzzy(String descriptionFuzzy){
		this.descriptionFuzzy = descriptionFuzzy;
	}

	public String getDescriptionFuzzy(){
		return this.descriptionFuzzy;
	}

	public void setTypeid(String typeid){
		this.typeid = typeid;
	}

	public String getTypeid(){
		return this.typeid;
	}

	public void setTypeidFuzzy(String typeidFuzzy){
		this.typeidFuzzy = typeidFuzzy;
	}

	public String getTypeidFuzzy(){
		return this.typeidFuzzy;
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
