package salamatov.springboot_lr5.service;

import org.springframework.stereotype.Service;
import salamatov.springboot_lr5.model.Request;

@Service
public class ModifySourceRequestService implements ModifyRequestService {

    @Override
    public void modify(Request request) {
        request.setSource("Service 1");
    }
}