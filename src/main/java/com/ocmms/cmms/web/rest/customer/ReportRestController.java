package com.ocmms.cmms.web.rest.customer;

import com.ocmms.cmms.service.customer.JasperReportsCsvExporter;
import com.ocmms.cmms.service.customer.JasperReportsExporter;
import com.ocmms.cmms.service.customer.JasperReportsHtmlExporter;
import com.ocmms.cmms.service.customer.JasperReportsPdfExporter;
import com.ocmms.cmms.service.customer.JasperReportsXlsExporter;
import com.ocmms.cmms.service.customer.ReportRenderService;
import com.ocmms.cmms.service.customer.ReportRequestInfoVo;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/api/report")
public class ReportRestController {

    private static final Logger LOG = LoggerFactory.getLogger(ReportRenderService.class);
    private final ReportRenderService reportRenderService;

    public ReportRestController(ReportRenderService reportRenderService) {
        this.reportRenderService = reportRenderService;
    }

    @PostMapping(name = "exportAllReport", value = "/{reportId}/{type}")
    public ResponseEntity<?> exportAllReport(
        @PathVariable("reportId") Long reportId,
        @PathVariable("type") String type,
        HttpServletResponse response
    ) {
        JasperReportsExporter exporter = null;
        ReportDefineDTO reportDefineDTO = reportRenderService.getReportDefine(reportId);

        if (type != null && type.toUpperCase().equals("CSV")) {
            exporter = new JasperReportsCsvExporter();
        } else if (type != null && type.toUpperCase().equals("XLS")) {
            exporter = new JasperReportsXlsExporter();
        } else if (type != null && type.toUpperCase().equals("HTML")) {
            exporter = new JasperReportsHtmlExporter();
        } else {
            exporter = new JasperReportsPdfExporter();
        }
        try {
            ReportRequestInfoVo reportRequestInfo = new ReportRequestInfoVo();
            reportRequestInfo.setReportId(reportId);
            reportRequestInfo.setType(type);
            Map<String, Object> parameters = new HashMap();
            parameters.put("ids", "ALL");
            reportRequestInfo.setParameters(parameters);
            exporter.export(
                reportRenderService.createJasperPrints(reportRequestInfo),
                reportRenderService.getDefaultExportFileName(reportDefineDTO.getTitle()).concat(type),
                response
            );
        } catch (JRException | IOException e) {
            LOG.error(e.getMessage());
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping(name = "exportReport", value = "/{reportId}/{type}/{id}")
    public ResponseEntity<?> exportReport(
        @PathVariable("reportId") Long reportId,
        @PathVariable("type") String type,
        @PathVariable("id") Long id,
        HttpServletResponse response
    ) {
        JasperReportsExporter exporter = null;

        ReportDefineDTO reportDefineDTO = reportRenderService.getReportDefine(reportId);

        if (type != null && type.toUpperCase().equals("CSV")) {
            exporter = new JasperReportsCsvExporter();
        } else if (type != null && type.toUpperCase().equals("XLS")) {
            exporter = new JasperReportsXlsExporter();
        } else if (type != null && type.toUpperCase().equals("HTML")) {
            exporter = new JasperReportsHtmlExporter();
        } else {
            exporter = new JasperReportsPdfExporter();
        }
        try {
            ReportRequestInfoVo reportRequestInfo = new ReportRequestInfoVo();
            reportRequestInfo.setReportId(reportId);
            reportRequestInfo.setType(type);
            Map<String, Object> parameters = new HashMap();
            parameters.put("ids", id);
            reportRequestInfo.setParameters(parameters);
            exporter.export(
                reportRenderService.createJasperPrints(reportRequestInfo),
                reportRenderService.getDefaultExportFileName(reportDefineDTO.getTitle()).concat(type),
                response
            );
        } catch (JRException | IOException e) {
            LOG.error(e.getMessage());
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping(name = "exportPdfReport", value = "/create")
    public ResponseEntity<?> exportPdfReport(
        @Valid @RequestBody ReportRequestInfoVo reportRequestInfo,
        HttpServletResponse response,
        HttpServletRequest request,
        Locale locale
    ) {
        JasperReportsExporter exporter = null;

        ReportDefineDTO reportDefineDTO = reportRenderService.getReportDefine(reportRequestInfo.getReportId());

        String type = reportRequestInfo.getType();
        if (type != null && type.equals("CSV")) {
            exporter = new JasperReportsCsvExporter();
        } else if (type != null && type.equals("XLS")) {
            exporter = new JasperReportsXlsExporter();
        } else if (type != null && type.equals("HTML")) {
            exporter = new JasperReportsHtmlExporter();
        } else {
            exporter = new JasperReportsPdfExporter();
        }
        try {
            exporter.export(
                reportRenderService.createJasperPrints(reportRequestInfo),
                reportRenderService.getDefaultExportFileName(reportDefineDTO.getTitle()).concat(type),
                response
            );
        } catch (JRException | IOException e) {
            LOG.error(e.getMessage());
        }
        return ResponseEntity.ok().build();
    }
}
