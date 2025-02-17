package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.FileDto;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    @GetMapping
    public List<File> getAllFiles() {
        return fileService.findAll();
    }

    @GetMapping("/{id}")
    public File getFileById(@PathVariable Long id) {
        return fileService.findById(id);
    }

    @PostMapping("/new")
    public File uploadFile(MultipartFile file) throws IOException {
        return fileService.uploadFile(file);
    }

    @PutMapping("/{id}")
    public File updateFile(FileDto fileDto) {
        return fileService.updateFile(fileDto);
    }

    @DeleteMapping("/{id}")
    public void deleteFileById(@PathVariable Long id) {
        fileService.delete(id);
    }
}
