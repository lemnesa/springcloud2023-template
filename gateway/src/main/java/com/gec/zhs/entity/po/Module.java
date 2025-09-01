package com.gec.zhs.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 功能模块表
 * @TableName module
 */
@TableName(value ="module")
@Data
public class Module implements Serializable {
    /**
     * 功能模块流水号
     */
    @TableId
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
        Module other = (Module) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getCascadeid() == null ? other.getCascadeid() == null : this.getCascadeid().equals(other.getCascadeid()))
            && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
            && (this.getUrl() == null ? other.getUrl() == null : this.getUrl().equals(other.getUrl()))
            && (this.getHotkey() == null ? other.getHotkey() == null : this.getHotkey().equals(other.getHotkey()))
            && (this.getIsleaf() == null ? other.getIsleaf() == null : this.getIsleaf().equals(other.getIsleaf()))
            && (this.getIsautoexpand() == null ? other.getIsautoexpand() == null : this.getIsautoexpand().equals(other.getIsautoexpand()))
            && (this.getIconname() == null ? other.getIconname() == null : this.getIconname().equals(other.getIconname()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getParentname() == null ? other.getParentname() == null : this.getParentname().equals(other.getParentname()))
            && (this.getVector() == null ? other.getVector() == null : this.getVector().equals(other.getVector()))
            && (this.getSortno() == null ? other.getSortno() == null : this.getSortno().equals(other.getSortno()))
            && (this.getParentid() == null ? other.getParentid() == null : this.getParentid().equals(other.getParentid()))
            && (this.getCode() == null ? other.getCode() == null : this.getCode().equals(other.getCode()))
            && (this.getIssys() == null ? other.getIssys() == null : this.getIssys().equals(other.getIssys()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getCascadeid() == null) ? 0 : getCascadeid().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getUrl() == null) ? 0 : getUrl().hashCode());
        result = prime * result + ((getHotkey() == null) ? 0 : getHotkey().hashCode());
        result = prime * result + ((getIsleaf() == null) ? 0 : getIsleaf().hashCode());
        result = prime * result + ((getIsautoexpand() == null) ? 0 : getIsautoexpand().hashCode());
        result = prime * result + ((getIconname() == null) ? 0 : getIconname().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getParentname() == null) ? 0 : getParentname().hashCode());
        result = prime * result + ((getVector() == null) ? 0 : getVector().hashCode());
        result = prime * result + ((getSortno() == null) ? 0 : getSortno().hashCode());
        result = prime * result + ((getParentid() == null) ? 0 : getParentid().hashCode());
        result = prime * result + ((getCode() == null) ? 0 : getCode().hashCode());
        result = prime * result + ((getIssys() == null) ? 0 : getIssys().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", cascadeid=").append(cascadeid);
        sb.append(", name=").append(name);
        sb.append(", url=").append(url);
        sb.append(", hotkey=").append(hotkey);
        sb.append(", isleaf=").append(isleaf);
        sb.append(", isautoexpand=").append(isautoexpand);
        sb.append(", iconname=").append(iconname);
        sb.append(", status=").append(status);
        sb.append(", parentname=").append(parentname);
        sb.append(", vector=").append(vector);
        sb.append(", sortno=").append(sortno);
        sb.append(", parentid=").append(parentid);
        sb.append(", code=").append(code);
        sb.append(", issys=").append(issys);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}