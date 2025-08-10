package com.project.tracking.service;

import com.project.tracking.dto.UserRequest;
import com.project.tracking.dto.UserResponse;

public interface UserService {
  UserResponse createUser(UserRequest userRequest) throws Exception;
}
