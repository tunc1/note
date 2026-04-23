package note.controller;

import note.dto.NoteDTO;
import note.controller.request.NewNoteRequest;
import note.controller.response.NewNoteResponse;
import note.service.NoteService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/note")
public class NoteController
{
	private final NoteService noteService;
	public NoteController(NoteService noteService)
	{
		this.noteService=noteService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public NewNoteResponse create(@RequestBody @Valid NewNoteRequest request)
	{
		return new NewNoteResponse(noteService.create(request.text()));
	}

	@GetMapping
	public PagedModel<NoteDTO> list(Pageable pageable)
	{
		return noteService.list(pageable);
	}

	@GetMapping("/{id}")
	public NoteDTO get(@PathVariable Long id)
	{
		return noteService.get(id);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id)
	{
		noteService.delete(id);
	}
}