package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 代码生成器的表信息
 */
@Data
public class Buildertable implements Serializable {


	/**
	 * 编号
	 */
	private String id;

	/**
	 * 表英文全称
	 */
	private String tablename;

	/**
	 * 表描述、中文名称
	 */
	private String comment;

	/**
	 * 子表英文全称
	 */
	private String detailtablename;

	/**
	 * 子表描述、中文名称
	 */
	private String detailcomment;

	/**
	 * 实体类名称
	 */
	private String classname;

	/**
	 * 命名空间
	 */
	private String namespace;

	/**
	 * 模块标识
	 */
	private String modulecode;

	/**
	 * 模块名称
	 */
	private String modulename;

	/**
	 * 代码相对文件夹路径
	 */
	private String folder;

	/**
	 * 其它生成选项
	 */
	private String options;

	/**
	 * 分类ID
	 */
	private String typeid;

	/**
	 * 分类名称
	 */
	private String typename;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 创建人ID
	 */
	private String createuserid;

	/**
	 * 修改时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updatetime;

	/**
	 * 修改人ID
	 */
	private String updateuserid;

	/**
	 * 修改人姓名
	 */
	private String updateusername;

	/**
	 * 创建人姓名
	 */
	private String createusername;

	/**
	 * 字表外键
	 */
	private String foreignkey;

	/**
	 * 是否动态加载表头信息
	 */
	private Integer isdynamicheader;

	/**
	 * 主表Id，如果为空，则默认为主表
	 */
	private String parenttableid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setTablename(String tablename){
		this.tablename = tablename;
	}

	public String getTablename(){
		return this.tablename;
	}

	public void setComment(String comment){
		this.comment = comment;
	}

	public String getComment(){
		return this.comment;
	}

	public void setDetailtablename(String detailtablename){
		this.detailtablename = detailtablename;
	}

	public String getDetailtablename(){
		return this.detailtablename;
	}

	public void setDetailcomment(String detailcomment){
		this.detailcomment = detailcomment;
	}

	public String getDetailcomment(){
		return this.detailcomment;
	}

	public void setClassname(String classname){
		this.classname = classname;
	}

	public String getClassname(){
		return this.classname;
	}

	public void setNamespace(String namespace){
		this.namespace = namespace;
	}

	public String getNamespace(){
		return this.namespace;
	}

	public void setModulecode(String modulecode){
		this.modulecode = modulecode;
	}

	public String getModulecode(){
		return this.modulecode;
	}

	public void setModulename(String modulename){
		this.modulename = modulename;
	}

	public String getModulename(){
		return this.modulename;
	}

	public void setFolder(String folder){
		this.folder = folder;
	}

	public String getFolder(){
		return this.folder;
	}

	public void setOptions(String options){
		this.options = options;
	}

	public String getOptions(){
		return this.options;
	}

	public void setTypeid(String typeid){
		this.typeid = typeid;
	}

	public String getTypeid(){
		return this.typeid;
	}

	public void setTypename(String typename){
		this.typename = typename;
	}

	public String getTypename(){
		return this.typename;
	}

	public void setCreatetime(Date createtime){
		this.createtime = createtime;
	}

	public Date getCreatetime(){
		return this.createtime;
	}

	public void setCreateuserid(String createuserid){
		this.createuserid = createuserid;
	}

	public String getCreateuserid(){
		return this.createuserid;
	}

	public void setUpdatetime(Date updatetime){
		this.updatetime = updatetime;
	}

	public Date getUpdatetime(){
		return this.updatetime;
	}

	public void setUpdateuserid(String updateuserid){
		this.updateuserid = updateuserid;
	}

	public String getUpdateuserid(){
		return this.updateuserid;
	}

	public void setUpdateusername(String updateusername){
		this.updateusername = updateusername;
	}

	public String getUpdateusername(){
		return this.updateusername;
	}

	public void setCreateusername(String createusername){
		this.createusername = createusername;
	}

	public String getCreateusername(){
		return this.createusername;
	}

	public void setForeignkey(String foreignkey){
		this.foreignkey = foreignkey;
	}

	public String getForeignkey(){
		return this.foreignkey;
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

	@Override
	public String toString (){
		return "编号:"+(id == null ? "空" : id)+"，表英文全称:"+(tablename == null ? "空" : tablename)+"，表描述、中文名称:"+(comment == null ? "空" : comment)+"，子表英文全称:"+(detailtablename == null ? "空" : detailtablename)+"，子表描述、中文名称:"+(detailcomment == null ? "空" : detailcomment)+"，实体类名称:"+(classname == null ? "空" : classname)+"，命名空间:"+(namespace == null ? "空" : namespace)+"，模块标识:"+(modulecode == null ? "空" : modulecode)+"，模块名称:"+(modulename == null ? "空" : modulename)+"，代码相对文件夹路径:"+(folder == null ? "空" : folder)+"，其它生成选项:"+(options == null ? "空" : options)+"，分类ID:"+(typeid == null ? "空" : typeid)+"，分类名称:"+(typename == null ? "空" : typename)+"，创建时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建人ID:"+(createuserid == null ? "空" : createuserid)+"，修改时间:"+(updatetime == null ? "空" : DateUtil.format(updatetime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，修改人ID:"+(updateuserid == null ? "空" : updateuserid)+"，修改人姓名:"+(updateusername == null ? "空" : updateusername)+"，创建人姓名:"+(createusername == null ? "空" : createusername)+"，字表外键:"+(foreignkey == null ? "空" : foreignkey)+"，是否动态加载表头信息:"+(isdynamicheader == null ? "空" : isdynamicheader)+"，主表Id，如果为空，则默认为主表:"+(parenttableid == null ? "空" : parenttableid);
	}
}
