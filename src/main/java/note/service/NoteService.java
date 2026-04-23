package note.service;

import note.entity.Note;
import note.dto.NoteDTO;
import note.repository.NoteRepository;
import note.mapper.NoteMapper;
import note.exception.NoEntityException;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.web.PagedModel;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
public class NoteService
{
    private final NoteRepository noteRepository;
	private final NoteMapper noteMapper;
    public NoteService(NoteRepository noteRepository,NoteMapper noteMapper)
	{
        this.noteRepository = noteRepository;
        this.noteMapper = noteMapper;
    }
    public Long create(String text)
	{
        Note note = new Note();
		note.setText(text);
		note.setCreateDate(LocalDateTime.now());
        return noteRepository.save(note).getId();
    }
    public PagedModel<NoteDTO> list(Pageable pageable)
	{
		Page<Note> notes=noteRepository.findAll(pageable);
		List<NoteDTO> noteDTOs=notes
			.getContent()
			.stream()
			.map(noteMapper::toDTO)
			.toList();
        return new PagedModel(new PageImpl<>(noteDTOs,notes.getPageable(),notes.getTotalElements()));
    }

    public NoteDTO get(Long id)
	{
        Note note=noteRepository.findById(id).orElseThrow(NoEntityException::new);
		return noteMapper.toDTO(note);
    }

    public void delete(Long id)
	{
        noteRepository.deleteById(id);
    }
}
