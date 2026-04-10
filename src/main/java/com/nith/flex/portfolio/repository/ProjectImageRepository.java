package com.nith.flex.portfolio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nith.flex.portfolio.entity.ProjectImage;

public interface ProjectImageRepository extends JpaRepository<ProjectImage, Long>{
	
}
