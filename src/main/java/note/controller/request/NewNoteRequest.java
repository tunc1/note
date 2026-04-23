package note.controller.request;

import jakarta.validation.constraints.NotBlank;

public record NewNoteRequest(@NotBlank String text){}