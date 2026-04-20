package com.nith.flex.portfolio.service.impl;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.service.FileStorageServiceV1;

@Service
public class FileStorageServiceImpl implements FileStorageServiceV1 {

	@Value("${file.upload-dir}")
	private String uploadDir;// upload directory

	@Override
	public String saveFile(MultipartFile file, String subFolder) {

		try {
			Path uploadPath = Paths.get(uploadDir).resolve(subFolder);
			if (!Files.exists(uploadPath)) {
				Files.createDirectories(uploadPath);
			}
			String originFileName = StringUtils.cleanPath(file.getOriginalFilename());
			String fileName = UUID.randomUUID().toString() + "_" + originFileName;

			Path filePath = uploadPath.resolve(fileName);
			Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
			return fileName;
		} catch (IOException e) {
			throw new RuntimeException("Can Save File: " + e.getMessage());
		}

	}

	@Override
	public void deleteFile(String fileName, String subFolder) {
		try {
			Path filePath = Paths.get(uploadDir).resolve(subFolder).resolve(fileName);
			if (Files.exists(filePath)) {

				Files.deleteIfExists(filePath);
			}
		} catch (IOException e) {
			throw new RuntimeException("File does not exist : " + e.getMessage());
		}

	}

	@Override
	public Resource getFileResource(String fileName, String subFolder) {
		try {
			Path filePath = Paths.get(uploadDir).resolve(subFolder).resolve(fileName);
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists() || resource.isReadable()) {
				return resource;
			} else {
				throw new RuntimeException("Resource with name= %s found.".formatted(fileName));
			}

		} catch (MalformedURLException e) {
			throw new RuntimeException("Something went wrong...");
		}
	}

}
