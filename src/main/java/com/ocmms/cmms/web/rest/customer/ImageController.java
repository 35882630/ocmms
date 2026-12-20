package com.ocmms.cmms.web.rest.customer;

import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/image")
public class ImageController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @GetMapping("/lfi/{fileName}")
    public void getIncidentImage(@PathVariable String fileName, HttpServletResponse response) throws IOException {
        Path BASE = Path.of(uploadDir + "lfi\\")
            .toAbsolutePath()
            .normalize();
        Path target = BASE.resolve(fileName).normalize();
        if (!target.startsWith(BASE) || !Files.isRegularFile(target)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String contentType = Files.probeContentType(target);
        response.setContentType(contentType != null ? contentType : "application/octet-stream");
        response.setContentLengthLong(Files.size(target));

        try (InputStream in = Files.newInputStream(target); OutputStream out = response.getOutputStream()) {
            in.transferTo(out);
            out.flush();
        }
    }

    @GetMapping("/avatar/{fileName}")
    public void getMemberAvatar(@PathVariable String fileName, HttpServletResponse response) throws IOException {
        Path BASE = Path.of(uploadDir + "avatar\\")
            .toAbsolutePath()
            .normalize();
        Path target = BASE.resolve(fileName).normalize();
        if (!target.startsWith(BASE) || !Files.isRegularFile(target)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String contentType = Files.probeContentType(target);
        response.setContentType(contentType != null ? contentType : "application/octet-stream");
        response.setContentLengthLong(Files.size(target));

        try (InputStream in = Files.newInputStream(target); OutputStream out = response.getOutputStream()) {
            in.transferTo(out);
            out.flush();
        }
    }
}
