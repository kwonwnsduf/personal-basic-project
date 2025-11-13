package com.example.note.infrastructure.persistence.jpa.mapper;

import com.example.note.domain.model.Note;
import com.example.note.infrastructure.persistence.jpa.entity.NoteJpaEntity;

public class NoteMapper {
    public static Note toDomain(NoteJpaEntity e) {
        if (e == null) return null;
        return Note.builder()
                .id(e.getId())
                .title(e.getTitle())
                .content(e.getContent())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }


    public static NoteJpaEntity toEntity(Note d) {
        if (d == null) return null;
        return NoteJpaEntity.builder()
                .id(d.getId())
                .title(d.getTitle())
                .content(d.getContent())
                .createdAt(d.getCreatedAt())
                .updatedAt(d.getUpdatedAt())
                .build();
    }
}
