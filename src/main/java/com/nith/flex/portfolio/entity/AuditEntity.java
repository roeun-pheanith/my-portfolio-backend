package com.nith.flex.portfolio.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
@Getter
@Setter
public abstract class AuditEntity {
	@CreatedDate
	@JsonIgnore
	private LocalDateTime createdAt;
	@LastModifiedDate
	@JsonIgnore
	private LocalDateTime updatedAt;
	@CreatedBy
	@JsonIgnore
	private String userCreate;
	@LastModifiedBy
	@JsonIgnore
	private String userUpdate;
}
