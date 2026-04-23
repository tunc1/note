package note.dto;

import java.time.LocalDateTime;

public record NoteDTO(Long id,String text,LocalDateTime createDate){}