package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 组织表参数
 */
public class OrgQuery extends BaseParam {


	/**
	 * 流水号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 节点语义ID
	 */
	private String cascadeid;

	private String cascadeidFuzzy;

	/**
	 * 组织名称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 热键
	 */
	private String hotkey;

	private String hotkeyFuzzy;

	/**
	 * 父节点名称
	 */
	private String parentname;

	private String parentnameFuzzy;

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

	private String iconnameFuzzy;

	/**
	 * 当前状态
	 */
	private Integer status;

	/**
	 * 业务对照码
	 */
	private String bizcode;

	private String bizcodeFuzzy;

	/**
	 * 自定义扩展码
	 */
	private String customcode;

	private String customcodeFuzzy;

	/**
	 * 创建时间
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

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

	private String parentidFuzzy;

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

	public void setCascadeid(String cascadeid){
		this.cascadeid = cascadeid;
	}

	public String getCascadeid(){
		return this.cascadeid;
	}

	public void setCascadeidFuzzy(String cascadeidFuzzy){
		this.cascadeidFuzzy = cascadeidFuzzy;
	}

	public String getCascadeidFuzzy(){
		return this.cascadeidFuzzy;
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

	public void setHotkey(String hotkey){
		this.hotkey = hotkey;
	}

	public String getHotkey(){
		return this.hotkey;
	}

	public void setHotkeyFuzzy(String hotkeyFuzzy){
		this.hotkeyFuzzy = hotkeyFuzzy;
	}

	public String getHotkeyFuzzy(){
		return this.hotkeyFuzzy;
	}

	public void setParentname(String parentname){
		this.parentname = parentname;
	}

	public String getParentname(){
		return this.parentname;
	}

	public void setParentnameFuzzy(String parentnameFuzzy){
		this.parentnameFuzzy = parentnameFuzzy;
	}

	public String getParentnameFuzzy(){
		return this.parentnameFuzzy;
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

	public void setIconnameFuzzy(String iconnameFuzzy){
		this.iconnameFuzzy = iconnameFuzzy;
	}

	public String getIconnameFuzzy(){
		return this.iconnameFuzzy;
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

	public void setCustomcode(String customcode){
		this.customcode = customcode;
	}

	public String getCustomcode(){
		return this.customcode;
	}

	public void setCustomcodeFuzzy(String customcodeFuzzy){
		this.customcodeFuzzy = customcodeFuzzy;
	}

	public String getCustomcodeFuzzy(){
		return this.customcodeFuzzy;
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

	public void setParentidFuzzy(String parentidFuzzy){
		this.parentidFuzzy = parentidFuzzy;
	}

	public String getParentidFuzzy(){
		return this.parentidFuzzy;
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
