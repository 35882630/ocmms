package com.ocmms.cmms.service;

import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.design.JRDesignBand;
import net.sf.jasperreports.engine.design.JRDesignExpression;
import net.sf.jasperreports.engine.design.JRDesignLine;
import net.sf.jasperreports.engine.design.JRDesignParameter;
import net.sf.jasperreports.engine.design.JRDesignStaticText;
import net.sf.jasperreports.engine.design.JRDesignTextField;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.type.OrientationEnum;
import org.springframework.stereotype.Service;

@Service
public class MaintenanceChecklistReport {

    public byte[] blank(String executionCode) throws JRException {
        JasperDesign design = new JasperDesign();
        design.setName("maintenance_checklist");
        design.setPageWidth(842);
        design.setPageHeight(595);
        design.setOrientation(OrientationEnum.LANDSCAPE);
        design.setLeftMargin(25);
        design.setRightMargin(25);
        design.setTopMargin(20);
        design.setBottomMargin(20);
        design.setColumnWidth(792);
        JRDesignParameter code = new JRDesignParameter();
        code.setName("executionCode");
        code.setValueClass(String.class);
        design.addParameter(code);

        JRDesignBand band = new JRDesignBand();
        band.setHeight(535);
        text(band, "维修过程操作与恢复检查清单 / Maintenance restoration checklist", 0, 0, 792, 28, 17);
        text(band, "维护执行编号 / Execution:", 0, 34, 160, 20, 10);
        JRDesignTextField field = new JRDesignTextField();
        field.setX(165);
        field.setY(34);
        field.setWidth(350);
        field.setHeight(20);
        field.setFontName("宋体");
        field.setFontSize(10f);
        JRDesignExpression expression = new JRDesignExpression();
        expression.setText("$P{executionCode}");
        field.setExpression(expression);
        band.addElement(field);
        text(band, "现场逐项记录操作前状态和操作，维修后逐项检查、记录并签名；未恢复项目不得标记完成。", 0, 60, 792, 20, 10);
        int[] x = { 0, 150, 260, 380, 455, 590, 792 };
        String[] labels = { "控制点/位置", "操作前状态", "操作内容", "操作人", "恢复后实际状态", "检查人 / 时间 / 备注" };
        for (int i = 0; i < labels.length; i++) text(band, labels[i], x[i] + 4, 88, x[i + 1] - x[i] - 8, 24, 10);
        for (int y = 84; y <= 450; y += 61) line(band, 0, y, 792, 0);
        for (int value : x) line(band, value, 84, 0, 366);
        for (int y = 148; y < 450; y += 61) text(band, "恢复：是 / 否", 459, y, 127, 16, 9);
        text(band, "恢复确认（逐项填写） / Restoration confirmed:   是 Yes  /  否 No", 0, 460, 792, 20, 10);
        text(band, "现场记录人 / Recorded by: __________________     日期 / Date: __________________", 0, 490, 792, 20, 10);
        text(band, "检查人 / Checked by: _______________________     日期 / Date: __________________", 0, 515, 792, 20, 10);
        design.setTitle(band);
        return JasperExportManager.exportReportToPdf(
            JasperFillManager.fillReport(
                JasperCompileManager.compileReport(design),
                new HashMap<>(Map.of("executionCode", executionCode)),
                new JREmptyDataSource()
            )
        );
    }

    private static void text(JRDesignBand band, String text, int x, int y, int width, int height, int size) {
        JRDesignStaticText element = new JRDesignStaticText();
        element.setX(x);
        element.setY(y);
        element.setWidth(width);
        element.setHeight(height);
        element.setFontName("宋体");
        element.setFontSize((float) size);
        element.setText(text);
        band.addElement(element);
    }

    private static void line(JRDesignBand band, int x, int y, int width, int height) {
        JRDesignLine line = new JRDesignLine();
        line.setX(x);
        line.setY(y);
        line.setWidth(width);
        line.setHeight(height);
        band.addElement(line);
    }
}
