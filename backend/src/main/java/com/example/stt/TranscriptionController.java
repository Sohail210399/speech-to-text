package com.example.stt;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transcriptions")
public class TranscriptionController {

    private final TranscriptionRepository repo;

    public TranscriptionController(TranscriptionRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Transcription> list() {
        return repo.findAllByOrderByCreatedAtDesc();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transcription> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transcription create(@Valid @RequestBody Transcription body) {
        Transcription t = new Transcription();
        t.setTitle(body.getTitle());
        t.setText(body.getText());
        t.setLanguage(body.getLanguage());
        return repo.save(t);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transcription> update(@PathVariable Long id,
                                                @Valid @RequestBody Transcription body) {
        return repo.findById(id).map(t -> {
            t.setTitle(body.getTitle());
            t.setText(body.getText());
            t.setLanguage(body.getLanguage());
            return ResponseEntity.ok(repo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
