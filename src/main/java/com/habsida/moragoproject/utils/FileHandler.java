package com.habsida.moragoproject.utils;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class FileHandler {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final AmazonS3 amazonS3;
    private final String s3BucketName;

    @Value("${aws.s3.region}")
    private String region;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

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

    public String uploadToS3(MultipartFile file) throws IOException {
        String fileName = generateFileName(file);
        try (InputStream inputStream = file.getInputStream()) {
            amazonS3.putObject(new PutObjectRequest(s3BucketName, fileName, inputStream, null));
        }
        return "https://" + s3BucketName + ".s3." + region + ".amazonaws.com/" + fileName;
    }

    public void deleteFromLocal(String filePath) {
        Path path = Paths.get(uploadDir).resolve(filePath);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteFromS3(String filePath) {
        amazonS3.deleteObject(new DeleteObjectRequest(s3BucketName, filePath));
    }

    private String generateFileName(MultipartFile file) {
        return UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
    }

    private void createDirectoryIfNotExists(Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
    }
}
