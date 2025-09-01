package com.gec.zhs.entity.query;

import java.util.Date;


/**
 * 文件参数
 */
public class UploadfileQuery extends BaseParam {


	/**
	 * Id
	 */
	private String id;

	private String idFuzzy;

	/**
	 * 文件名称
	 */
	private String filename;

	private String filenameFuzzy;

	/**
	 * 文件路径
	 */
	private String filepath;

	private String filepathFuzzy;

	/**
	 * 描述
	 */
	private String description;

	private String descriptionFuzzy;

	/**
	 * 文件类型
	 */
	private String filetype;

	private String filetypeFuzzy;

	/**
	 * 文件大小
	 */
	private Integer filesize;

	/**
	 * 扩展名称
	 */
	private String extension;

	private String extensionFuzzy;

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

	private String createuseridFuzzy;

	/**
	 * 上传人姓名
	 */
	private String createusername;

	private String createusernameFuzzy;

	/**
	 * 上传时间
	 */
	private String createtime;

	private String createtimeStart;

	private String createtimeEnd;

	/**
	 * 缩略图
	 */
	private String thumbnail;

	private String thumbnailFuzzy;

	/**
	 * 所属应用
	 */
	private String belongapp;

	private String belongappFuzzy;

	/**
	 * 所属应用ID
	 */
	private String belongappid;

	private String belongappidFuzzy;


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

	public void setFilename(String filename){
		this.filename = filename;
	}

	public String getFilename(){
		return this.filename;
	}

	public void setFilenameFuzzy(String filenameFuzzy){
		this.filenameFuzzy = filenameFuzzy;
	}

	public String getFilenameFuzzy(){
		return this.filenameFuzzy;
	}

	public void setFilepath(String filepath){
		this.filepath = filepath;
	}

	public String getFilepath(){
		return this.filepath;
	}

	public void setFilepathFuzzy(String filepathFuzzy){
		this.filepathFuzzy = filepathFuzzy;
	}

	public String getFilepathFuzzy(){
		return this.filepathFuzzy;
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

	public void setFiletype(String filetype){
		this.filetype = filetype;
	}

	public String getFiletype(){
		return this.filetype;
	}

	public void setFiletypeFuzzy(String filetypeFuzzy){
		this.filetypeFuzzy = filetypeFuzzy;
	}

	public String getFiletypeFuzzy(){
		return this.filetypeFuzzy;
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

	public void setExtensionFuzzy(String extensionFuzzy){
		this.extensionFuzzy = extensionFuzzy;
	}

	public String getExtensionFuzzy(){
		return this.extensionFuzzy;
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

	public void setCreateuseridFuzzy(String createuseridFuzzy){
		this.createuseridFuzzy = createuseridFuzzy;
	}

	public String getCreateuseridFuzzy(){
		return this.createuseridFuzzy;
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

	public void setThumbnail(String thumbnail){
		this.thumbnail = thumbnail;
	}

	public String getThumbnail(){
		return this.thumbnail;
	}

	public void setThumbnailFuzzy(String thumbnailFuzzy){
		this.thumbnailFuzzy = thumbnailFuzzy;
	}

	public String getThumbnailFuzzy(){
		return this.thumbnailFuzzy;
	}

	public void setBelongapp(String belongapp){
		this.belongapp = belongapp;
	}

	public String getBelongapp(){
		return this.belongapp;
	}

	public void setBelongappFuzzy(String belongappFuzzy){
		this.belongappFuzzy = belongappFuzzy;
	}

	public String getBelongappFuzzy(){
		return this.belongappFuzzy;
	}

	public void setBelongappid(String belongappid){
		this.belongappid = belongappid;
	}

	public String getBelongappid(){
		return this.belongappid;
	}

	public void setBelongappidFuzzy(String belongappidFuzzy){
		this.belongappidFuzzy = belongappidFuzzy;
	}

	public String getBelongappidFuzzy(){
		return this.belongappidFuzzy;
	}

}
