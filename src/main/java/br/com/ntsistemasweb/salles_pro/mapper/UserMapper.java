package br.com.ntsistemasweb.salles_pro.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.com.ntsistemasweb.salles_pro.dto.request.CreateUserRequest;
import br.com.ntsistemasweb.salles_pro.dto.response.UserResponse;
import br.com.ntsistemasweb.salles_pro.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tenant", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "avatar", ignore = true)
    @Mapping(target = "lastLogin", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User toEntity(CreateUserRequest request);

    @Mapping(target = "tenantId", source = "tenant.id")
    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);
}
