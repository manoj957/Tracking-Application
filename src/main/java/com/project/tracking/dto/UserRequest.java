package com.project.tracking.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {
  private UUID id;
  private String firstName;
  private String lastName;
  private String email;
  private String passwordHash;
  private Boolean active;
  private LocalDate dateOfBirth;
  private Instant createdAt;
  private Instant modifiedAt;
}
