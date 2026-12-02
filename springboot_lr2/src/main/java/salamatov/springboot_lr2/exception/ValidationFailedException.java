package salamatov.springboot_lr2.exception;

public class ValidationFailedException  extends Exception{
    public ValidationFailedException(String  message){
        super(message);
    }
}
