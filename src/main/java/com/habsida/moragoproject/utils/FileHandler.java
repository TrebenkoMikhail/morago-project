package com.habsida.moragoproject.utils;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.habsida.moragoproject.exceptions.FileDeleteException;
import com.habsida.moragoproject.exceptions.FileUploadException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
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

    @Value("${aws.s3.bucket-url}")
    private String s3BaseUrl;

    private final AmazonS3 amazonS3;

    @Value("${aws.s3.bucket-name}")
    private String s3BucketName;

    @Value("${aws.s3.region}")
    private String region;

    public FileHandler(AmazonS3 amazonS3) {
        this.amazonS3 = amazonS3;
    }

    public String handleFileUpload(MultipartFile file, boolean useS3) {
        if (file.isEmpty()) {
            throw new FileUploadException("File is empty");
        }
        try {
            return useS3 ? uploadToS3(file) : saveFileLocally(file);
        } catch (IOException e) {
            throw new FileUploadException("Error uploading file", e);
        }
    }

    public void deleteFile(String filePath, boolean useS3) {
        try {
            if (useS3) {
                amazonS3.deleteObject(new DeleteObjectRequest(s3BucketName, filePath));
            } else {
                Files.deleteIfExists(Paths.get(uploadDir).resolve(filePath));
            }
        } catch (IOException e) {
            throw new FileDeleteException("Error deleting file", e);
        }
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
        return s3BaseUrl + "/" + fileName;

    }

    private static String generateFileName(MultipartFile file) {
        return UUID.randomUUID() + "_" + file.getOriginalFilename();
    }

    private static void createDirectoryIfNotExists(Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
    }
}
