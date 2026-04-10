package com.nith.flex.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nith.flex.portfolio.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {
	
}
