package com.project.tracking.mapper;

import com.project.tracking.dto.UserRequest;
import com.project.tracking.dto.UserResponse;
import com.project.tracking.entity.Users;

public class UserMapper {

  public static Users toEntity(UserRequest userRequest) {
    Users user = new Users();
    user.setId(userRequest.getId());
    user.setFirstName(userRequest.getFirstName());
    user.setLastName(userRequest.getLastName());
    user.setEmail(userRequest.getEmail());
    user.setPasswordHash(userRequest.getPasswordHash());
    user.setActive(userRequest.getActive() != null ? userRequest.getActive() : true);
    user.setDateOfBirth(userRequest.getDateOfBirth());
    return user;
  }

  public static UserResponse toResponse(Users user) throws Exception {
    if (user == null) {
      throw new Exception("No User Data");
    }
    return UserResponse.builder()
        .id(user.getId())
        .firstName(user.getFirstName())
        .lastName(user.getLastName())
        .email(user.getEmail())
        .dateOfBirth(user.getDateOfBirth())
        .active(user.getActive())
        .build();
  }
}
