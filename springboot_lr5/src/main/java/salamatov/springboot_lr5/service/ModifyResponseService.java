package salamatov.springboot_lr5.service;

import org.springframework.stereotype.Service;
import salamatov.springboot_lr5.model.Response;

@Service
public interface ModifyResponseService {
    Response modify(Response response);
}
