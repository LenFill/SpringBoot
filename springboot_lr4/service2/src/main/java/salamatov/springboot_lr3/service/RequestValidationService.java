package salamatov.springboot_lr3.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import salamatov.springboot_lr3.exception.ValidationFailedException;

@Slf4j
@Service
public class RequestValidationService implements ValidationService {
    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException {
        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors().forEach(error ->
                    log.error("Ошибка валидации: {}", error));

            String message = bindingResult.getAllErrors().getFirst().toString();
            throw new ValidationFailedException(message);
        }
    }
}
