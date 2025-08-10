package com.project.tracking.entity.common;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.time.Instant;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Embeddable
public class AuditMetaData {

  @CreationTimestamp
  @Column(
      name = "created_at",
      nullable = false,
      updatable = false,
      columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
  private Instant createdAt;

  @UpdateTimestamp
  @Column(
      name = "modified_at",
      nullable = false,
      updatable = true,
      columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
  private Instant modifiedAt;
}
