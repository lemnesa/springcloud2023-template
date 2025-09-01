package com.gec.zhs.entity.query;



/**
 * 功能模块表参数
 */
public class ModuleQuery extends BaseParam {


	/**
	 * 功能模块流水号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 节点语义ID
	 */
	private String cascadeid;

	private String cascadeidFuzzy;

	/**
	 * 功能模块名称
	 */
	private String name;

	private String nameFuzzy;

	/**
	 * 主页面URL
	 */
	private String url;

	private String urlFuzzy;

	/**
	 * 热键
	 */
	private String hotkey;

	private String hotkeyFuzzy;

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
	 * 父节点名称
	 */
	private String parentname;

	private String parentnameFuzzy;

	/**
	 * 矢量图标
	 */
	private String vector;

	private String vectorFuzzy;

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
	 * 
	 */
	private String code;

	private String codeFuzzy;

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

	public void setUrl(String url){
		this.url = url;
	}

	public String getUrl(){
		return this.url;
	}

	public void setUrlFuzzy(String urlFuzzy){
		this.urlFuzzy = urlFuzzy;
	}

	public String getUrlFuzzy(){
		return this.urlFuzzy;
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

	public void setVector(String vector){
		this.vector = vector;
	}

	public String getVector(){
		return this.vector;
	}

	public void setVectorFuzzy(String vectorFuzzy){
		this.vectorFuzzy = vectorFuzzy;
	}

	public String getVectorFuzzy(){
		return this.vectorFuzzy;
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

	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return this.code;
	}

	public void setCodeFuzzy(String codeFuzzy){
		this.codeFuzzy = codeFuzzy;
	}

	public String getCodeFuzzy(){
		return this.codeFuzzy;
	}

	public void setIssys(Integer issys){
		this.issys = issys;
	}

	public Integer getIssys(){
		return this.issys;
	}

}
