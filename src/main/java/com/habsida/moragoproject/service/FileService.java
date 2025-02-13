package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.repository.FileRepository;
import com.habsida.moragoproject.utils.FileHandler;
import com.amazonaws.services.s3.AmazonS3;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;
    private final FileHandler fileHandler;
    private final AmazonS3 amazonS3;
    private final String s3BucketUrl;

    @Transactional
    public File uploadFile(MultipartFile multipartFile, boolean useS3) {
        String filePath = useS3 ? uploadToS3(multipartFile) : saveFileLocally(multipartFile);
        File fileEntity = new File(multipartFile.getOriginalFilename(), multipartFile.getContentType(), filePath);
        return fileRepository.save(fileEntity);
    }

    private String uploadToS3(MultipartFile multipartFile) {
        try {
            String fileName = fileHandler.uploadToS3(multipartFile);
            return s3BucketUrl + fileName;
        } catch (Exception e) {
            throw new RuntimeException("Error uploading file to S3", e);
        }
    }

    private String saveFileLocally(MultipartFile multipartFile) {
        try {
            return fileHandler.saveFileLocally(multipartFile);
        } catch (Exception e) {
            throw new RuntimeException("Error saving file locally", e);
        }
    }

    public File findById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found with id: " + id));
    }

    public List<File> findAll() {
        return fileRepository.findAll();
    }

    @Transactional
    public File updateFile(Long id, MultipartFile newFile, boolean useS3) {
        File file = findById(id);
        fileHandler.deleteFile(file.getPath(), useS3);
        String newFilePath = useS3 ? uploadToS3(newFile) : saveFileLocally(newFile);  // Загрузка нового файла
        file.setPath(newFilePath);
        file.setOriginalTitle(newFile.getOriginalFilename());
        return fileRepository.save(file);
    }

    @Transactional
    public void delete(Long id, boolean useS3) {
        File file = findById(id);
        fileHandler.deleteFile(file.getPath(), useS3);
        fileRepository.deleteById(id);
    }
}
