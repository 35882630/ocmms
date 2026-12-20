package com.ocmms.cmms.service;

import java.io.IOException;
import java.util.Arrays;
import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

public record ValidatedUpload(String fileName, String contentType, byte[] content) {
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    public static ValidatedUpload from(MultipartFile file) throws IOException {
        if (file.isEmpty() || file.getSize() > MAX_FILE_SIZE) throw badRequest("File must be between 1 byte and 5 MB");
        byte[] content = file.getBytes();
        String contentType = detectType(content);
        if (contentType == null) throw badRequest("Only PDF, JPEG and PNG files are allowed");
        String filename = file.getOriginalFilename();
        if (filename == null) throw badRequest("File name is required");
        filename = filename.replace('\\', '/');
        filename = filename
            .substring(filename.lastIndexOf('/') + 1)
            .replaceAll("[\\p{Cntrl}]", "")
            .trim();
        if (filename.isEmpty() || filename.length() > 255) throw badRequest("Invalid file name");
        return new ValidatedUpload(filename, contentType, content);
    }

    private static String detectType(byte[] content) {
        if (
            content.length >= 5 && content[0] == '%' && content[1] == 'P' && content[2] == 'D' && content[3] == 'F' && content[4] == '-'
        ) return "application/pdf";
        if (
            content.length >= 3 && (content[0] & 255) == 0xff && (content[1] & 255) == 0xd8 && (content[2] & 255) == 0xff
        ) return "image/jpeg";
        byte[] png = { (byte) 0x89, 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a };
        if (content.length >= png.length && Arrays.equals(png, Arrays.copyOf(content, png.length))) return "image/png";
        return null;
    }

    private static ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
