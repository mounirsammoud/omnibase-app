package fr.omnilog.omnibase_api.user.dto;

import lombok.Data;

import java.io.File;

@Data
public class FileDto {
    private String fileName;
    private String extension;
    private String fileBase64;
}
