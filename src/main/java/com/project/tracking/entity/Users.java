package com.project.tracking.entity;

import com.project.tracking.entity.common.AuditMetaData;
import jakarta.persistence.*;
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
@Entity
@Table(name = "users")
public class Users {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id", nullable = false)
  private UUID id;

  @Column(name = "first_name", updatable = false, nullable = false)
  private String firstName;

  @Column(name = "last_name", nullable = false)
  private String lastName;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "password_hash", nullable = false, unique = true)
  private String passwordHash;

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "date_of_birth")
  private LocalDate dateOfBirth;

  @Embedded @Builder.Default private AuditMetaData auditMetaData = new AuditMetaData();
}
