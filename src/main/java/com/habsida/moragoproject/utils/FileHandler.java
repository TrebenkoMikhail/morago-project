package com.habsida.moragoproject.utils;

import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.*;
import java.util.UUID;

public class FileHandler {

    private static final String UPLOAD_DIR = "./uploads";
    private static final String BUCKET_NAME = "your-s3-bucket-name";
    private static final Region AWS_REGION = Region.EU_CENTRAL_1;

    private static final S3Client s3Client = S3Client.builder()
            .region(AWS_REGION)
            .credentialsProvider(ProfileCredentialsProvider.create())
            .build();

    public static String saveFile(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        File uploadDirectory = new File(UPLOAD_DIR);
        if (!uploadDirectory.exists() && !uploadDirectory.mkdirs()) {
            throw new RuntimeException("Failed to create upload directory: " + UPLOAD_DIR);
        }

        String originalFileName = multipartFile.getOriginalFilename();
        if (originalFileName == null || !originalFileName.contains(".")) {
            throw new IllegalArgumentException("Invalid file name: no extension found");
        }

        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String uniqueFileName = UUID.randomUUID() + fileExtension;
        File savedFile = new File(uploadDirectory, uniqueFileName);

        try (InputStream is = multipartFile.getInputStream();
             OutputStream os = new BufferedOutputStream(new FileOutputStream(savedFile))) {
            is.transferTo(os);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }

        return savedFile.getAbsolutePath();
    }

    public static void deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists() && !file.delete()) {
            throw new RuntimeException("Failed to delete file: " + filePath);
        }
    }

    public static String updateFile(String oldFilePath, MultipartFile newFile) {
        deleteFile(oldFilePath);
        return saveFile(newFile);
    }

    public static String uploadToS3(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        String originalFileName = multipartFile.getOriginalFilename();
        String fileExtension = originalFileName != null && originalFileName.contains(".")
                ? originalFileName.substring(originalFileName.lastIndexOf("."))
                : "";
        String uniqueFileName = UUID.randomUUID() + fileExtension;

        try {
            PutObjectRequest putRequest = PutObjectRequest.builder()
                    .bucket(BUCKET_NAME)
                    .key(uniqueFileName)
                    .acl(ObjectCannedACL.PUBLIC_READ)
                    .build();

            s3Client.putObject(putRequest, RequestBody.fromInputStream(multipartFile.getInputStream(), multipartFile.getSize()));
            return "https://" + BUCKET_NAME + ".s3." + AWS_REGION.id() + ".amazonaws.com/" + uniqueFileName;

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file to S3", e);
        }
    }

    public static void deleteFromS3(String fileKey) {
        try {
            DeleteObjectRequest deleteRequest = DeleteObjectRequest.builder()
                    .bucket(BUCKET_NAME)
                    .key(fileKey)
                    .build();
            s3Client.deleteObject(deleteRequest);
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete file from S3: " + fileKey, e);
        }
    }
}
