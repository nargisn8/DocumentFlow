package com.documentflow.service;

import com.documentflow.entity.Document;
import com.documentflow.entity.DocumentStatus;
import com.documentflow.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final MessageChannel documentSubmissionChannel;

    private final String uploadDir = "uploads/";

    public Document uploadDocument(MultipartFile file, String approverEmail) throws IOException {
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String fileName = file.getOriginalFilename();
        File destinationFile = new File(dir.getAbsolutePath() + File.separator + fileName);

        file.transferTo(destinationFile);

        Document doc = new Document();
        doc.setTitle(fileName);
        doc.setFilePath(destinationFile.getAbsolutePath());
        doc.setApproverEmail(approverEmail);
        doc.setStatus(DocumentStatus.SUBMITTED);
        doc.setUpdatedAt(LocalDateTime.now());
        doc.setAuditLog("[" + LocalDateTime.now() + "] Sənəd yükləndi.");

        Document saved = documentRepository.save(doc);
        documentSubmissionChannel.send(MessageBuilder.withPayload(saved).build());
        return saved;
    }

    public void approveDocument(Long id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sənəd tapılmadı!"));

        doc.setStatus(DocumentStatus.APPROVED);
        doc.setUpdatedAt(LocalDateTime.now());
        doc.setAuditLog(doc.getAuditLog() + "\n[" + LocalDateTime.now() + "] Təsdiqləndi.");

        documentRepository.save(doc);
        System.out.println("--- Audit: Sənəd təsdiqləndi ---");
    }

    public void rejectDocument(Long id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sənəd tapılmadı!"));

        doc.setStatus(DocumentStatus.REJECTED);
        doc.setUpdatedAt(LocalDateTime.now());
        doc.setAuditLog(doc.getAuditLog() + "\n[" + LocalDateTime.now() + "] İmtina edildi.");

        documentRepository.save(doc);
        System.out.println("--- Audit: Sənəddən imtina edildi ---");
    }
}