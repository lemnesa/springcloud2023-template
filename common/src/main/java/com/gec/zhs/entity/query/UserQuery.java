package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 用户基本信息表参数
 */
public class UserQuery extends BaseParam {


	/**
	 * 流水号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 用户登录帐号
	 */
	private String account;

	private String accountFuzzy;

	/**
	 * 密码
	 */
	private String password;

	private String passwordFuzzy;

	/**
	 * 用户姓名
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 性别
	 */
	private Integer sex;

	/**
	 * 用户状态
	 */
	private Integer status;

	/**
	 * 业务对照码
	 */
	private String bizcode;

	private String bizcodeFuzzy;

	/**
	 * 经办时间
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

	/**
	 * 创建人
	 */
	private String createid;

	private String createidFuzzy;

	/**
	 * 分类名称
	 */
	private String typename;

	private String typenameFuzzy;

	/**
	 * 分类ID
	 */
	private String typeid;

	private String typeidFuzzy;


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

	public void setAccount(String account){
		this.account = account;
	}

	public String getAccount(){
		return this.account;
	}

	public void setAccountFuzzy(String accountFuzzy){
		this.accountFuzzy = accountFuzzy;
	}

	public String getAccountFuzzy(){
		return this.accountFuzzy;
	}

	public void setPassword(String password){
		this.password = password;
	}

	public String getPassword(){
		return this.password;
	}

	public void setPasswordFuzzy(String passwordFuzzy){
		this.passwordFuzzy = passwordFuzzy;
	}

	public String getPasswordFuzzy(){
		return this.passwordFuzzy;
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

	public void setSex(Integer sex){
		this.sex = sex;
	}

	public Integer getSex(){
		return this.sex;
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

	public void setBizcodeFuzzy(String bizcodeFuzzy){
		this.bizcodeFuzzy = bizcodeFuzzy;
	}

	public String getBizcodeFuzzy(){
		return this.bizcodeFuzzy;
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

	public void setCreateid(String createid){
		this.createid = createid;
	}

	public String getCreateid(){
		return this.createid;
	}

	public void setCreateidFuzzy(String createidFuzzy){
		this.createidFuzzy = createidFuzzy;
	}

	public String getCreateidFuzzy(){
		return this.createidFuzzy;
	}

	public void setTypename(String typename){
		this.typename = typename;
	}

	public String getTypename(){
		return this.typename;
	}

	public void setTypenameFuzzy(String typenameFuzzy){
		this.typenameFuzzy = typenameFuzzy;
	}

	public String getTypenameFuzzy(){
		return this.typenameFuzzy;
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

}
