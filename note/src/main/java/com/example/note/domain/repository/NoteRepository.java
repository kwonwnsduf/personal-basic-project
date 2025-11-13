package com.example.note.domain.repository;

import com.example.note.domain.model.Note;

import java.util.List;
import java.util.Optional;

public interface NoteRepository {
    Note save(Note note);
    Optional<Note> findById(Long id);
    List<Note> findAll();


    boolean existsById(Long id);

    void deleteById(Long id);
}
