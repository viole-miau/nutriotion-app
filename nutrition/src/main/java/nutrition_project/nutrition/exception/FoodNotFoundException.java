package nutrition_project.nutrition.exception;

public class FoodNotFoundException extends RuntimeException{
    //RuntimeException = makes it an unchecked exception, which is standard in Spring for
    //things like “entity not found.”
    //Unchecked exceptions do not require throws declarations in method signatures.
    //Most Spring services/controllers use unchecked exceptions for business errors.

    public FoodNotFoundException(String message){//constructor

        super(message);
        //create message to use in error responses
    }

}
