package com.example.note.application.service;

import com.example.note.domain.model.Note;
import com.example.note.domain.repository.NoteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class NoteService {
    private final NoteRepository noteRepository;
    @Transactional
    public Note create(String title, String content){
        LocalDateTime now= LocalDateTime.now();
        Note note=Note.builder().title(title).content(content).createdAt(now).updatedAt(now).build();
        return noteRepository.save(note);
    }
    public Note get(Long id){
        return noteRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Note not found: "+id));
    }
    public List<Note> getAll(){
        return noteRepository.findAll();
    }
}
