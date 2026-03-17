package com.nith.flex.portfolio.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageServiceV1 {
	
	String saveFile(MultipartFile file, String subFolder);
	void deleteFile(String fileName, String subFolder);
	Resource getFileResource(String fileName, String subFolder);
}
