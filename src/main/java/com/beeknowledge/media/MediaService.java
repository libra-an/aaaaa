package com.beeknowledge.media;

import com.beeknowledge.exception.BadRequestException;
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
public class MediaService {

    @Value("${app.upload.dir:uploads/avatars}")
    private String uploadDir;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    /**
     * Upload ảnh lên local storage
     */
    public String uploadImage(MultipartFile file, String folder) {
        log.info("Uploading image: {}", file.getOriginalFilename());

        // Validate file
        validateImage(file);

        try {
            // Tạo thư mục nếu chưa có
            Path uploadPath = Paths.get(uploadDir, folder);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Tạo tên file unique
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String filename = UUID.randomUUID().toString() + extension;

            // Lưu file
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Return URL
            String imageUrl = baseUrl + "/uploads/" + folder + "/" + filename;
            log.info("✅ Image uploaded: {}", imageUrl);

            return imageUrl;

        } catch (IOException e) {
            log.error("❌ Failed to upload image", e);
            throw new BadRequestException("Failed to upload image: " + e.getMessage());
        }
    }

    /**
     * Xóa ảnh khỏi local storage
     */
    public void deleteImage(String imageUrl) {
        if (imageUrl == null || !imageUrl.contains("/uploads/")) {
            return;
        }

        try {
            // Extract path from URL
            String path = imageUrl.substring(imageUrl.indexOf("/uploads/") + 1);
            Path filePath = Paths.get(path);

            if (Files.exists(filePath)) {
                Files.delete(filePath);
                log.info("✅ Image deleted: {}", imageUrl);
            }
        } catch (IOException e) {
            log.error("❌ Failed to delete image: {}", imageUrl, e);
        }
    }

    /**
     * Validate file ảnh
     */
    private void validateImage(MultipartFile file) {
        // Check file empty
        if (file.isEmpty()) {
            throw new BadRequestException("File is empty");
        }

        // Check file size (max 5MB)
        long maxSize = 5 * 1024 * 1024; // 5MB
        if (file.getSize() > maxSize) {
            throw new BadRequestException("File size must be less than 5MB");
        }

        // Check file type
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new BadRequestException("File must be an image");
        }

        // Check extension
        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new BadRequestException("Invalid filename");
        }

        String extension = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
        if (!extension.matches("jpg|jpeg|png|gif|webp")) {
            throw new BadRequestException("Only jpg, jpeg, png, gif, webp are allowed");
        }
    }
}
