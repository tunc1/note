package note.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestControllerAdvice
public class GlobalExceptionHandler
{
	@ExceptionHandler(value={NoEntityException.class})
	@ResponseStatus(value=HttpStatus.NOT_FOUND)
	public ExceptionResponse noEntityException(NoEntityException exception)
	{
		return new ExceptionResponse("No Entity");
	}
	@ExceptionHandler(value={Exception.class})
	@ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
	public ExceptionResponse noEntityException()
	{
		return new ExceptionResponse("Something went wrong");
	}
}