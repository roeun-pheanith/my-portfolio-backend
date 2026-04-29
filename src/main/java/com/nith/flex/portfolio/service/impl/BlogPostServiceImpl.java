package com.nith.flex.portfolio.service.impl;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.BlogPostRequestDto;
import com.nith.flex.portfolio.dto.BlogPostResponseDto;
import com.nith.flex.portfolio.entity.BlogPost;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.mapper.BlogPostMapper;
import com.nith.flex.portfolio.repository.BlogPostRepository;
import com.nith.flex.portfolio.repository.TagRepository;
import com.nith.flex.portfolio.service.BlogPostService;
import com.nith.flex.portfolio.service.FileStorageServiceV1;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BlogPostServiceImpl implements BlogPostService {

	private final BlogPostRepository blogPostRepository;
	private final BlogPostMapper blogPostMapper;
	private final TagRepository tagRepository;
	private final FileStorageServiceV1 fileStorageServiceV1;

	@Override
	public BlogPostResponseDto create(BlogPostRequestDto reqDto, MultipartFile thumbnail) {
		BlogPost post = blogPostMapper.toBlogPost(reqDto);

		post.setSlug(generateSlug(reqDto.getTitle()));

		if (thumbnail != null && !thumbnail.isEmpty()) {
			
			String storedName = fileStorageServiceV1.saveFile(thumbnail, "blog_post_images");
			post.setStoredThumbnailName(storedName);
			post.setThumbnailName(thumbnail.getOriginalFilename());
			post.setThumbnailType(thumbnail.getContentType());
		}

		if (reqDto.getTagNames() != null) {
			post.setTags(tagRepository.findByNameIn(reqDto.getTagNames()).stream().collect(Collectors.toSet()));
		}

		return blogPostMapper.toBlogPostResponseDto(blogPostRepository.save(post));
	}

	@Override
	public List<BlogPostResponseDto> getAll() {
		return blogPostRepository.findAll().stream().map(bp -> blogPostMapper.toBlogPostResponseDto(bp))
				.collect(Collectors.toList());

	}

	@Override
	public List<BlogPostResponseDto> getAllPublished() {
		return blogPostRepository.findByIsPublishedTrueOrderByPublishedAtDesc().stream()
				.map(blogPostMapper::toBlogPostResponseDto).collect(Collectors.toList());

	}

	@Override
	public BlogPostResponseDto getBySlug(String slug) {
		BlogPost post = blogPostRepository.findBySlug(slug).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,
				"Slug with name = %s was not found".formatted(slug), "404"));
		return blogPostMapper.toBlogPostResponseDto(post);

	}

	@Override
	public List<BlogPostResponseDto> getByTag(String tagName) {
		return blogPostRepository.findByTagsName(tagName).stream().map(blogPostMapper::toBlogPostResponseDto)
				.collect(Collectors.toList());

	}

	@Override
	public BlogPostResponseDto update(Long id, BlogPostRequestDto reqDto, MultipartFile thumbnail) {
		BlogPost blogPost = getById(id);
		blogPost.setTitle(reqDto.getTitle());
		blogPost.setContent(reqDto.getContent());
		blogPost.setExcerpt(reqDto.getExcerpt());
		blogPost.setIsPublished(reqDto.getIsPublished());
		if (reqDto.getTitle() != null && !reqDto.getTitle().isEmpty()) {
			if (!blogPost.getIsPublished()) {
				blogPost.setSlug(generateSlug(reqDto.getTitle()));
			}
		}
		
		if(Boolean.TRUE.equals(blogPost.getIsPublished()) && blogPost.getPublishedAt() == null) {
			blogPost.setPublishedAt(LocalDateTime.now());
		}

		if (thumbnail != null && !thumbnail.isEmpty()) {
			System.out.println("thumbnail worked!");
			if (blogPost.getThumbnailName() != null) {
				fileStorageServiceV1.deleteFile(blogPost.getStoredThumbnailName(), "blog_post_images");
				System.out.println("delete thumbnail worked!");
			}
			String storedName = fileStorageServiceV1.saveFile(thumbnail, "blog_post_images");
			blogPost.setStoredThumbnailName(storedName);
			blogPost.setThumbnailName(thumbnail.getOriginalFilename());
			blogPost.setThumbnailType(thumbnail.getContentType());
		}
		if (reqDto.getTagNames() != null) {
			blogPost.setTags(new HashSet<>(tagRepository.findByNameIn(reqDto.getTagNames())));
		}
		return blogPostMapper.toBlogPostResponseDto(blogPostRepository.save(blogPost));
	}

	@Override
	public void togglePublishStatus(Long id) {

		BlogPost post = getById(id);
		boolean newStatus = !post.getIsPublished();

		if (newStatus && post.getPublishedAt() == null) {
			post.setPublishedAt(LocalDateTime.now());
		}
		post.setIsPublished(newStatus);
		blogPostRepository.save(post);

	}

	@Override
	public void delete(Long id) {
		BlogPost post = getById(id);
		if (post.getStoredThumbnailName() != null && !post.getStoredThumbnailName().isEmpty()) {
			fileStorageServiceV1.deleteFile(post.getStoredThumbnailName(), "blog_post_images");
		}
		blogPostRepository.delete(post);

	}
	
	@Override
	public void incrementViewCount(String slug) {
		Integer updateCount = blogPostRepository.incrementViewsBySlug(slug);
		if(updateCount == 0) {
			throw new ApiException(HttpStatus.NOT_FOUND, "Blog with slug = %s was not found.".formatted(slug), "404");
		}
	}

	private BlogPost getById(Long id) {
		return blogPostRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,
				"Blog post with id=%d was not found.".formatted(id), "404"));
	}

	private String generateSlug(String title) {

		return title.toLowerCase().replaceAll("[^a-z0-9\\s]", "").replaceAll("\\s+", "-");
	}

}
