package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 应用参数
 */
public class ApplicationQuery extends BaseParam {


	/**
	 * AppId
	 */
	private String appid;

	private String appidFuzzy;

	/**
	 * 应用名称
	 */
	private String appname;

	private String appnameFuzzy;

	/**
	 * 应用密钥
	 */
	private String appsecret;

	private String appsecretFuzzy;

	/**
	 * 应用描述
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 应用图标
	 */
	private String icon;

	private String iconFuzzy;

	/**
	 * 是否可用
	 */
	private Integer disable;

	/**
	 * 创建日期
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

	/**
	 * 创建人
	 */
	private String createuser;

	private String createuserFuzzy;


	public void setAppid(String appid){
		this.appid = appid;
	}

	public String getAppid(){
		return this.appid;
	}

	public void setAppidFuzzy(String appidFuzzy){
		this.appidFuzzy = appidFuzzy;
	}

	public String getAppidFuzzy(){
		return this.appidFuzzy;
	}

	public void setAppname(String appname){
		this.appname = appname;
	}

	public String getAppname(){
		return this.appname;
	}

	public void setAppnameFuzzy(String appnameFuzzy){
		this.appnameFuzzy = appnameFuzzy;
	}

	public String getAppnameFuzzy(){
		return this.appnameFuzzy;
	}

	public void setAppsecret(String appsecret){
		this.appsecret = appsecret;
	}

	public String getAppsecret(){
		return this.appsecret;
	}

	public void setAppsecretFuzzy(String appsecretFuzzy){
		this.appsecretFuzzy = appsecretFuzzy;
	}

	public String getAppsecretFuzzy(){
		return this.appsecretFuzzy;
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

	public void setIcon(String icon){
		this.icon = icon;
	}

	public String getIcon(){
		return this.icon;
	}

	public void setIconFuzzy(String iconFuzzy){
		this.iconFuzzy = iconFuzzy;
	}

	public String getIconFuzzy(){
		return this.iconFuzzy;
	}

	public void setDisable(Integer disable){
		this.disable = disable;
	}

	public Integer getDisable(){
		return this.disable;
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

	public void setCreateuser(String createuser){
		this.createuser = createuser;
	}

	public String getCreateuser(){
		return this.createuser;
	}

	public void setCreateuserFuzzy(String createuserFuzzy){
		this.createuserFuzzy = createuserFuzzy;
	}

	public String getCreateuserFuzzy(){
		return this.createuserFuzzy;
	}

}
