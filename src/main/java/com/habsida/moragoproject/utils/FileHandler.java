package com.habsida.moragoproject.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.UUID;

public class FileHandler {

    public static String saveFile(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        String uploadDir = "./uploads";
        java.io.File uploadDirectory = new java.io.File(uploadDir);

        if (!uploadDirectory.exists() && !uploadDirectory.mkdirs()) {
            throw new RuntimeException("Failed to create upload directory: " + uploadDir);
        }

        String originalFileName = multipartFile.getOriginalFilename();
        if (originalFileName == null || !originalFileName.contains(".")) {
            throw new IllegalArgumentException("Invalid file name: no extension found");
        }
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String uniqueFileName = UUID.randomUUID() + fileExtension;

        java.io.File savedFile = new java.io.File(uploadDirectory, uniqueFileName);

        try (OutputStream os = new BufferedOutputStream(new FileOutputStream(savedFile))) {
            os.write(multipartFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }
        return savedFile.getAbsolutePath();
    }

    public static void deleteFile(String filePath) {
        java.io.File file = new java.io.File(filePath);
        if (file.exists()) {
            if (!file.delete()) {
                throw new RuntimeException("Failed to delete file: " + filePath);
            }
        } else {
            throw new RuntimeException("File not found: " + filePath);
        }
    }
}
