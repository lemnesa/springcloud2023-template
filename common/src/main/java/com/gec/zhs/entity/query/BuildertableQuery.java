package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 代码生成器的表信息参数
 */
public class BuildertableQuery extends BaseParam {


	/**
	 * 编号
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 表英文全称
	 */
	private String tablename;

	private String tablenameFuzzy;

	/**
	 * 表描述、中文名称
	 */
	private String comment;

	private String commentFuzzy;

	/**
	 * 子表英文全称
	 */
	private String detailtablename;

	private String detailtablenameFuzzy;

	/**
	 * 子表描述、中文名称
	 */
	private String detailcomment;

	private String detailcommentFuzzy;

	/**
	 * 实体类名称
	 */
	private String classname;

	private String classnameFuzzy;

	/**
	 * 命名空间
	 */
	private String namespace;

	private String namespaceFuzzy;

	/**
	 * 模块标识
	 */
	private String modulecode;

	private String modulecodeFuzzy;

	/**
	 * 模块名称
	 */
	private String modulename;

	private String modulenameFuzzy;

	/**
	 * 代码相对文件夹路径
	 */
	private String folder;

	private String folderFuzzy;

	/**
	 * 其它生成选项
	 */
	private String options;

	private String optionsFuzzy;

	/**
	 * 分类ID
	 */
	private String typeid;

	private String typeidFuzzy;

	/**
	 * 分类名称
	 */
	private String typename;

	private String typenameFuzzy;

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
	 * 修改时间
	 */
	private String updatetime;

	private String updatetimeStart;

	private String updatetimeEnd;

	/**
	 * 修改人ID
	 */
	private String updateuserid;

	private String updateuseridFuzzy;

	/**
	 * 修改人姓名
	 */
	private String updateusername;

	private String updateusernameFuzzy;

	/**
	 * 创建人姓名
	 */
	private String createusername;

	private String createusernameFuzzy;

	/**
	 * 字表外键
	 */
	private String foreignkey;

	private String foreignkeyFuzzy;

	/**
	 * 是否动态加载表头信息
	 */
	private Integer isdynamicheader;

	/**
	 * 主表Id，如果为空，则默认为主表
	 */
	private String parenttableid;

	private String parenttableidFuzzy;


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

	public void setTablename(String tablename){
		this.tablename = tablename;
	}

	public String getTablename(){
		return this.tablename;
	}

	public void setTablenameFuzzy(String tablenameFuzzy){
		this.tablenameFuzzy = tablenameFuzzy;
	}

	public String getTablenameFuzzy(){
		return this.tablenameFuzzy;
	}

	public void setComment(String comment){
		this.comment = comment;
	}

	public String getComment(){
		return this.comment;
	}

	public void setCommentFuzzy(String commentFuzzy){
		this.commentFuzzy = commentFuzzy;
	}

	public String getCommentFuzzy(){
		return this.commentFuzzy;
	}

	public void setDetailtablename(String detailtablename){
		this.detailtablename = detailtablename;
	}

	public String getDetailtablename(){
		return this.detailtablename;
	}

	public void setDetailtablenameFuzzy(String detailtablenameFuzzy){
		this.detailtablenameFuzzy = detailtablenameFuzzy;
	}

	public String getDetailtablenameFuzzy(){
		return this.detailtablenameFuzzy;
	}

	public void setDetailcomment(String detailcomment){
		this.detailcomment = detailcomment;
	}

	public String getDetailcomment(){
		return this.detailcomment;
	}

	public void setDetailcommentFuzzy(String detailcommentFuzzy){
		this.detailcommentFuzzy = detailcommentFuzzy;
	}

	public String getDetailcommentFuzzy(){
		return this.detailcommentFuzzy;
	}

	public void setClassname(String classname){
		this.classname = classname;
	}

	public String getClassname(){
		return this.classname;
	}

	public void setClassnameFuzzy(String classnameFuzzy){
		this.classnameFuzzy = classnameFuzzy;
	}

	public String getClassnameFuzzy(){
		return this.classnameFuzzy;
	}

	public void setNamespace(String namespace){
		this.namespace = namespace;
	}

	public String getNamespace(){
		return this.namespace;
	}

	public void setNamespaceFuzzy(String namespaceFuzzy){
		this.namespaceFuzzy = namespaceFuzzy;
	}

	public String getNamespaceFuzzy(){
		return this.namespaceFuzzy;
	}

	public void setModulecode(String modulecode){
		this.modulecode = modulecode;
	}

	public String getModulecode(){
		return this.modulecode;
	}

	public void setModulecodeFuzzy(String modulecodeFuzzy){
		this.modulecodeFuzzy = modulecodeFuzzy;
	}

	public String getModulecodeFuzzy(){
		return this.modulecodeFuzzy;
	}

	public void setModulename(String modulename){
		this.modulename = modulename;
	}

	public String getModulename(){
		return this.modulename;
	}

	public void setModulenameFuzzy(String modulenameFuzzy){
		this.modulenameFuzzy = modulenameFuzzy;
	}

	public String getModulenameFuzzy(){
		return this.modulenameFuzzy;
	}

	public void setFolder(String folder){
		this.folder = folder;
	}

	public String getFolder(){
		return this.folder;
	}

	public void setFolderFuzzy(String folderFuzzy){
		this.folderFuzzy = folderFuzzy;
	}

	public String getFolderFuzzy(){
		return this.folderFuzzy;
	}

	public void setOptions(String options){
		this.options = options;
	}

	public String getOptions(){
		return this.options;
	}

	public void setOptionsFuzzy(String optionsFuzzy){
		this.optionsFuzzy = optionsFuzzy;
	}

	public String getOptionsFuzzy(){
		return this.optionsFuzzy;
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

	public void setForeignkey(String foreignkey){
		this.foreignkey = foreignkey;
	}

	public String getForeignkey(){
		return this.foreignkey;
	}

	public void setForeignkeyFuzzy(String foreignkeyFuzzy){
		this.foreignkeyFuzzy = foreignkeyFuzzy;
	}

	public String getForeignkeyFuzzy(){
		return this.foreignkeyFuzzy;
	}

	public void setIsdynamicheader(Integer isdynamicheader){
		this.isdynamicheader = isdynamicheader;
	}

	public Integer getIsdynamicheader(){
		return this.isdynamicheader;
	}

	public void setParenttableid(String parenttableid){
		this.parenttableid = parenttableid;
	}

	public String getParenttableid(){
		return this.parenttableid;
	}

	public void setParenttableidFuzzy(String parenttableidFuzzy){
		this.parenttableidFuzzy = parenttableidFuzzy;
	}

	public String getParenttableidFuzzy(){
		return this.parenttableidFuzzy;
	}

}
