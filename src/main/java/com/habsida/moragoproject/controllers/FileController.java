package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.PageRequestDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.File;
import com.habsida.moragoproject.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<File> uploadFile(@RequestParam("file") MultipartFile file,
                                           @RequestParam("useS3") boolean useS3) {
        try {
            File uploadedFile = fileService.uploadFile(file, useS3);
            return ResponseEntity.ok(uploadedFile);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<File> updateFile(@PathVariable Long id,
                                           @RequestParam("file") MultipartFile newFile,
                                           @RequestParam("useS3") boolean useS3) {
        try {
            File updatedFile = fileService.updateFile(id, newFile, useS3);
            return ResponseEntity.ok(updatedFile);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> deleteFile(@PathVariable Long id, @RequestParam("useS3") boolean useS3) {
        try {
            fileService.delete(id, useS3);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<File> getFile(@PathVariable Long id) {
        try {
            File file = fileService.findById(id);
            return ResponseEntity.ok(file);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<File>> getAllFiles(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(fileService.findAll(pageable));
    }
}