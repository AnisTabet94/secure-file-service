package com.praxedo.secure_file_service.mapper;

import com.praxedo.secure_file_service.dto.StoredFileResponse;
import com.praxedo.secure_file_service.entity.StoredFile;

public class FileMapper {

    public static StoredFileResponse toDto(StoredFile file){

        return new StoredFileResponse(
                file.getId(),
                file.getFileName(),
                file.getSize(),
                file.getStatus(),
                file.getCreatedAt()
        );
    }
}
