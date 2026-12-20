package com.ocmms.cmms.service.customer;

import java.util.ArrayList;
import java.util.List;

public class OnSiteHeadcountVo {

    private String groupName;
    private Integer total;
    private Integer fte;
    private Integer contractor;
    private Integer visitor;
    private OnSiteHeadcountVo subOnSiteHeadcountVo;
    private List<OnSiteHeadcountVo> children = new ArrayList<>();

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getFte() {
        return fte;
    }

    public void setFte(Integer fte) {
        this.fte = fte;
    }

    public Integer getContractor() {
        return contractor;
    }

    public void setContractor(Integer contractor) {
        this.contractor = contractor;
    }

    public Integer getVisitor() {
        return visitor;
    }

    public void setVisitor(Integer visitor) {
        this.visitor = visitor;
    }

    public OnSiteHeadcountVo getSubOnSiteHeadcountVo() {
        return subOnSiteHeadcountVo;
    }

    public void setSubOnSiteHeadcountVo(OnSiteHeadcountVo subOnSiteHeadcountVo) {
        this.subOnSiteHeadcountVo = subOnSiteHeadcountVo;
    }

    public List<OnSiteHeadcountVo> getChildren() {
        return children;
    }

    public void setChildren(List<OnSiteHeadcountVo> children) {
        this.children = children;
    }
}
