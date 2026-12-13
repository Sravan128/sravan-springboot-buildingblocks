package com.stacksimplify.restservices.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.stacksimplify.restservices.dtos.UserMsDto;
import com.stacksimplify.restservices.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
	
	//User to userDto;
	
	@Mapping(source="email", target ="emailAddress")
	UserMsDto userToUserMsDto(User user);
	
	//List
	
	List<UserMsDto> usersToUserMsdtos(List<User> users);
	
	
}
