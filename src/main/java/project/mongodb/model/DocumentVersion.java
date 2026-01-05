package project.mongodb.model;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "document_versions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@CompoundIndex(def = "{'documentId': 1, 'version': -1}", unique = true)
public class DocumentVersion {
    @Id
    private String id;
    private Long documentId;
    private Integer version;
    private String title;
    private String content;
    private LocalDateTime timestamp;
    private String changedBy;
}