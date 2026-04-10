package com.nith.flex.portfolio.repository;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nith.flex.portfolio.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

	// Find all projects marked as featured, with pagination
	Page<Project> findByIsFeaturedTrue(Pageable pageable);

	Set<Project> findByIsFeaturedTrue();
}
