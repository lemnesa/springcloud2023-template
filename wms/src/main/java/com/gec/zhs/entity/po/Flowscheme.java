package com.gec.zhs.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 工作流模板信息表
 * @TableName flowscheme
 */
@TableName(value ="flowscheme")
@Data
public class Flowscheme implements Serializable {
    /**
     * 主键Id
     */
    @TableId
    private String id;

    /**
     * 流程编号
     */
    private String schemecode;

    /**
     * 流程名称
     */
    private String schemename;

    /**
     * 流程分类
     */
    private String schemetype;

    /**
     * 流程内容版本
     */
    private String schemeversion;

    /**
     * 流程模板使用者
     */
    private String schemecanuser;

    /**
     * 流程内容
     */
    private String schemecontent;

    /**
     * 表单ID
     */
    private String frmid;

    /**
     * 表单类型
     */
    private Integer frmtype;

    /**
     * 模板权限类型：0完全公开,1指定部门/人员
     */
    private Integer authorizetype;

    /**
     * 排序码
     */
    private Integer sortcode;

    /**
     * 删除标记
     */
    private Integer deletemark;

    /**
     * 有效
     */
    private Integer disabled;

    /**
     * 备注
     */
    private String description;

    /**
     * 创建时间
     */
    private Date createdate;

    /**
     * 创建用户主键
     */
    private String createuserid;

    /**
     * 创建用户
     */
    private String createusername;

    /**
     * 修改时间
     */
    private Date modifydate;

    /**
     * 修改用户主键
     */
    private String modifyuserid;

    /**
     * 修改用户
     */
    private String modifyusername;

    /**
     * 所属部门
     */
    private String orgid;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Flowscheme other = (Flowscheme) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getSchemecode() == null ? other.getSchemecode() == null : this.getSchemecode().equals(other.getSchemecode()))
            && (this.getSchemename() == null ? other.getSchemename() == null : this.getSchemename().equals(other.getSchemename()))
            && (this.getSchemetype() == null ? other.getSchemetype() == null : this.getSchemetype().equals(other.getSchemetype()))
            && (this.getSchemeversion() == null ? other.getSchemeversion() == null : this.getSchemeversion().equals(other.getSchemeversion()))
            && (this.getSchemecanuser() == null ? other.getSchemecanuser() == null : this.getSchemecanuser().equals(other.getSchemecanuser()))
            && (this.getSchemecontent() == null ? other.getSchemecontent() == null : this.getSchemecontent().equals(other.getSchemecontent()))
            && (this.getFrmid() == null ? other.getFrmid() == null : this.getFrmid().equals(other.getFrmid()))
            && (this.getFrmtype() == null ? other.getFrmtype() == null : this.getFrmtype().equals(other.getFrmtype()))
            && (this.getAuthorizetype() == null ? other.getAuthorizetype() == null : this.getAuthorizetype().equals(other.getAuthorizetype()))
            && (this.getSortcode() == null ? other.getSortcode() == null : this.getSortcode().equals(other.getSortcode()))
            && (this.getDeletemark() == null ? other.getDeletemark() == null : this.getDeletemark().equals(other.getDeletemark()))
            && (this.getDisabled() == null ? other.getDisabled() == null : this.getDisabled().equals(other.getDisabled()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()))
            && (this.getCreatedate() == null ? other.getCreatedate() == null : this.getCreatedate().equals(other.getCreatedate()))
            && (this.getCreateuserid() == null ? other.getCreateuserid() == null : this.getCreateuserid().equals(other.getCreateuserid()))
            && (this.getCreateusername() == null ? other.getCreateusername() == null : this.getCreateusername().equals(other.getCreateusername()))
            && (this.getModifydate() == null ? other.getModifydate() == null : this.getModifydate().equals(other.getModifydate()))
            && (this.getModifyuserid() == null ? other.getModifyuserid() == null : this.getModifyuserid().equals(other.getModifyuserid()))
            && (this.getModifyusername() == null ? other.getModifyusername() == null : this.getModifyusername().equals(other.getModifyusername()))
            && (this.getOrgid() == null ? other.getOrgid() == null : this.getOrgid().equals(other.getOrgid()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getSchemecode() == null) ? 0 : getSchemecode().hashCode());
        result = prime * result + ((getSchemename() == null) ? 0 : getSchemename().hashCode());
        result = prime * result + ((getSchemetype() == null) ? 0 : getSchemetype().hashCode());
        result = prime * result + ((getSchemeversion() == null) ? 0 : getSchemeversion().hashCode());
        result = prime * result + ((getSchemecanuser() == null) ? 0 : getSchemecanuser().hashCode());
        result = prime * result + ((getSchemecontent() == null) ? 0 : getSchemecontent().hashCode());
        result = prime * result + ((getFrmid() == null) ? 0 : getFrmid().hashCode());
        result = prime * result + ((getFrmtype() == null) ? 0 : getFrmtype().hashCode());
        result = prime * result + ((getAuthorizetype() == null) ? 0 : getAuthorizetype().hashCode());
        result = prime * result + ((getSortcode() == null) ? 0 : getSortcode().hashCode());
        result = prime * result + ((getDeletemark() == null) ? 0 : getDeletemark().hashCode());
        result = prime * result + ((getDisabled() == null) ? 0 : getDisabled().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        result = prime * result + ((getCreatedate() == null) ? 0 : getCreatedate().hashCode());
        result = prime * result + ((getCreateuserid() == null) ? 0 : getCreateuserid().hashCode());
        result = prime * result + ((getCreateusername() == null) ? 0 : getCreateusername().hashCode());
        result = prime * result + ((getModifydate() == null) ? 0 : getModifydate().hashCode());
        result = prime * result + ((getModifyuserid() == null) ? 0 : getModifyuserid().hashCode());
        result = prime * result + ((getModifyusername() == null) ? 0 : getModifyusername().hashCode());
        result = prime * result + ((getOrgid() == null) ? 0 : getOrgid().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", schemecode=").append(schemecode);
        sb.append(", schemename=").append(schemename);
        sb.append(", schemetype=").append(schemetype);
        sb.append(", schemeversion=").append(schemeversion);
        sb.append(", schemecanuser=").append(schemecanuser);
        sb.append(", schemecontent=").append(schemecontent);
        sb.append(", frmid=").append(frmid);
        sb.append(", frmtype=").append(frmtype);
        sb.append(", authorizetype=").append(authorizetype);
        sb.append(", sortcode=").append(sortcode);
        sb.append(", deletemark=").append(deletemark);
        sb.append(", disabled=").append(disabled);
        sb.append(", description=").append(description);
        sb.append(", createdate=").append(createdate);
        sb.append(", createuserid=").append(createuserid);
        sb.append(", createusername=").append(createusername);
        sb.append(", modifydate=").append(modifydate);
        sb.append(", modifyuserid=").append(modifyuserid);
        sb.append(", modifyusername=").append(modifyusername);
        sb.append(", orgid=").append(orgid);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}