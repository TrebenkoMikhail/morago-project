
package com.habsida.moragoproject.service;

import com.habsida.moragoproject.exceptions.FileDeleteException;
import com.habsida.moragoproject.exceptions.FileNotFoundException;
import com.habsida.moragoproject.exceptions.FileUploadException;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.repository.FileRepository;
import com.habsida.moragoproject.utils.FileHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;
    private final FileHandler fileHandler;

    @Transactional
    public File uploadFile(MultipartFile multipartFile, boolean useS3) {
        validateFile(multipartFile);

        String filePath = handleFileUpload(multipartFile, useS3);
        File fileEntity = new File(multipartFile.getOriginalFilename(), multipartFile.getContentType(), filePath);
        return fileRepository.save(fileEntity);
    }

    private void validateFile(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            throw new FileUploadException("File is empty");
        }
    }

    private String handleFileUpload(MultipartFile multipartFile, boolean useS3) {
        try {
            if (useS3) {
                return fileHandler.uploadToS3(multipartFile);
            } else {
                return fileHandler.saveFileLocally(multipartFile);
            }
        } catch (Exception e) {
            throw new FileUploadException("Error uploading file", e);
        }
    }

    public File findById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new FileNotFoundException("File not found with id: " + id));
    }

    public List<File> findAll() {
        return fileRepository.findAll();
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public File updateFile(Long id, MultipartFile newFile, boolean useS3) {
        File file = findById(id);
        String newFilePath = handleFileUpload(newFile, useS3);
        deleteFile(file, useS3);
        file.setPath(newFilePath);
        file.setOriginalTitle(newFile.getOriginalFilename());
        file.setUpdatedAt(Instant.now());
        return fileRepository.save(file);
    }

    private void deleteFile(File file, boolean useS3) {
        try {
            if (useS3) {
                fileHandler.deleteFromS3(file.getPath());
            } else {
                fileHandler.deleteFromLocal(file.getPath());
            }
        } catch (Exception e) {
            throw new FileDeleteException("Error deleting file", e);
        }
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void delete(Long id, boolean useS3) {
        File file = findById(id);
        deleteFile(file, useS3);
        fileRepository.deleteById(id);
    }
}

