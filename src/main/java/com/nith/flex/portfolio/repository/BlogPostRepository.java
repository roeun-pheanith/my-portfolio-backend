package com.nith.flex.portfolio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.nith.flex.portfolio.entity.BlogPost;

public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    List<BlogPost> findByIsPublishedTrueOrderByPublishedAtDesc();
    Optional<BlogPost> findBySlugAndIsPublishedTrue(String slug);
    Optional<BlogPost> findBySlug(String slug);
    List<BlogPost> findByTagsName(String name);
    @Modifying
    @Transactional
    @Query("UPDATE BlogPost b SET b.viewCount = b.viewCount+1 WHERE b.slug= :slug")
    Integer incrementViewsBySlug(@Param("slug") String slug); 
}
