package com.project.tracking.service.impl;

import com.project.tracking.dto.UserRequest;
import com.project.tracking.dto.UserResponse;
import com.project.tracking.entity.Users;
import com.project.tracking.mapper.UserMapper;
import com.project.tracking.repository.UsersRepository;
import com.project.tracking.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserServiceImpl implements UserService {
  private final UsersRepository usersRepository;
  private final PasswordEncoder passwordEncoder;

  public UserServiceImpl(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
    this.usersRepository = usersRepository;
    this.passwordEncoder = passwordEncoder;
  }


  @Override
  public UserResponse createUser(UserRequest userRequest) throws Exception {
    Users user = UserMapper.toEntity(userRequest);
    user.setPasswordHash(passwordEncoder.encode(userRequest.getPasswordHash()));
    usersRepository.save(user);
    //usersRepository.flush();
    return UserMapper.toResponse(user);
  }
}
