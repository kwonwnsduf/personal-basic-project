package com.example.note.infrastructure.persistence.jpa.repository;

import com.example.note.infrastructure.persistence.jpa.entity.NoteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataNoteJpaRepository extends JpaRepository<NoteJpaEntity,Long> {
}
