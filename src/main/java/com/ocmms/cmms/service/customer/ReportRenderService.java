package com.ocmms.cmms.service.customer;

import com.google.common.base.CaseFormat;
import com.ocmms.cmms.service.ReportDefineService;
import com.ocmms.cmms.service.ReportTemplateQueryService;
import com.ocmms.cmms.service.criteria.ReportTemplateCriteria;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import com.ocmms.cmms.service.dto.ReportTemplateDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Table;
import jakarta.persistence.TypedQuery;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.LongFilter;

@Service
public class ReportRenderService {

    private static final Logger LOG = LoggerFactory.getLogger(ReportRenderService.class);
    private final ReportConfigurationProperties reportConfigurationProperties;
    private final ReportTemplateQueryService reportTemplateQueryService;
    private final ReportDefineService reportDefineService;

    public ReportRenderService(
        ReportConfigurationProperties reportConfigurationProperties,
        ReportTemplateQueryService reportTemplateQueryService,
        ReportDefineService reportDefineService
    ) {
        this.reportConfigurationProperties = reportConfigurationProperties;
        this.reportTemplateQueryService = reportTemplateQueryService;
        this.reportDefineService = reportDefineService;
    }

    @PersistenceContext
    private EntityManager entityManager;

    public static Locale getCurrentLocale() {
        return LocaleContextHolder.getLocale();
    }

    public ReportDefineDTO getReportDefine(Long id) {
        LOG.info("get ReportDefine by ID:{} ", id);
        return reportDefineService.findOne(id).orElse(null);
    }

    public List<ReportTemplateDTO> getReportTemplates(ReportDefineDTO reportDefine) {
        LOG.info("get ReportDefine by ID:{} ", reportDefine.getId());

        LongFilter longFilter = new LongFilter();
        longFilter.setEquals(reportDefine.getId());

        ReportTemplateCriteria reportTemplateCriteria = new ReportTemplateCriteria();
        reportTemplateCriteria.setReportDefineId(longFilter);

        Pageable page = PageRequest.of(0, 1000);
        return reportTemplateQueryService.findByCriteria(reportTemplateCriteria, page).getContent();
    }

    public String getDefaultExportFileName(String templateName) {
        LOG.info("original file is {}", templateName);
        String newFileName = templateName.substring(0, templateName.length() - 5);
        LOG.info("new file is {}", newFileName);
        return newFileName;
    }

    public JRDataSource getJRDataSource(ReportTemplateDTO reportTemplateDTO, Map<String, Object> parameterValues)
        throws ClassNotFoundException {
        if (parameterValues.containsKey("ids") && parameterValues.get("ids") == "ALL") {
            TypedQuery queryAll = (TypedQuery) entityManager.createNativeQuery(
                "select * from " + getTableName(Class.forName(reportTemplateDTO.getEntityName())),
                Class.forName(reportTemplateDTO.getEntityName())
            );
            return new JRBeanCollectionDataSource(queryAll.getResultList());
        } else {
            String querySql = reportTemplateDTO.getSqlQuery();
            LOG.info("report query {}", querySql);
            TypedQuery query = (TypedQuery) entityManager.createNativeQuery(
                querySql.toString(),
                Class.forName(reportTemplateDTO.getEntityName())
            );
            String sqlPparameters = reportTemplateDTO.getParameters();
            LOG.info("sqlPparameters {}", sqlPparameters);
            if (sqlPparameters != null && !sqlPparameters.isEmpty()) {
                String[] parameters = sqlPparameters.split(",");
                for (String parameter : parameters) {
                    LOG.info("parameter {}", parameterValues.get(parameter));
                    query.setParameter(parameter, parameterValues.get(parameter));
                }
            }
            List result = query.getResultList();
            LOG.info("result size {}", result.size());
            return new JRBeanCollectionDataSource(result);
        }
    }

    public List<JasperPrint> createJasperPrints(ReportRequestInfoVo reportRequestInfo) {
        LOG.info("reportRequestInfo value is {}", reportRequestInfo.toString());
        List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
        ReportDefineDTO reportDefine = getReportDefine(reportRequestInfo.getReportId());
        LOG.info("report id {}", reportRequestInfo.getReportId());
        Map<String, Object> reportParameters = new HashMap<>();
        try {
            if (reportDefine != null) {
                List<ReportTemplateDTO> reportTemplateDTOS = getReportTemplates(reportDefine);
                LOG.info("ReportTemplate count {}", reportTemplateDTOS.size());
                reportParameters.put("mainTitle", reportDefine.getTitle());
                LOG.info("report title {}", reportDefine.getTitle());
                for (ReportTemplateDTO reportTemplateDTO : reportTemplateDTOS) {
                    JRDataSource ds = getJRDataSource(reportTemplateDTO, reportRequestInfo.getParameters());

                    String subReports = reportTemplateDTO.getSubReport();
                    if (subReports != null && !subReports.isEmpty()) {
                        String[] subReportArr = subReports.split(",");
                        String[] subReportClassArr = reportTemplateDTO.getSubReportEntityName().split(",");
                        for (String s : subReportArr) {
                            File jasperReportFile = Path.of(reportConfigurationProperties.getPath().concat(s).concat(".jasper")).toFile();
                            File jrxmlReportFile = Path.of(reportConfigurationProperties.getPath().concat(s).concat(".jrxml")).toFile();
                            if (jasperReportFile.exists()) {
                                reportParameters.put(s, jasperReportFile.getAbsolutePath());
                                LOG.info("Find User Defined {} Jasper Report: {}", s, jasperReportFile.getAbsolutePath());
                            } else if (jrxmlReportFile.exists()) {
                                JasperCompileManager.compileReportToFile(
                                    jrxmlReportFile.getAbsolutePath(),
                                    jasperReportFile.getAbsolutePath()
                                );
                                reportParameters.put(s, jasperReportFile.getAbsolutePath());
                                LOG.info("Create User Defined  {} Jrxml to Jasper Report: {}", s, jasperReportFile.getName());
                            }
                        }
                    }
                    JasperReport jasperReport = null;
                    String reportName = reportTemplateDTO.getReportTemplate();
                    LOG.info("reportName: {}", reportName);
                    File jasperReportFile = Path.of(reportConfigurationProperties.getPath().concat(reportName).concat(".jasper")).toFile();
                    LOG.info("jasperReportFile: {}", jasperReportFile.getAbsolutePath());
                    File jrxmlReportFile = Path.of(reportConfigurationProperties.getPath().concat(reportName).concat(".jrxml")).toFile();
                    LOG.info("jrxmlReportFile: {}", jrxmlReportFile.getAbsolutePath());
                    if (jasperReportFile.exists()) {
                        jasperReport = (JasperReport) JRLoader.loadObject(jasperReportFile);
                        LOG.info("Find User Defined Jasper Report: {}", jasperReportFile.getAbsolutePath());
                    } else if (jrxmlReportFile.exists()) {
                        JasperCompileManager.compileReportToFile(jrxmlReportFile.getAbsolutePath(), jasperReportFile.getAbsolutePath());
                        jasperReport = (JasperReport) JRLoader.loadObject(jasperReportFile);
                        LOG.info("Create User Defined Jrxml to Jasper Report: {}", jasperReportFile.getName());
                    }
                    reportParameters.put("title", reportTemplateDTO.getTitle());
                    reportParameters.put("description", reportTemplateDTO.getDescription());
                    jasperPrints.add(JasperFillManager.fillReport(jasperReport, reportParameters, ds));
                }
            }
        } catch (JRException e) {
            LOG.error(e.getMessage());
        } catch (ClassNotFoundException e) {
            LOG.info("get Query Result ClassNotFoundException:{} ", e.getMessage());
        }
        return jasperPrints;
    }

    public ByteArrayOutputStream getByteArrayOutputStream(ReportRequestInfoVo reportRequestBean) {
        try {
            List<JasperPrint> jasperPrints = this.createJasperPrints(reportRequestBean);
            if (jasperPrints.size() > 0) {
                String type = reportRequestBean.getType();
                JasperReportsExporter exporter = null;
                if (type != null && type.equals("CSV")) {
                    exporter = new JasperReportsCsvExporter();
                } else if (type != null && type.equals("XLS")) {
                    exporter = new JasperReportsXlsExporter();
                } else if (type != null && type.equals("HTML")) {
                    exporter = new JasperReportsHtmlExporter();
                } else {
                    exporter = new JasperReportsPdfExporter();
                }
                return exporter.exportMailContent(jasperPrints);
            } else {
                return null;
            }
        } catch (JRException e) {
            LOG.error(e.getMessage());
            return null;
        }
    }

    private boolean validate(String email) {
        boolean isExist = false;
        if (Pattern.matches("^\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*", email)) {
            isExist = true;
        }
        return isExist;
    }

    public String getTableName(Class<?> entityClass) {
        // 1. 优先读取 @Table 注解指定的表名
        Table tableAnnotation = entityClass.getAnnotation(Table.class);
        if (tableAnnotation != null && !tableAnnotation.name().isBlank()) {
            return tableAnnotation.name();
        }
        // 2. 无注解或注解未指定名称时，将类名转为下划线命名
        return CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, entityClass.getSimpleName());
    }
}
