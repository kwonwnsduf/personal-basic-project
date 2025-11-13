package com.example.note.domain.model;
import lombok.*;
import java.time.LocalDateTime;
@Getter
@NoArgsConstructor(access=AccessLevel.PROTECTED)
@AllArgsConstructor(access=AccessLevel.PRIVATE)
@Builder
public class Note {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public void update(String title, String content){
        this.title=title;
        this.content=content;
        this.updatedAt=LocalDateTime.now();
    }

}
