package com.nith.flex.portfolio.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nith.flex.portfolio.dto.ContactRequestDto;
import com.nith.flex.portfolio.dto.ContactResponseDto;
import com.nith.flex.portfolio.entity.Contact;

@Mapper(componentModel = "spring")
public abstract class ContactMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "isRead", ignore= true)
	public abstract Contact toContact(ContactRequestDto contactRequestDto);

	public abstract ContactResponseDto toContactResponseDto(Contact contact);

}
