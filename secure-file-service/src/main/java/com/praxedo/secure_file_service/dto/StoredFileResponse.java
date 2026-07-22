package com.praxedo.secure_file_service.dto;

import com.praxedo.secure_file_service.entity.FileStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record StoredFileResponse(

    UUID id,
    String fileName,
    Long size,
    FileStatus status,
    LocalDateTime createdAt

) {}
