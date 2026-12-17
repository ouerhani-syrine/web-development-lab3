package tn.isimm.promptpulse.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(NotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,String> notFound(NotFoundException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler({BadRequestException.class,MethodArgumentNotValidException.class})
 @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,String> badRequest(Exception e){return Map.of("error",e.getMessage()==null?"Invalid request":e.getMessage());}
}
