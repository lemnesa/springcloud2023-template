package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;


/**
 * 功能模块表
 */
public class Module implements Serializable {


	/**
	 * 功能模块流水号
	 */
	private String id;

	/**
	 * 节点语义ID
	 */
	private String cascadeid;

	/**
	 * 功能模块名称
	 */
	private String name;

	/**
	 * 主页面URL
	 */
	private String url;

	/**
	 * 热键
	 */
	private String hotkey;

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
	 * 父节点名称
	 */
	private String parentname;

	/**
	 * 矢量图标
	 */
	private String vector;

	/**
	 * 排序号
	 */
	private Integer sortno;

	/**
	 * 父节点流水号
	 */
	private String parentid;

	/**
	 * 
	 */
	private String code;

	/**
	 * 是否为系统模块
	 */
	private Integer issys;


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

	public void setUrl(String url){
		this.url = url;
	}

	public String getUrl(){
		return this.url;
	}

	public void setHotkey(String hotkey){
		this.hotkey = hotkey;
	}

	public String getHotkey(){
		return this.hotkey;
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

	public void setParentname(String parentname){
		this.parentname = parentname;
	}

	public String getParentname(){
		return this.parentname;
	}

	public void setVector(String vector){
		this.vector = vector;
	}

	public String getVector(){
		return this.vector;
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

	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return this.code;
	}

	public void setIssys(Integer issys){
		this.issys = issys;
	}

	public Integer getIssys(){
		return this.issys;
	}

	@Override
	public String toString (){
		return "功能模块流水号:"+(id == null ? "空" : id)+"，节点语义ID:"+(cascadeid == null ? "空" : cascadeid)+"，功能模块名称:"+(name == null ? "空" : name)+"，主页面URL:"+(url == null ? "空" : url)+"，热键:"+(hotkey == null ? "空" : hotkey)+"，是否叶子节点:"+(isleaf == null ? "空" : isleaf)+"，是否自动展开:"+(isautoexpand == null ? "空" : isautoexpand)+"，节点图标文件名称:"+(iconname == null ? "空" : iconname)+"，当前状态:"+(status == null ? "空" : status)+"，父节点名称:"+(parentname == null ? "空" : parentname)+"，矢量图标:"+(vector == null ? "空" : vector)+"，排序号:"+(sortno == null ? "空" : sortno)+"，父节点流水号:"+(parentid == null ? "空" : parentid)+"，code:"+(code == null ? "空" : code)+"，是否为系统模块:"+(issys == null ? "空" : issys);
	}
}
