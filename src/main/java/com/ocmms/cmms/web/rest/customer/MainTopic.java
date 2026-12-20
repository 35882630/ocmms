package com.ocmms.cmms.web.rest.customer;

import java.util.Map;

public class MainTopic {

    Map<String, SubTopic> subTopicMap;
    String title;

    public Map<String, SubTopic> getSubTopicMap() {
        return subTopicMap;
    }

    public void setSubTopicMap(Map<String, SubTopic> subTopicMap) {
        this.subTopicMap = subTopicMap;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
