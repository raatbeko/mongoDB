package project.mongodb.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import project.mongodb.model.DocumentVersion;
import project.mongodb.model.MainDocument;
import project.mongodb.repository.DocumentVersionRepository;
import project.mongodb.utils.DiffUtil;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class VersioningService {

    DocumentVersionRepository versionRepo;

    public void saveVersion(MainDocument doc, Integer version, String changedBy) {
        DocumentVersion ver = new DocumentVersion();
        ver.setDocumentId(doc.getId());
        ver.setVersion(version);
        ver.setTitle(doc.getTitle());
        ver.setContent(doc.getContent());
        ver.setTimestamp(LocalDateTime.now());
        ver.setChangedBy(changedBy);
        versionRepo.save(ver);
    }

    public Integer getNextVersion(Long documentId) {
        return versionRepo.findByDocumentIdOrderByVersionDesc(documentId)
                .stream()
                .findFirst()
                .map(v -> v.getVersion() + 1)
                .orElse(1);
    }

    public List<DocumentVersion> getHistory(Long documentId) {
        return versionRepo.findByDocumentIdOrderByVersionDesc(documentId);
    }

    public String getDiff(Long docId, Integer v1, Integer v2) {
        DocumentVersion ver1 = versionRepo.findByDocumentIdAndVersion(docId, v1).orElseThrow();
        DocumentVersion ver2 = versionRepo.findByDocumentIdAndVersion(docId, v2).orElseThrow();
        return DiffUtil.simpleDiff(ver1.getContent(), ver2.getContent());
    }
}