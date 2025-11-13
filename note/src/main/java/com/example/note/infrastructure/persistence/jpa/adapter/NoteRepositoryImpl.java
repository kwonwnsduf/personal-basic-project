package com.example.note.infrastructure.persistence.jpa.adapter;

import com.example.note.domain.model.Note;
import com.example.note.domain.repository.NoteRepository;
import com.example.note.infrastructure.persistence.jpa.entity.NoteJpaEntity;
import com.example.note.infrastructure.persistence.jpa.mapper.NoteMapper;
import com.example.note.infrastructure.persistence.jpa.repository.SpringDataNoteJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class NoteRepositoryImpl implements NoteRepository {
    private final SpringDataNoteJpaRepository jpaRepository;
    @Override
    public Note save(Note note){
        NoteJpaEntity saved=jpaRepository.save(NoteMapper.toEntity(note));
        return NoteMapper.toDomain(saved);
    }


    @Override
    public Optional<Note> findById(Long id) {
        return jpaRepository.findById(id).map(NoteMapper::toDomain);
    }


    @Override
    public List<Note> findAll() {
        return jpaRepository.findAll().stream().map(NoteMapper::toDomain).toList();
    }


    @Override
    public boolean existsById(Long id) { return jpaRepository.existsById(id); }


    @Override
    public void deleteById(Long id) { jpaRepository.deleteById(id); }
}
