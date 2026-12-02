package salamatov.springboot_lr2.service;

import org.springframework.validation.BindingResult;
import salamatov.springboot_lr2.exception.ValidationFailedException;

public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
