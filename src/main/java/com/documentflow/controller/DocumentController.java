package com.documentflow.controller;

import com.documentflow.entity.Document;
import com.documentflow.repository.DocumentRepository;
import com.documentflow.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.v3.oas.annotations.Operation;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;
    private final DocumentRepository documentRepository;

    @GetMapping
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    @Operation(
            summary = "Yeni sənəd yüklə",
            description = "Sənədi sistemə yükləyir, bazaya qeyd edir və təsdiqləyən şəxsə avtomatik email bildirişi göndərir."
    )
    @PostMapping("/upload")
    public ResponseEntity<String> handleFileUpload(@RequestParam("file") MultipartFile file,
                                                   @RequestParam("approverEmail") String email) throws IOException {
        documentService.uploadDocument(file, email);
        return ResponseEntity.ok("Fayl uğurla yükləndi!");
    }

    @Operation(
            summary = "Sənədi təsdiqlə",
            description = "Verilmiş ID-yə əsasən sənədi tapır, statusunu 'APPROVED' edir və audit tarixçəsini yeniləyir."
    )
    @PostMapping("/{id}/approve")
    public ResponseEntity<String> approve(@PathVariable Long id) {
        documentService.approveDocument(id);
        return ResponseEntity.ok("Sənəd (ID: " + id + ") uğurla təsdiqləndi!");
    }

    // İmtina
    @PostMapping("/{id}/reject")
    public ResponseEntity<String> reject(@PathVariable Long id) {
        documentService.rejectDocument(id);
        return ResponseEntity.ok("Sənəddən (ID: " + id + ") imtina edildi!");
    }
}