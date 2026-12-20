package com.ocmms.cmms.web.rest.customer;

public class Image {

    String src;
    String title;
    String desc;

    public Image(String src, String title, String desc) {
        this.src = src;
        this.title = title;
        this.desc = desc;
    }

    public String getSrc() {
        return src;
    }

    public void setSrc(String src) {
        this.src = src;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
