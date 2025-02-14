package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.FileDto;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.repository.FileRepository;
import com.habsida.moragoproject.utils.FileHandler;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.io.FilenameUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;
    private final FileHandler fileHandler;

    private File createFileEntity(String originalTitle, String type, String path) {
        File fileEntity = new File();
        fileEntity.setOriginalTitle(originalTitle);
        fileEntity.setType(type);
        fileEntity.setPath(path);
        return fileRepository.save(fileEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    public File uploadFile(MultipartFile multipartFile) throws IOException {
        String filePath = fileHandler.saveFileLocally(multipartFile);
        return createFileEntity(multipartFile.getOriginalFilename(), multipartFile.getContentType(), filePath);
    }

    @Transactional(rollbackFor = Exception.class)
    public File uploadFileToS3(MultipartFile multipartFile) throws IOException {
        String fileUrl = fileHandler.uploadToS3(multipartFile);
        return createFileEntity(multipartFile.getOriginalFilename(), multipartFile.getContentType(), fileUrl);
    }

    @Transactional(readOnly = true)
    public File findById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "File not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<File> findAll() {
        return fileRepository.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    public File updateFile(FileDto fileDto) {
        File file = findById(fileDto.getId());
        java.io.File uploadDirectory = getUploadDirectory();

        String originalFileName = fileDto.getOriginalTitle();
        String fileExtension = FilenameUtils.getExtension(originalFileName);
        if (fileExtension.isEmpty()) {
            throw new IllegalArgumentException("Invalid file name: no extension found");
        }

        String uniqueFileName = UUID.randomUUID() + "." + fileExtension;
        java.io.File savedFile = new java.io.File(uploadDirectory, uniqueFileName);

        try (OutputStream os = new BufferedOutputStream(new FileOutputStream(savedFile))) {
            os.write(fileDto.getFileBytes());
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }

        new java.io.File(file.getPath()).delete();

        file.setOriginalTitle(originalFileName);
        file.setPath(savedFile.getAbsolutePath());
        return fileRepository.save(file);
    }

    private static java.io.File getUploadDirectory() {
        String uploadDir = "./uploads";
        java.io.File uploadDirectory = new java.io.File(uploadDir);
        if (!uploadDirectory.exists() && !uploadDirectory.mkdirs()) {
            throw new RuntimeException("Failed to create upload directory: " + uploadDir);
        }
        return uploadDirectory;
    }

    @Transactional(rollbackFor = Exception.class)
    public File updateFileOnS3(Long id, MultipartFile newFile) throws IOException, URISyntaxException {
        File file = findById(id);
        String oldFileUrl = file.getPath();

        String newFileUrl = fileHandler.uploadToS3(newFile);

        String fileKey = new URI(oldFileUrl).getPath().substring(oldFileUrl.lastIndexOf("/") + 1);
        fileHandler.deleteFromS3(fileKey);

        file.setPath(newFileUrl);
        file.setOriginalTitle(newFile.getOriginalFilename());
        return fileRepository.save(file);
    }

    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        File file = findById(id);
        FileHandler.deleteFromLocal(file.getPath());
        fileRepository.deleteById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteFromS3(Long id) throws URISyntaxException {
        File file = findById(id);
        String fileUrl = file.getPath();

        String fileKey = new URI(fileUrl).getPath().substring(fileUrl.lastIndexOf("/") + 1);
        fileHandler.deleteFromS3(fileKey);

        fileRepository.deleteById(id);
    }
}
