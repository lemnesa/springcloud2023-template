package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;


/**
 * 模块元素表(需要权限控制的按钮)
 */
public class Moduleelement implements Serializable {


	/**
	 * 流水号
	 */
	private String id;

	/**
	 * DOM ID
	 */
	private String domid;

	/**
	 * 名称
	 */
	private String name;

	/**
	 * 元素附加属性
	 */
	private String attr;

	/**
	 * 元素调用脚本
	 */
	private String script;

	/**
	 * 元素图标
	 */
	private String icon;

	/**
	 * 元素样式
	 */
	private String class;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 排序字段
	 */
	private Integer sort;

	/**
	 * 功能模块Id
	 */
	private String moduleid;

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

	public void setDomid(String domid){
		this.domid = domid;
	}

	public String getDomid(){
		return this.domid;
	}

	public void setName(String name){
		this.name = name;
	}

	public String getName(){
		return this.name;
	}

	public void setAttr(String attr){
		this.attr = attr;
	}

	public String getAttr(){
		return this.attr;
	}

	public void setScript(String script){
		this.script = script;
	}

	public String getScript(){
		return this.script;
	}

	public void setIcon(String icon){
		this.icon = icon;
	}

	public String getIcon(){
		return this.icon;
	}

	public void setClass(String class){
		this.class = class;
	}

	public String getClass(){
		return this.class;
	}

	public void setRemark(String remark){
		this.remark = remark;
	}

	public String getRemark(){
		return this.remark;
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
		return "流水号:"+(id == null ? "空" : id)+"，DOM ID:"+(domid == null ? "空" : domid)+"，名称:"+(name == null ? "空" : name)+"，元素附加属性:"+(attr == null ? "空" : attr)+"，元素调用脚本:"+(script == null ? "空" : script)+"，元素图标:"+(icon == null ? "空" : icon)+"，元素样式:"+(class == null ? "空" : class)+"，备注:"+(remark == null ? "空" : remark)+"，排序字段:"+(sort == null ? "空" : sort)+"，功能模块Id:"+(moduleid == null ? "空" : moduleid)+"，分类名称:"+(typename == null ? "空" : typename)+"，分类ID:"+(typeid == null ? "空" : typeid);
	}
}
