package project.mongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import project.mongodb.model.DocumentVersion;

import java.util.List;
import java.util.Optional;

public interface DocumentVersionRepository extends MongoRepository<DocumentVersion, String> {
    List<DocumentVersion> findByDocumentIdOrderByVersionDesc(Long documentId);
    Optional<DocumentVersion> findByDocumentIdAndVersion(Long documentId, Integer version);
}