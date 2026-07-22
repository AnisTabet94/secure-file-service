package com.praxedo.secure_file_service.service;

import com.praxedo.secure_file_service.config.FileStorageConfig;
import com.praxedo.secure_file_service.entity.FileStatus;
import com.praxedo.secure_file_service.entity.StoredFile;
import com.praxedo.secure_file_service.exception.FileNotAvailableException;
import com.praxedo.secure_file_service.repository.StoredFileRepository;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


@Service
public class FileService {

    private final StoredFileRepository repository;
    private final AntivirusService antivirusService;
    private final Path uploadDir;

    public FileService(StoredFileRepository repository, AntivirusService antivirusService,
                       FileStorageConfig fileStorageConfig) {
        this.repository = repository;
        this.antivirusService = antivirusService;
        this.uploadDir = Paths.get(fileStorageConfig.getUploadDir());
    }

    public StoredFile upload(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        StoredFile storedFile = new StoredFile();

        String originalFilename = Paths
                .get(Objects.requireNonNull(file.getOriginalFilename()))
                .getFileName()
                .toString();

        String filename = UUID.randomUUID() + "_" + originalFilename;

        Path destination = uploadDir.resolve(filename);

        try (var inputStream = file.getInputStream()) {

            Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);

        }

        storedFile.setFileName(filename);

        storedFile.setPath(destination.toString());

        storedFile.setSize(file.getSize());

        FileStatus scanResult = antivirusService.scan(destination);

        storedFile.setStatus(scanResult);

        return repository.save(storedFile);
    }

    public Resource download(UUID id) throws Exception {

        StoredFile storedFile = repository.findById(id)
                        .orElseThrow(() -> new FileNotAvailableException("File not found"));

        if (storedFile.getStatus() != FileStatus.CLEAN) {

            throw new FileNotAvailableException("File has not passed antivirus validation");
        }

        Path path = Paths.get(storedFile.getPath());

        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists()) {

            throw new RuntimeException( "File does not exist" );
        }

        return resource;
    }

    public List<StoredFile> findAll() {
        return repository.findAll();
    }

}
