package salamatov.springboot_lr3.service;

import org.springframework.stereotype.Service;
import salamatov.springboot_lr3.model.Request;

@Service
public interface ModifyRequestService {
    void modify(Request request);
}