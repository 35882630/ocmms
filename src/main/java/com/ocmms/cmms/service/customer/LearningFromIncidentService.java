package com.ocmms.cmms.service.customer;

import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.web.rest.customer.Image;
import com.ocmms.cmms.web.rest.customer.SubTopicData;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class LearningFromIncidentService implements SubTopicDataService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public SubTopicData<List<Image>> getSubTopicData(DashboardSubTopicDTO dashboardSubTopic) {
        SubTopicData<List<Image>> subTopicData = new SubTopicData<>();
        subTopicData.getCategory().add(dashboardSubTopic.getSubTopic());

        this.transferPdfToPng(600);

        List<String> imageExtensions = List.of(".jpg", ".jpeg", ".png", ".gif", ".bmp", ".webp");

        subTopicData.getValues().add(getImages(imageExtensions));
        return subTopicData;
    }

    public List<Image> getImages(List<String> imageExtensions) {
        List<String> files = getImageFileNamesFiltered(imageExtensions);
        files.sort(Comparator.naturalOrder());
        List<Image> images = new ArrayList<>();
        for (String file : files) {
            Image image = new Image("/image/lfi/" + file, "", "");
            images.add(image);
        }
        return images;
    }

    public List<String> getImageFileNamesFiltered(List<String> imageExtensions) {
        Path dirPath = Path.of(uploadDir + "lfi/");
        if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
            return List.of();
        }
        try (var stream = Files.list(dirPath)) {
            return stream
                .filter(Files::isRegularFile)
                .map(Path::getFileName)
                .map(Path::toString)
                .filter(name -> {
                    String lower = name.toLowerCase();
                    return imageExtensions.stream().anyMatch(lower::endsWith);
                })
                .collect(Collectors.toList());
        } catch (IOException e) {
            return List.of();
        }
    }

    public void transferPdfToPng(int dpi) {
        List<String> pdfFiles = this.getImageFileNamesFiltered(List.of("pdf"));
        for (String pdfFile : pdfFiles) {
            String pdfFilePath = uploadDir + "lfi/" + pdfFile;
            String outputDir = uploadDir + "lfi/";
            try (PDDocument document = Loader.loadPDF(Path.of(pdfFilePath).toFile())) {
                PDFRenderer renderer = new PDFRenderer(document);
                int pageCount = document.getNumberOfPages();

                LocalDateTime now = LocalDateTime.now();

                // 自定义格式：yyyy-MM-dd HH:mm:ss
                DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                String title = now.format(formatter1);

                for (int pageIndex = 0; pageIndex < pageCount; pageIndex++) {
                    // 使用指定的DPI渲染当前页
                    BufferedImage image = renderer.renderImageWithDPI(pageIndex, dpi);

                    // 生成输出文件名，例如：page_1.png
                    String fileName = outputDir + title + "_" + (pageIndex + 1) + ".png";
                    File outputFile = Path.of(fileName).toFile();

                    // 将图片保存为PNG格式
                    ImageIO.write(image, "png", outputFile);
                    System.out.println("已生成: " + fileName);
                }
                System.out.println("PDF转PNG完成！");
            } catch (IOException e) {
                e.printStackTrace();
            }

            Path path = Path.of(pdfFilePath);
            try {
                boolean deleted = Files.deleteIfExists(path);
                if (deleted) {
                    System.out.println("File deleted");
                } else {
                    System.out.println("File did not exist");
                }
            } catch (IOException e) {
                System.out.println("Failed to delete: " + e.getMessage());
            }
        }
    }
}
