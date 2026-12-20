package com.ocmms.cmms.web.rest.customer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SubTopicData<T> {

    List<String> category;

    List<T> values;

    public SubTopicData() {
        this.category = new ArrayList<>();
        this.values = new ArrayList<>();
    }

    public List<String> getCategory() {
        return category;
    }

    public void setCategory(List<String> category) {
        this.category = category;
    }

    public List<T> getValues() {
        return values;
    }

    public void setValues(List<T> values) {
        this.values = values;
    }
}
