package com.ocmms.cmms.web.rest.customer;

import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class SubTopic<T> {

    List<String> category;
    List<T> values;
    String legend;
    String chartType;
    String uom;
    Map<String, Object> iotData;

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

    public String getLegend() {
        return legend;
    }

    public void setLegend(String legend) {
        this.legend = legend;
    }

    public String getChartType() {
        return chartType;
    }

    public void setChartType(String chartType) {
        this.chartType = chartType;
    }

    public String getUom() {
        return uom;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public Map<String, Object> getIotData() {
        return iotData;
    }

    public void setIotData(Map<String, Object> iotData) {
        this.iotData = iotData;
    }
}
