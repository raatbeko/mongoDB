package project.mongodb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.mongodb.model.MainDocument;

public interface MainDocumentRepository extends JpaRepository<MainDocument, Long> {
}
