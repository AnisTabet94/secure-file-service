package com.praxedo.secure_file_service.controller;

import com.praxedo.secure_file_service.dto.StoredFileResponse;
import com.praxedo.secure_file_service.entity.StoredFile;
import com.praxedo.secure_file_service.mapper.FileMapper;
import com.praxedo.secure_file_service.service.FileService;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping
    public ResponseEntity<StoredFileResponse> upload(@RequestParam("file") MultipartFile file) throws Exception {

        StoredFile saved = fileService.upload(file);
        return ResponseEntity.ok(FileMapper.toDto(saved));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable UUID id) throws Exception {

        Resource resource = fileService.download(id);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\""
                                + resource.getFilename()
                                + "\""
                )
                .body(resource);
    }

    @GetMapping
    public ResponseEntity<List<StoredFileResponse>> findAll() {

        return ResponseEntity.ok(
                fileService.findAll()
                        .stream()
                        .map(FileMapper::toDto)
                        .toList()
        );
    }

}
