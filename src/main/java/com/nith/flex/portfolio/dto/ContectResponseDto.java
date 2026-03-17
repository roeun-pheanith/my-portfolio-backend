package com.nith.flex.portfolio.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ContectResponseDto {
	
	private Long id;
	private String name;
	private String email;
	private String subject;
	private String message;
	private Boolean isRead;
	private LocalDateTime createdAt;
}
