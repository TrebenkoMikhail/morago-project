package com.habsida.moragoproject.utils;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileHandler {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final AmazonS3 amazonS3;
    private final String s3BucketName;

    public FileHandler(AmazonS3 amazonS3, @Value("${aws.s3.bucket-name}") String s3BucketName) {
        this.amazonS3 = amazonS3;
        this.s3BucketName = s3BucketName;
    }

    public String saveFileLocally(MultipartFile file) throws IOException {
        String fileName = generateFileName(file);
        Path path = Paths.get(uploadDir);
        createDirectoryIfNotExists(path);

        Path filePath = path.resolve(fileName);
        file.transferTo(filePath.toFile());
        return fileName;
    }

    public String uploadToS3(MultipartFile file) {
        String fileName = generateFileName(file);
        try {
            File tempFile = createTempFile(file, fileName);
            amazonS3.putObject(new PutObjectRequest(s3BucketName, fileName, tempFile));
            return fileName;
        } catch (IOException e) {
            throw new RuntimeException("Error uploading file to S3", e);
        }
    }

    public void deleteFile(String filePath, boolean useS3) {
        if (useS3) {
            deleteFromS3(filePath);
        } else {
            deleteFromLocal(filePath);
        }
    }

    private void deleteFromLocal(String filePath) {
        Path path = Paths.get(uploadDir).resolve(filePath);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void deleteFromS3(String filePath) {
        amazonS3.deleteObject(new DeleteObjectRequest(s3BucketName, filePath));
    }

    private String generateFileName(MultipartFile file) {
        return UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
    }

    private File createTempFile(MultipartFile file, String fileName) throws IOException {
        File tempFile = File.createTempFile("upload", fileName);
        file.transferTo(tempFile);
        return tempFile;
    }

    private void createDirectoryIfNotExists(Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
    }

    public String updateFile(Long id, MultipartFile newFile, String oldFilePath, boolean useS3) throws IOException {
        deleteFile(oldFilePath, useS3);
        return useS3 ? uploadToS3(newFile) : saveFileLocally(newFile);
    }

    public byte[] readFile(String fileName) throws IOException {
        Path filePath = Paths.get(uploadDir).resolve(fileName);
        return Files.readAllBytes(filePath);
    }

    public boolean isFileExists(String fileName) {
        Path filePath = Paths.get(uploadDir).resolve(fileName);
        return Files.exists(filePath);
    }
}
