package com.nith.flex.portfolio.mapper;

import org.springframework.beans.factory.annotation.Value;

public abstract class BaseMapper {
	
	@Value("${file.display-url}")
	protected String baseFileUrl;
}
