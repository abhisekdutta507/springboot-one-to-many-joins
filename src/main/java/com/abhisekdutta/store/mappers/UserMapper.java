package com.abhisekdutta.store.mappers;

import com.abhisekdutta.store.dtos.UserDto;
import com.abhisekdutta.store.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto from(User user);
}

