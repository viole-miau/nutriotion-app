package nutrition_project.nutrition.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice//tells spring This class should watch for exceptions across all
                //controllers and When an exception happens, it can intercept and handle it

public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    //Tells spring “Whenever a controller throws MethodArgumentNotValidException, run this
    //method instead of the default behavior.”
    //Called by the "@Valid" annotation

    public ResponseEntity<Map<String,String>> handleValidationErrors
            (MethodArgumentNotValidException ex){
        //Listens specifically for validation failures
        //Extracts the field errors from the exception
        //Returns a ResponseEntity with a map of field → message and an HttpStatus (the
        //HttpStatus is stored internally in the ResponseEntity object and thus we dont
        //state it explicitly)
        //We get the exception ex from the controller that threw it
        //In other words, the controller throwing exception triggers the @ExeceptionHandler
        //annotation which causes this method to run

        Map<String, String> errors = new HashMap<>();//the map that will contains the errors'
                                                    //fields and messages

        for(FieldError fieldError:ex.getBindingResult().getFieldErrors()) {
            //For each error, take the field name and message
            //("ex"=the method parameter)
            //(may contain multiple errors)

            errors.put(fieldError.getField(),fieldError.getDefaultMessage());
            //Add to the "errors" map the fields in which the errors occurred and the
            //messages extracted from ex
        }

        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
        //The ResponseEntity wraps:
        //1.the error map (as JSON in the body)
        //2.an HTTP status: 400 Bad Request
        //This response goes back to the client (e.g. Postman or your frontend app)
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,String>>handleRuntimeExceptions(RuntimeException ex){
        //Unlike the former method, this one is means to handle only one exception at a time
        //We still return a map rather tha only a string with the message in order to allow
        //future expansion

        Map<String,String>error=new HashMap<>();

        error.put("error", ex.getMessage());

        return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}



