package com.nith.flex.portfolio.controller;

import java.io.IOException;
import java.nio.file.Files;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nith.flex.portfolio.service.FileStorageServiceV1;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {
	
//	private final FileStorageServiceV1 fileStorageServiceV1;
//	
//	@GetMapping("/{subFolder}/{fileName:.+}")
//	public ResponseEntity<Resource> getFile(@PathVariable String subFolder,@PathVariable String fileName ){
//		Resource resource = fileStorageServiceV1.getFileResource(fileName, subFolder);
//		
//		String contentType = "application/octet-stream";
//		try {
//			contentType = Files.probeContentType(resource.getFile().toPath());
//		}catch (IOException e) {
//			throw new RuntimeException("Something went wrong...");
//		}
//		
//		return ResponseEntity.ok()
//						.contentType(MediaType.parseMediaType(contentType))
//						.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
//						.body(resource);
//	}
}
