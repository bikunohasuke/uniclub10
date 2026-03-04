package com.example.uniclub10.services.imp;

import com.example.uniclub10.services.FileServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileServicesImp implements FileServices {

    @Value("${upload.image}")
    private String root;

    @Override
    public void save(MultipartFile file) {
        try {
            Path rootPath = Paths.get(root);
            if (!Files.exists(rootPath)) {
                Files.createDirectories(rootPath);
            }

            Files.copy(file.getInputStream(), rootPath.resolve(file.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Resource load(String filename) {
        try {
            Path pathFile = Paths.get(root).resolve(filename);
            Resource resource = new UrlResource(pathFile.toUri());
            if (resource.exists()) {
                return resource;
            } else {
                throw new RuntimeException(filename);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
