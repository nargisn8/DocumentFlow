package com.documentflow.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String filePath;
    private String uploaderEmail;
    private String approverEmail;
    private LocalDateTime updatedAt;
    @Column(length = 1000)
    private String auditLog = "";
    @Enumerated(EnumType.STRING)
    private DocumentStatus status = DocumentStatus.SUBMITTED;

    private LocalDateTime createdAt = LocalDateTime.now();
}