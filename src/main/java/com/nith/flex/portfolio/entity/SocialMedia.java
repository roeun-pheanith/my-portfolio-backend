package com.nith.flex.portfolio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "social_medias")
public class SocialMedia extends AuditEntity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String platformName;
	
	private String url;
	
	private String iconFileName;
	
	@Column(unique = true)
	private String storedIconFileName;
	
	private String iconFileType;
	
}
