package com.example.note.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NoteCreateRequest(@NotBlank @Size(min = 2, max = 100) String title, @NotBlank String content) {

}
