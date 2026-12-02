package salamatov.springboot_lr3.service;

import org.springframework.validation.BindingResult;
import salamatov.springboot_lr3.exception.ValidationFailedException;

public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
