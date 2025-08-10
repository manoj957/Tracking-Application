package com.project.tracking.entity;

import com.project.tracking.entity.common.AuditMetaData;
import jakarta.persistence.*;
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
@Table(name = "roles")
public class Roles {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id", nullable = false)
  private UUID id;

  @Enumerated(EnumType.STRING)
  @Column(name = "role", nullable = false, updatable = true)
  private RoleType roleType;

  @Embedded @Builder.Default private AuditMetaData auditMetaData = new AuditMetaData();
}
