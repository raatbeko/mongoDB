package project.mongodb.service;

import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import project.mongodb.model.MainDocument;
import project.mongodb.repository.MainDocumentRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DocumentService {

    MainDocumentRepository mainRepo;
    VersioningService versioningService;

    @Transactional
    public MainDocument create(MainDocument doc) {
        doc.setUpdatedAt(LocalDateTime.now());
        MainDocument saved = mainRepo.save(doc);
        versioningService.saveVersion(saved, 1, "system"); // первая версия
        return saved;
    }

    @Transactional
    public MainDocument update(Long id, MainDocument update) {
        MainDocument existing = mainRepo.findById(id).orElseThrow();
        Integer nextVersion = versioningService.getNextVersion(id);

        // Обновляем основной
        existing.setTitle(update.getTitle());
        existing.setContent(update.getContent());
        existing.setUpdatedAt(LocalDateTime.now());
        mainRepo.save(existing);

        // Сохраняем версию в Mongo (dual write)
        versioningService.saveVersion(existing, nextVersion, "user");

        return existing;
    }
}
