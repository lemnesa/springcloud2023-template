package com.gec.zhs.entity.query;



/**
 * 模块元素表(需要权限控制的按钮)参数
 */
public class ModuleelementQuery extends BaseParam {


	/**
	 * 流水号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * DOM ID
	 */
	private String domid;

	private String domidFuzzy;

	/**
	 * 名称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 元素附加属性
	 */
	private String attr;

	private String attrFuzzy;

	/**
	 * 元素调用脚本
	 */
	private String script;

	private String scriptFuzzy;

	/**
	 * 元素图标
	 */
	private String icon;

	private String iconFuzzy;

	/**
	 * 元素样式
	 */
	private String class;

	private String classFuzzy;

	/**
	 * 备注
	 */
	private String remark;

	private String remarkFuzzy;

	/**
	 * 排序字段
	 */
	private Integer sort;

	/**
	 * 功能模块Id
	 */
	private String moduleid;

	private String moduleidFuzzy;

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

	public void setDomid(String domid){
		this.domid = domid;
	}

	public String getDomid(){
		return this.domid;
	}

	public void setDomidFuzzy(String domidFuzzy){
		this.domidFuzzy = domidFuzzy;
	}

	public String getDomidFuzzy(){
		return this.domidFuzzy;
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

	public void setAttr(String attr){
		this.attr = attr;
	}

	public String getAttr(){
		return this.attr;
	}

	public void setAttrFuzzy(String attrFuzzy){
		this.attrFuzzy = attrFuzzy;
	}

	public String getAttrFuzzy(){
		return this.attrFuzzy;
	}

	public void setScript(String script){
		this.script = script;
	}

	public String getScript(){
		return this.script;
	}

	public void setScriptFuzzy(String scriptFuzzy){
		this.scriptFuzzy = scriptFuzzy;
	}

	public String getScriptFuzzy(){
		return this.scriptFuzzy;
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

	public void setClass(String class){
		this.class = class;
	}

	public String getClass(){
		return this.class;
	}

	public void setClassFuzzy(String classFuzzy){
		this.classFuzzy = classFuzzy;
	}

	public String getClassFuzzy(){
		return this.classFuzzy;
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

	public void setSort(Integer sort){
		this.sort = sort;
	}

	public Integer getSort(){
		return this.sort;
	}

	public void setModuleid(String moduleid){
		this.moduleid = moduleid;
	}

	public String getModuleid(){
		return this.moduleid;
	}

	public void setModuleidFuzzy(String moduleidFuzzy){
		this.moduleidFuzzy = moduleidFuzzy;
	}

	public String getModuleidFuzzy(){
		return this.moduleidFuzzy;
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
