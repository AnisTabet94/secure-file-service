package com.praxedo.secure_file_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity(name = "STORED_FILE")
@Data
public class StoredFile {

    @Id
    @GeneratedValue
    private UUID id;

    private String fileName;

    private String path;

    private long size;

    @Enumerated(EnumType.STRING)
    private FileStatus status;

    private LocalDateTime createdAt = LocalDateTime.now();

}
