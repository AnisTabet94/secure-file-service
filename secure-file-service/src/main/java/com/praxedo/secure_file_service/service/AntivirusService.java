package com.praxedo.secure_file_service.service;

import com.praxedo.secure_file_service.entity.FileStatus;
import org.springframework.stereotype.Service;

import java.nio.file.Path;

@Service
public class AntivirusService {

    private final ClamAvService clamAvService;

    public AntivirusService(ClamAvService clamAvService) {
        this.clamAvService = clamAvService;
    }

    public FileStatus scan(Path file) {
        return clamAvService.scan(file);

    }


}
