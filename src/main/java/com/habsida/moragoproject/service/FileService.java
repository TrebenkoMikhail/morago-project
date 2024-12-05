package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.FileDto;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.repository.FileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {
    private final FileRepository fileRepository;

    public File uploadFile(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        String uploadDir = "./uploads";
        java.io.File uploadDirectory = new java.io.File(uploadDir);

        if (!uploadDirectory.exists())
             {uploadDirectory.mkdirs();
                 throw new RuntimeException("Failed to create upload directory: " + uploadDir);
             }
        String originalFileName = multipartFile.getOriginalFilename();
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String uniqueFileName = UUID.randomUUID() + fileExtension;

        java.io.File savedFile = new java.io.File(uploadDirectory, uniqueFileName);

        try {
            OutputStream os = new BufferedOutputStream(new FileOutputStream(savedFile));
            os.write(multipartFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }
        File fileEntity = new File();
        fileEntity.setOriginalTitle(originalFileName);
        fileEntity.setType(multipartFile.getContentType());
        fileEntity.setPath(savedFile.getAbsolutePath());
        return fileRepository.save(fileEntity);
        }

    public File findById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("File not found with id: " + id));
    }

    public List<File> findAll() {
        return fileRepository.findAll();
    }

    public File updateFile(FileDto fileDto) {

        File file = findById(fileDto.getId());
        file.setOriginalTitle(fileDto.getOriginalTitle());
        file.setPath(fileDto.getPath());
        return fileRepository.save(file);
    }

    public void delete(Long id) {
        fileRepository.deleteById(id);
    }

}
