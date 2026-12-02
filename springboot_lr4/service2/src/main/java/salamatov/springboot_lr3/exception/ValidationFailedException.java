package salamatov.springboot_lr3.exception;

public class ValidationFailedException  extends Exception{
    public ValidationFailedException(String  message){
        super(message);
    }
}
