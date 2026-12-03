package salamatov.springboot_lr5.service;

import org.springframework.stereotype.Service;
import salamatov.springboot_lr5.model.Request;

@Service
public interface ModifyRequestService {
    void modify(Request request);
}