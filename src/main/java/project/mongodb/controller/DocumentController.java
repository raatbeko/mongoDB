package project.mongodb.controller;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;
import project.mongodb.model.DocumentVersion;
import project.mongodb.model.MainDocument;
import project.mongodb.service.DocumentService;
import project.mongodb.service.VersioningService;

import java.util.List;

@RestController
@RequestMapping("/documents")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DocumentController {

    DocumentService service;
    VersioningService versioningService;

    @PostMapping
    public MainDocument create(@RequestBody MainDocument doc) {
        return service.create(doc);
    }

    @PutMapping("/{id}")
    public MainDocument update(@PathVariable Long id, @RequestBody MainDocument doc) {
        return service.update(id, doc);
    }

    @GetMapping("/{id}/history")
    public List<DocumentVersion> history(@PathVariable Long id) {
        return versioningService.getHistory(id);
    }

    @GetMapping("/{id}/diff")
    public String diff(@PathVariable Long id,
                       @RequestParam Integer v1,
                       @RequestParam Integer v2) {
        return versioningService.getDiff(id, v1, v2);
    }
}
