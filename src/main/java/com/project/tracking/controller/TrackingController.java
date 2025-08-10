package com.project.tracking.controller;

import com.project.tracking.dto.UserRequest;
import com.project.tracking.dto.UserResponse;
import com.project.tracking.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tracking")
public class TrackingController {
  private static final Logger logger = LoggerFactory.getLogger(TrackingController.class);

  private final UserService userService;

  public TrackingController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping
  private ResponseEntity<String> testing() {
    logger.info("Tracking endpoint accessed");
    return ResponseEntity.ok("Hello");
  }

  @PostMapping
  private ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest) throws Exception {
    UserResponse user = userService.createUser(userRequest);
    return new ResponseEntity<>(user, HttpStatus.CREATED);
  }
}
