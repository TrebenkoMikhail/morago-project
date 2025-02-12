package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.FileDto;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.repository.FileRepository;
import com.habsida.moragoproject.utils.FileHandler;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;

    @Transactional(rollbackFor = Exception.class)
    public File uploadFile(MultipartFile multipartFile) {
        String filePath = FileHandler.saveFile(multipartFile);
        File fileEntity = new File();
        fileEntity.setOriginalTitle(multipartFile.getOriginalFilename());
        fileEntity.setType(multipartFile.getContentType());
        fileEntity.setPath(filePath);
        return fileRepository.save(fileEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    public File uploadFileToS3(MultipartFile multipartFile) {
        String fileUrl = FileHandler.uploadToS3(multipartFile);
        File fileEntity = new File();
        fileEntity.setOriginalTitle(multipartFile.getOriginalFilename());
        fileEntity.setType(multipartFile.getContentType());
        fileEntity.setPath(fileUrl);
        return fileRepository.save(fileEntity);
    }

    @Transactional(readOnly = true)
    public File findById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("File not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<File> findAll() {
        return fileRepository.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    public File updateFile(FileDto fileDto) {
        File file = findById(fileDto.getId());
        java.io.File uploadDirectory = getFile(file);

        String originalFileName = fileDto.getOriginalTitle();
        if (originalFileName == null || !originalFileName.contains(".")) {
            throw new IllegalArgumentException("Invalid file name: no extension found");
        }
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String uniqueFileName = UUID.randomUUID() + fileExtension;

        java.io.File savedFile = new java.io.File(uploadDirectory, uniqueFileName);
        try (OutputStream os = new BufferedOutputStream(new FileOutputStream(savedFile))) {
            os.write(fileDto.getFileBytes());
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }

        file.setOriginalTitle(originalFileName);
        file.setPath(savedFile.getAbsolutePath());
        return fileRepository.save(file);
    }

    private static java.io.File getFile(File file) {
        String filePath = file.getPath();

        java.io.File oldFile = new java.io.File(filePath);
        if (!oldFile.exists()) {
            throw new IllegalArgumentException("File to update does not exist on disk");
        }
        oldFile.delete();

        String uploadDir = "./uploads";
        java.io.File uploadDirectory = new java.io.File(uploadDir);
        if (!uploadDirectory.exists() && !uploadDirectory.mkdirs()) {
            throw new RuntimeException("Failed to create upload directory: " + uploadDir);
        }
        return uploadDirectory;
    }


    @Transactional(rollbackFor = Exception.class)
    public File updateFileOnS3(Long id, MultipartFile newFile) {
        File file = findById(id);
        String oldFileUrl = file.getPath();
        String fileKey = oldFileUrl.substring(oldFileUrl.lastIndexOf("/") + 1);

        FileHandler.deleteFromS3(fileKey);
        String newFileUrl = FileHandler.uploadToS3(newFile);

        file.setPath(newFileUrl);
        file.setOriginalTitle(newFile.getOriginalFilename());
        return fileRepository.save(file);
    }

    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        File file = findById(id);
        FileHandler.deleteFile(file.getPath());
        fileRepository.deleteById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteFromS3(Long id) {
        File file = findById(id);
        String fileUrl = file.getPath();
        String fileKey = fileUrl.substring(fileUrl.lastIndexOf("/") + 1);

        FileHandler.deleteFromS3(fileKey);
        fileRepository.deleteById(id);
    }
}
