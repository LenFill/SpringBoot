package salamatov.springboot_lr5.service;

import org.springframework.stereotype.Service;
import salamatov.springboot_lr5.model.Positions;

@Service
public interface AnnualBonusService {
    double calculate(Positions positions, double salary, double bonus, int workDays);
    double calculateQuarterly(Positions position, double salary, double bonus, int workDays);
}
