package com.ocmms.cmms.service.customer;

import java.util.HashMap;
import java.util.Map;

public class ReportRequestInfoVo {

    private Long reportId;
    private String type;

    private Map<String, Object> parameters = new HashMap<String, Object>();

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Map<String, Object> getParameters() {
        return parameters;
    }

    public void setParameters(Map<String, Object> parameters) {
        this.parameters = parameters;
    }
}
