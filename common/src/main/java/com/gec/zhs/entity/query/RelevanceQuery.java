package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 多对多关系集中映射参数
 */
public class RelevanceQuery extends BaseParam {


	/**
	 * 流水号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 描述
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 映射标识
	 */
	private String key;

	private String keyFuzzy;

	/**
	 * 状态
	 */
	private Integer status;

	/**
	 * 授权时间
	 */
	private String operatetime;

	private String operatetimeStart;

	private String operatetimeEnd;

	/**
	 * 授权人
	 */
	private String operatorid;

	private String operatoridFuzzy;

	/**
	 * 第一个表主键ID
	 */
	private String firstid;

	private String firstidFuzzy;

	/**
	 * 第二个表主键ID
	 */
	private String secondid;

	private String secondidFuzzy;

	/**
	 * 第三个表主键ID
	 */
	private String thirdid;

	private String thirdidFuzzy;

	/**
	 * 扩展信息
	 */
	private String extendinfo;

	private String extendinfoFuzzy;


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

	public void setKey(String key){
		this.key = key;
	}

	public String getKey(){
		return this.key;
	}

	public void setKeyFuzzy(String keyFuzzy){
		this.keyFuzzy = keyFuzzy;
	}

	public String getKeyFuzzy(){
		return this.keyFuzzy;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setOperatetime(String operatetime){
		this.operatetime = operatetime;
	}

	public String getOperatetime(){
		return this.operatetime;
	}

	public void setOperatetimeStart(String operatetimeStart){
		this.operatetimeStart = operatetimeStart;
	}

	public String getOperatetimeStart(){
		return this.operatetimeStart;
	}
	public void setOperatetimeEnd(String operatetimeEnd){
		this.operatetimeEnd = operatetimeEnd;
	}

	public String getOperatetimeEnd(){
		return this.operatetimeEnd;
	}

	public void setOperatorid(String operatorid){
		this.operatorid = operatorid;
	}

	public String getOperatorid(){
		return this.operatorid;
	}

	public void setOperatoridFuzzy(String operatoridFuzzy){
		this.operatoridFuzzy = operatoridFuzzy;
	}

	public String getOperatoridFuzzy(){
		return this.operatoridFuzzy;
	}

	public void setFirstid(String firstid){
		this.firstid = firstid;
	}

	public String getFirstid(){
		return this.firstid;
	}

	public void setFirstidFuzzy(String firstidFuzzy){
		this.firstidFuzzy = firstidFuzzy;
	}

	public String getFirstidFuzzy(){
		return this.firstidFuzzy;
	}

	public void setSecondid(String secondid){
		this.secondid = secondid;
	}

	public String getSecondid(){
		return this.secondid;
	}

	public void setSecondidFuzzy(String secondidFuzzy){
		this.secondidFuzzy = secondidFuzzy;
	}

	public String getSecondidFuzzy(){
		return this.secondidFuzzy;
	}

	public void setThirdid(String thirdid){
		this.thirdid = thirdid;
	}

	public String getThirdid(){
		return this.thirdid;
	}

	public void setThirdidFuzzy(String thirdidFuzzy){
		this.thirdidFuzzy = thirdidFuzzy;
	}

	public String getThirdidFuzzy(){
		return this.thirdidFuzzy;
	}

	public void setExtendinfo(String extendinfo){
		this.extendinfo = extendinfo;
	}

	public String getExtendinfo(){
		return this.extendinfo;
	}

	public void setExtendinfoFuzzy(String extendinfoFuzzy){
		this.extendinfoFuzzy = extendinfoFuzzy;
	}

	public String getExtendinfoFuzzy(){
		return this.extendinfoFuzzy;
	}

}
