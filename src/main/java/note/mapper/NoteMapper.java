package note.mapper;

import note.entity.Note;
import note.dto.NoteDTO;
import org.springframework.stereotype.Component;

@Component
public class NoteMapper {

    public NoteDTO toDTO(Note entity)
	{
        return new NoteDTO(entity.getId(),entity.getText(),entity.getCreateDate());
    }
}
