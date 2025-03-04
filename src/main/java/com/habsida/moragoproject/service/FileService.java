package com.habsida.moragoproject.service;

import com.habsida.moragoproject.exceptions.FileNotFoundException;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.repository.FileRepository;
import com.habsida.moragoproject.utils.FileHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
        String filePath = fileHandler.handleFileUpload(multipartFile, useS3);
        File fileEntity = new File(multipartFile.getOriginalFilename(), multipartFile.getContentType(), filePath);
        return fileRepository.save(fileEntity);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public File updateFile(Long id, MultipartFile newFile, boolean useS3) {
        File file = findById(id);
        String newFilePath = fileHandler.handleFileUpload(newFile, useS3);
        fileHandler.deleteFile(file.getPath(), useS3);
        file.setPath(newFilePath);
        file.setOriginalTitle(newFile.getOriginalFilename());
        file.setUpdatedAt(Instant.now());
        return fileRepository.save(file);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void delete(Long id, boolean useS3) {
        File file = findById(id);
        fileHandler.deleteFile(file.getPath(), useS3);
        fileRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public File findById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new FileNotFoundException("File not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public PageResponseDto<File> findAll(Pageable pageable) {
        Page<File> files = fileRepository.findAll(pageable);
        return new PageResponseDto<>(files);
    }

}
