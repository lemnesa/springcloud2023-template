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
 * 应用
 */
@Data
public class Application implements Serializable {


	/**
	 * AppId
	 */
	private String appid;

	/**
	 * 应用名称
	 */
	private String appname;

	/**
	 * 应用密钥
	 */
	private String appsecret;

	/**
	 * 应用描述
	 */
	private String description;

	/**
	 * 应用图标
	 */
	private String icon;

	/**
	 * 是否可用
	 */
	private Integer disable;

	/**
	 * 创建日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date createtime;

	/**
	 * 创建人
	 */
	private String createuser;



	@Override
	public String toString (){
		return "AppId:"+(appid == null ? "空" : appid)+"，应用名称:"+(appname == null ? "空" : appname)+"，应用密钥:"+(appsecret == null ? "空" : appsecret)+"，应用描述:"+(description == null ? "空" : description)+"，应用图标:"+(icon == null ? "空" : icon)+"，是否可用:"+(disable == null ? "空" : disable)+"，创建日期:"+(createtime == null ? "空" : DateUtil.format(createtime, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，创建人:"+(createuser == null ? "空" : createuser);
	}
}
