package com.beeknowledge.core.profile.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@Slf4j
public class UploadService {
    @Value("${app.upload.dir:uploads}")
    private String uploadDir;
    @Value("${app.upload.base-url:http://localhost:2005}")
    private String baseUrl;

    public String uploadImage(MultipartFile file, String folder) throws IOException {
        // Tạo thư mục nếu chưa tồn tại
        Path uploadPath = Paths.get(uploadDir, folder);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
            log.info("✅ Đã tạo thư mục: {}", uploadPath);
        }
        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String filename = UUID.randomUUID().toString() + extension;
        Path filePath = uploadPath.resolve(filename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        log.info("✅ Đã lưu file: {}", filePath);
        return String.format("%s/%s/%s/%s", baseUrl, uploadDir, folder, filename);
    }
    public void deleteImage(String imageUrl) {
        try {
            if (imageUrl == null || !imageUrl.startsWith(baseUrl)) {
                return;
            }
            String relativePath = imageUrl.substring(baseUrl.length() + 1);
            Path filePath = Paths.get(relativePath);
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                log.info("✅ Đã xóa file: {}", filePath);
            }
        } catch (Exception e) {
            log.error("❌ Lỗi khi xóa file: {}", e.getMessage());
        }
    }
}