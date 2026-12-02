package salamatov.springboot_lr2.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import salamatov.springboot_lr2.exception.ValidationFailedException;

@Service
public class RequestValidationService implements ValidationService {
    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException {
        if (bindingResult.hasErrors()) {
            String message = bindingResult.getAllErrors().getFirst().toString();
            throw new ValidationFailedException(message);
        }
    }
}
