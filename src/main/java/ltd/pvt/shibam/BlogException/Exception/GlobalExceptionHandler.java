package ltd.pvt.shibam.BlogException.Exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(EmpAlreadyExistException.class)
	 public ResponseEntity<ErrorResponse> handleEmpAlreadyExistException(EmpAlreadyExistException ex) {
		 
		 ErrorResponse error=new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
		 
		 return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
		 
	 }
	 
	 @ExceptionHandler(NoSuchEmpExistException.class)
	 public ResponseEntity<ErrorResponse> handleNoSuchEmpExistException(NoSuchEmpExistException ex) {
		 
		 ErrorResponse error=new ErrorResponse();
		 error.setStatusCode(HttpStatus.CONFLICT.value());
		 error.setMessage(ex.getMessage());
		 
		 return new ResponseEntity<>(error,HttpStatus.CONFLICT);
		 
	 }
	 
	  @ExceptionHandler(MethodArgumentNotValidException.class)
      public ResponseEntity<Map<String, String>> handleNoSuchEmpExistException(MethodArgumentNotValidException ex) {
		 
		 Map<String,String>errors=new HashMap<>();
		 
		 BindingResult bindingResult=ex.getBindingResult();
		 
		 List<FieldError>errorList=bindingResult.getFieldErrors();
		 
		 for(FieldError error: errorList) {
			 
			 errors.put(error.getField(),error.getDefaultMessage());
		 }
		 
		 return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
	 }
	  
	  @ExceptionHandler(Exception.class)
	  public ResponseEntity<ErrorResponse> handleException(Exception ex) {
			 
			 ErrorResponse error=new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),ex.getMessage());
			 
			 return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
			 
		 }
}
