package com.example.note.presentation.web;

import com.example.note.application.service.NoteService;
import com.example.note.presentation.dto.NoteCreateRequest;
import com.example.note.presentation.dto.NoteResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService noteService;

    // 노트 생성
    @PostMapping
    public ResponseEntity<NoteResponse> create(@RequestBody @Valid NoteCreateRequest request) {
        var created = noteService.create(request.title(), request.content());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(NoteResponse.from(created));
    }

    // 단건 조회
    @GetMapping("/{id}")
    public NoteResponse get(@PathVariable Long id) {
        return NoteResponse.from(noteService.get(id));
    }

    // 전체 조회
    @GetMapping
    public List<NoteResponse> getAll() {
        return noteService.getAll().stream()
                .map(NoteResponse::from)
                .toList();
    }
}
