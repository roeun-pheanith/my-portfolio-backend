package com.nith.flex.portfolio.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ContactResponseDto {
	private Long id;
	private String email;
	private String subject;
	private String message;
	private LocalDate createdAt;
}
