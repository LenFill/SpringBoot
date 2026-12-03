package salamatov.springboot_lr5.exception;

public class ValidationFailedException  extends Exception{
    public ValidationFailedException(String  message){
        super(message);
    }
}
