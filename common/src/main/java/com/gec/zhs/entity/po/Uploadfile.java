package com.gec.zhs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.gec.zhs.entity.enums.DateTimePatternEnum;
import com.gec.zhs.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 文件
 */
public class Uploadfile implements Serializable {


	/**
	 * Id
	 */
	private String id;

	/**
	 * 文件名称
	 */
	private String filename;

	/**
	 * 文件路径
	 */
	private String filepath;

	/**
	 * 描述
	 */
	private String description;

	/**
	 * 文件类型
	 */
	private String filetype;

	/**
	 * 文件大小
	 */
	private Integer filesize;

	/**
	 * 扩展名称
	 */
	private String extension;

	/**
	 * 是否可用
	 */
	private Integer enable;

	/**
	 * 排序
	 */
	private Integer sortcode;

	/**
	 * 删除标识
	 */
	private Integer deletemark;

	/**
	 * 上传人
	 */
	private String createuserid;

	/**
	 * 上传人姓名
	 */
	private String createusername;

	/**
	 * 上传时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createtime;

	/**
	 * 缩略图
	 */
	private String thumbnail;

	/**
	 * 所属应用
	 */
	private String belongapp;

	/**
	 * 所属应用ID
	 */
	private String belongappid;


	public void setId(String id){
		this.id = id;
	}

	public String getId(){
		return this.id;
	}

	public void setFilename(String filename){
		this.filename = filename;
	}

	public String getFilename(){
		return this.filename;
	}

	public void setFilepath(String filepath){
		this.filepath = filepath;
	}

	public String getFilepath(){
		return this.filepath;
	}

	public void setDescription(String description){
		this.description = description;
	}

	public String getDescription(){
		return this.description;
	}

	public void setFiletype(String filetype){
		this.filetype = filetype;
	}

	public String getFiletype(){
		return this.filetype;
	}

	public void setFilesize(Integer filesize){
		this.filesize = filesize;
	}

	public Integer getFilesize(){
		return this.filesize;
	}

	public void setExtension(String extension){
		this.extension = extension;
	}

	public String getExtension(){
		return this.extension;
	}

	public void setEnable(Integer enable){
		this.enable = enable;
	}

	public Integer getEnable(){
		return this.enable;
	}

	public void setSortcode(Integer sortcode){
		this.sortcode = sortcode;
	}

	public Integer getSortcode(){
		return this.sortcode;
	}

	public void setDeletemark(Integer deletemark){
		this.deletemark = deletemark;
	}

	public Integer getDeletemark(){
		return this.deletemark;
	}

	public void setCreateuserid(String createuserid){
		this.createuserid = createuserid;
	}

	public String getCreateuserid(){
		return this.createuserid;
	}

	public void setCreateusername(String createusername){
		this.createusername = createusername;
	}

	public String getCreateusername(){
		return this.createusername;
	}

	public void setCreatetime(Date createtime){
		this.createtime = createtime;
	}

	public Date getCreatetime(){
		return this.createtime;
	}

	public void setThumbnail(String thumbnail){
		this.thumbnail = thumbnail;
	}

	public String getThumbnail(){
		return this.thumbnail;
	}

	public void setBelongapp(String belongapp){
		this.belongapp = belongapp;
	}

	public String getBelongapp(){
		return this.belongapp;
	}

	public void setBelongappid(String belongappid){
		this.belongappid = belongappid;
	}

	public String getBelongappid(){
		return this.belongappid;
	}

	@Override
	public String toString (){
		return "Id:"+(id == null ? "空" : id)+"，文件名称:"+(filename == null ? "空" : filename)+"，文件路径:"+(filepath == null ? "空" : filepath)+"，描述:"+(description == null ? "空" : description)+"，文件类型:"+(filetype == null ? "空" : filetype)+"，文件大小:"+(filesize == null ? "空" : filesize)+"，扩展名称:"+(extension == null ? "空" : extension)+"，是否可用:"+(enable == null ? "空" : enable)+"，排序:"+(sortcode == null ? "空" : sortcode)+"，删除标识:"+(deletemark == null ? "空" : deletemark)+"，上传人:"+(createuserid == null ? "空" : createuserid)+"，上传人姓名:"+(createusername == null ? "空" : createusername)+"，上传时间:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，缩略图:"+(thumbnail == null ? "空" : thumbnail)+"，所属应用:"+(belongapp == null ? "空" : belongapp)+"，所属应用ID:"+(belongappid == null ? "空" : belongappid);
	}
}
